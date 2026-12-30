package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.Reversi;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiConst;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPlay;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiSearch;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiSetting;

/** Checks the moves of the stronger CPUs. */
class ReversiSearchTest {
	private static final int EASY = ReversiConst.DEF_TYPE_EASY;
	private static final int NORMAL = ReversiConst.DEF_TYPE_NOR;
	private static final int FAIR = ReversiConst.DEF_TYPE_FAIR;
	private static final int HARD = ReversiConst.DEF_TYPE_HARD;

	private static int[] board(String... rows) {
		return String.join("", rows).chars().map(c -> c == '.' ? 0 : c - '0').toArray();
	}

	/**
	 * Two squares are free. After 0, only color 1 can take 32, and it wins 21 to 15. After 32, color 2 takes 0
	 * and wins 23 to 13.
	 */
	@Test
	void takesTheMoveThatWins() {
		int[] stones = board(
				".22221",
				"111111",
				"222222",
				"222222",
				"222222",
				"12.111");
		for (int seed = 1; seed <= 20; seed++) {
			assertEquals(0, new ReversiSearch(stones, 6).best(new int[] { 0, 32 }, 1, new Random(seed), 10_000), "seed " + seed);
			assertEquals(0, new ReversiSearch(stones, 6).best(new int[] { 32, 0 }, 1, new Random(seed), 10_000), "seed " + seed);
		}
	}

	@Test
	void theOnlyMoveIsTakenWithoutABudget() {
		int[] stones = board(".21...", "......", "......", "......", "......", "......");
		assertEquals(0, new ReversiSearch(stones, 6).best(new int[] { 0 }, 1, new Random(1), 0));
	}

	@Test
	void theBudgetGrowsWithTheLevelAndShrinksInOneReply() {
		assertEquals(300_000, ReversiSearch.budget(HARD, 0));
		assertEquals(300_000, ReversiSearch.budget(HARD, 2));
		assertEquals(150_000, ReversiSearch.budget(HARD, 3));
		assertEquals(0, ReversiSearch.budget(HARD, 1000));
		assertEquals(40_000, ReversiSearch.budget(FAIR, 0));
	}

	/** One CPU against three of another level, in every seat. Equal levels would win a quarter of the games. */
	private static double wins(int level, int others, int games) {
		double wins = 0;
		for (int game = 0; game < games; game++) {
			int seat = game % 4 + 1;
			ReversiSetting setting = new ReversiSetting();
			setting.setmMode(ReversiConst.DEF_MODE_TWO);
			setting.setmMasuCnt(8);
			setting.setmAssist(ReversiConst.DEF_ASSIST_OFF);
			setting.setmEndAnim(ReversiConst.DEF_END_ANIM_OFF);
			ReversiPlay play = new ReversiPlay();
			play.setR(new Random(game / 4 + 1));
			play.setmSetting(setting);
			play.reset();
			Reversi board = play.getmReversi();
			for (int color = 1; board.getGameEndSts() == 0; color = color % 4 + 1) {
				if (board.getColorEna(color) != 0) continue;
				setting.setmType(color == seat ? level : others);
				assertEquals(1, play.reversiPlayCpu(color, 1, 0));
			}
			int most = 0;
			int shared = 0;
			for (int color = 1; color <= 4; color++) most = Math.max(most, board.getBetCnt(color));
			for (int color = 1; color <= 4; color++) if (board.getBetCnt(color) == most) shared++;
			if (board.getBetCnt(seat) == most) wins += 1.0 / shared;
		}
		return wins / games;
	}

	@Test
	void everyLevelIsStrongerThanTheOneBefore() {
		double normal = wins(NORMAL, EASY, 100);
		double fair = wins(FAIR, NORMAL, 200);
		double hard = wins(HARD, FAIR, 40);
		String all = "normal " + normal + ", fair " + fair + ", hard " + hard;
		assertTrue(normal > 0.25, all);
		assertTrue(fair > 0.25, all);
		assertTrue(hard > 0.25, all);
	}

	/** After 0 the two colors have 18 stones each. After 32, color 2 takes 0 and wins 24 to 12. */
	@Test
	void prefersASharedFirstPlaceToALoss() {
		int[] stones = board(
				".22221",
				"112222",
				"122222",
				"122221",
				"212111",
				"12.111");
		for (int seed = 1; seed <= 20; seed++) {
			assertEquals(0, new ReversiSearch(stones, 6).best(new int[] { 32, 0 }, 1, new Random(seed), 10_000), "seed " + seed);
		}
	}

	/** One round of playouts for all moves is slow on a large board, and one reply can hold hundreds of moves. */
	@Test
	void aBudgetTooSmallForASearchTakesAnyMoveAtOnce() {
		int[] stones = new int[400];
		Random random = new Random(5) {
			private int calls = 0;

			@Override
			public int nextInt(int bound) {
				assertEquals(1, ++calls);
				assertEquals(3, bound);
				return 2;
			}
		};
		assertEquals(9, new ReversiSearch(stones, 20).best(new int[] { 7, 8, 9 }, 1, random, 4_999));
	}
}
