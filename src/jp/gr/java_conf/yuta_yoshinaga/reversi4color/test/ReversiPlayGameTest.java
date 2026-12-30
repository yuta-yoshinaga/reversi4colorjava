package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.Reversi;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiConst;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiHistory;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPlay;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPoint;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiSetting;

/** Plays whole games and checks every move with rules written separately from the model. */
class ReversiPlayGameTest {
	private static final int CPU = ReversiConst.DEF_MODE_ONE;
	private static final int FOUR = ReversiConst.DEF_MODE_TWO;

	/** The rules of the game: four colors in turn, and a color without a legal square is skipped. */
	private static class Rules {
		final int size;
		final int[][] stones;
		int turn = 1;

		Rules(Reversi start, int size) {
			this.size = size;
			stones = new int[size][size];
			for (int y = 0; y < size; y++) {
				for (int x = 0; x < size; x++) stones[y][x] = start.getMasuSts(y, x);
			}
		}

		/** How many stones a move turns. A line may contain stones of several other colors. */
		int turned(int color, int y, int x, boolean play) {
			if (y < 0 || x < 0 || y >= size || x >= size || stones[y][x] != 0) return 0;
			int all = 0;
			for (int dy = -1; dy <= 1; dy++) {
				for (int dx = -1; dx <= 1; dx++) {
					if (dy == 0 && dx == 0) continue;
					int n = 1;
					while (inside(y + n * dy, x + n * dx) && stones[y + n * dy][x + n * dx] != 0
							&& stones[y + n * dy][x + n * dx] != color) n++;
					if (!inside(y + n * dy, x + n * dx) || stones[y + n * dy][x + n * dx] != color) continue;
					all += n - 1;
					for (int i = 1; play && i < n; i++) stones[y + i * dy][x + i * dx] = color;
				}
			}
			if (play && all > 0) stones[y][x] = color;
			return all;
		}

		/** Checks whether a board coordinate is inside the board.
		 * @param y row coordinate
		 * @param x column coordinate
		 * @return true when the coordinate is inside the board
		 */
		private boolean inside(int y, int x) {
			return y >= 0 && x >= 0 && y < size && x < size;
		}

		boolean canMove(int color) {
			for (int y = 0; y < size; y++) {
				for (int x = 0; x < size; x++) if (turned(color, y, x, false) > 0) return true;
			}
			return false;
		}

		/** Plays for the color whose turn it is, and finds the next one, or 0 after the end. */
		void play(int y, int x) {
			assertTrue(turned(turn, y, x, true) > 0, "illegal move of " + turn + " at " + y + "," + x);
			for (int i = 1; i <= 4; i++) {
				int next = (turn - 1 + i) % 4 + 1;
				if (canMove(next)) {
					turn = next;
					return;
				}
			}
			turn = 0;
		}
	}

	private int skipped = 0;

	private ReversiPlay start(int mode, int type, int player, int size, long seed) {
		ReversiSetting setting = new ReversiSetting();
		setting.setmMode(mode);
		setting.setmType(type);
		setting.setmPlayer(player);
		setting.setmMasuCnt(size);
		setting.setmEndAnim(ReversiConst.DEF_END_ANIM_OFF);
		ReversiPlay play = new ReversiPlay();
		play.setR(new Random(seed));
		play.setmSetting(setting);
		play.reset();
		return play;
	}

	/** Follows the moves that the model recorded since the last call. */
	private int follow(Rules rules, ReversiPlay play, int from, String name) {
		int count = play.getmReversi().getHistoryCnt();
		for (int i = from; i < count; i++) {
			ReversiHistory move = play.getmReversi().getHistory(i);
			assertEquals(rules.turn, move.getColor(), name + ", color of move " + i);
			rules.play(move.getPoint().getY(), move.getPoint().getX());
			if (rules.turn != 0 && rules.turn != move.getColor() % 4 + 1) skipped++;
		}
		for (int y = 0; y < rules.size; y++) {
			for (int x = 0; x < rules.size; x++) {
				String at = name + " after " + count + " moves at " + y + "," + x;
				assertEquals(rules.stones[y][x], play.getmReversi().getMasuSts(y, x), at);
				for (int color = 1; color <= 4; color++) {
					assertEquals(rules.turned(color, y, x, false), play.getmReversi().getMasuStsCnt(color, y, x), at + " for " + color);
				}
			}
		}
		return count;
	}

	private void wholeGame(int mode, int type, int player, int size, long seed) {
		String name = "mode " + mode + ", type " + type + ", player " + player + ", size " + size + ", seed " + seed;
		ReversiPlay play = start(mode, type, player, size, seed);
		Reversi empty = new Reversi(size, size);
		empty.reset();
		Rules rules = new Rules(empty, size);
		int done = follow(rules, play, 0, name);
		Random random = new Random(seed);
		while (rules.turn != 0) {
			assertEquals(rules.turn, play.getmCurColor(), name + ", turn after " + done + " moves");
			ReversiPoint point = play.getmReversi().getPoint(rules.turn, random.nextInt(play.getmReversi().getPointCnt(rules.turn)));
			play.reversiPlay(point.getY(), point.getX());
			done = follow(rules, play, done, name);
		}
		assertEquals(1, play.getmGameEndSts(), name);
	}

	@Test
	void fourPlayers() {
		for (int size : new int[] { 6, 8, 12 }) {
			for (long seed = 1; seed <= 5; seed++) wholeGame(FOUR, ReversiConst.DEF_TYPE_NOR, 1, size, seed);
		}
		assertTrue(skipped > 0, "some color was skipped");
	}

	/** Player 1 always moves first, so the CPU opens the game for every other player. */
	@Test
	void everyPlayerAgainstEveryCpu() {
		for (int type : new int[] { ReversiConst.DEF_TYPE_EASY, ReversiConst.DEF_TYPE_NOR, ReversiConst.DEF_TYPE_FAIR, ReversiConst.DEF_TYPE_HARD }) {
			for (int player = 1; player <= 4; player++) {
				for (long seed = 1; seed <= 3; seed++) wholeGame(CPU, type, player, 8, seed);
			}
		}
		assertTrue(skipped > 0, "some color was skipped");
	}

	@Test
	void theCpuOpensTheGameForLaterPlayers() {
		for (int player = 1; player <= 4; player++) {
			ReversiPlay play = start(CPU, ReversiConst.DEF_TYPE_NOR, player, 12, 1);
			assertEquals(player - 1, play.getmReversi().getHistoryCnt());
			assertEquals(player, play.getmCurColor());
		}
	}

	/** Three moves can turn all stones of a color. A player who starts like that would never get a turn. */
	@Test
	void everyPlayerCanMoveAfterTheOpening() {
		for (int size : new int[] { 6, 8 }) {
			for (long seed = 1; seed <= 200; seed++) {
				ReversiPlay play = start(CPU, ReversiConst.DEF_TYPE_NOR, 4, size, seed);
				assertTrue(play.getmReversi().getPointCnt(4) > 0, "size " + size + ", seed " + seed);
				assertTrue(play.getmReversi().getHistoryCnt() <= 3, "size " + size + ", seed " + seed);
			}
		}
	}
}
