package jp.gr.java_conf.yuta_yoshinaga.reversi4color.model;

import java.util.Arrays;
import java.util.Random;

/// @brief CPU の手を、乱数で最後まで打つ試し打ちの勝率で選ぶ。
///
/// 4 色では相手 3 人の出方を決めつけられず、2 色版のような先読みは普通の CPU にも負けた。
/// 試し打ちは相手の出方を仮定しないので、その弱点がない。
public class ReversiSearch {
	/// @brief 強い CPU が 1 手に試すマスの数。応答の時間が延びないように、盤の大きさによらず同じにする。
	private static final int HARD_TRIES = 300_000;
	/// @brief 大きな盤では全ての手を 1 回試すだけでも遅く、1 回の応答に CPU の手が数百続くことがあるための最低試行数。
	private static final int MIN_TRIES = 5_000;
	/// @brief やや強い CPU が 1 手に試すマスの数。
	private static final int FAIR_TRIES = 40_000;
	/// @brief 盤の一辺。
	private final int size;
	/// @brief 番兵を含む盤の幅。
	private final int width;
	/// @brief 8 方向への位置の差。
	private final int[] steps;
	/// @brief 今の盤面。盤の外は -1。
	private final int[] start;
	/// @brief 試し打ちの盤面。
	private final int[] board;
	/// @brief 試し打ちで空いているマス。
	private final int[] free;
	/// @brief 試したマスの数。
	private int tries;

	/// @brief 今の盤面から始める。
	/// @param[in] stones	上の行から順に並べた石
	/// @param[in] size	盤の一辺
	public ReversiSearch(int[] stones, int size) {
		this.size = size;
		this.width = size + 2;
		this.steps = new int[] { -width - 1, -width, -width + 1, -1, 1, width - 1, width, width + 1 };
		this.start = new int[width * width];
		this.board = new int[width * width];
		this.free = new int[stones.length];
		Arrays.fill(start, -1);
		for (int i = 0; i < stones.length; i++) start[at(i)] = stones[i];
	}

	/// @brief レベルに応じて試すマスの数を返す。
	/// @param[in] level	CPU の強さ
	/// @param[in] move	1 回の応答の中で CPU が打った手の数。人が続けて飛ばされても応答が遅くならないように減らす
	/// @return 試すマスの数
	public static int budget(int level, int move) {
		int tries = level == ReversiConst.DEF_TYPE_HARD ? HARD_TRIES : FAIR_TRIES;
		return tries >> Math.min(move / (ReversiConst.REVERSI_STS_MAX - 1), 30);
	}

	/// @brief 勝率が最も高い手を選ぶ。
	/// @param[in] moves	置けるマス
	/// @param[in] color	手番の色
	/// @param[in] random	乱数
	/// @param[in] budget	試すマスの数。MIN_TRIES 未満なら勝率を試さずランダムに選ぶ
	/// @return 選んだマス
	public int best(int[] moves, int color, Random random, int budget) {
		if (budget < MIN_TRIES) return moves[random.nextInt(moves.length)];
		int[] points = new int[moves.length];
		tries = 0;
		do {
			for (int i = 0; i < moves.length; i++) points[i] += playout(at(moves[i]), color, random);
		} while (moves.length > 1 && tries < budget);
		int best = 0;
		for (int i = 1; i < moves.length; i++) {
			if (points[i] > points[best]) best = i;
		}
		return moves[best];
	}

	/// @brief 盤のマスを番兵付きの位置に変える。
	/// @param[in] square	盤のマス
	/// @return 番兵付きの位置
	private int at(int square) {
		return (square / size + 1) * width + square % size + 1;
	}

	/// @brief 1 手打ってから、全員が乱数で最後まで打つ。
	/// @param[in] first	最初に打つ位置
	/// @param[in] own	最初に打つ色
	/// @param[in] random	乱数
	/// @return 単独の 1 位なら 2、1 位を分け合えば 1、ほかは 0
	private int playout(int first, int own, Random random) {
		System.arraycopy(start, 0, board, 0, board.length);
		play(first, own);
		int left = 0;
		for (int i = 0; i < size * size; i++) {
			if (board[at(i)] == 0) free[left++] = at(i);
		}
		int color = own;
		for (int skipped = 0; skipped < ReversiConst.REVERSI_STS_MAX;) {
			color = color % ReversiConst.REVERSI_STS_MAX + 1;
			int chosen = choose(left, color, random);
			if (chosen < 0) {
				skipped++;
			} else {
				skipped = 0;
				free[chosen] = free[--left];
			}
		}
		return points(own);
	}

	/// @brief 空いているマスを乱数の位置から順に試し、最初に置けたマスへ打つ。
	/// @param[in] left	空いているマスの数
	/// @param[in] color	手番の色
	/// @param[in] random	乱数
	/// @return 打ったマスの番号。置けなければ -1
	private int choose(int left, int color, Random random) {
		tries++;
		int from = left == 0 ? 0 : random.nextInt(left);
		for (int i = 0; i < left; i++) {
			int chosen = (from + i) % left;
			tries++;
			if (play(free[chosen], color)) return chosen;
		}
		return -1;
	}

	/// @brief 石を置いて反転する。
	/// @param[in] at	番兵付きの位置
	/// @param[in] color	手番の色
	/// @return 置けたかどうか
	private boolean play(int at, int color) {
		boolean turned = false;
		for (int step : steps) {
			int i = at + step;
			while (board[i] > 0 && board[i] != color) i += step;
			if (board[i] != color) continue;
			for (i -= step; i != at; i -= step) {
				board[i] = color;
				turned = true;
			}
		}
		if (turned) board[at] = color;
		return turned;
	}

	/// @brief 終わった盤面の成績を数える。
	/// @param[in] own	数える色
	/// @return 単独の 1 位なら 2、1 位を分け合えば 1、ほかは 0
	private int points(int own) {
		int[] stones = new int[ReversiConst.REVERSI_STS_MAX + 1];
		for (int stone : board) {
			if (stone > 0) stones[stone]++;
		}
		int points = 2;
		for (int color = ReversiConst.REVERSI_STS_BLACK; color <= ReversiConst.REVERSI_STS_MAX; color++) {
			if (color == own) continue;
			if (stones[color] > stones[own]) return 0;
			if (stones[color] == stones[own]) points = 1;
		}
		return points;
	}
}
