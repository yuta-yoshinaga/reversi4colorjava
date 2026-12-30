package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.Reversi;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiConst;

/** Checks that checkEdge sees the whole line, so that mirrored boards get the same answer. */
class ReversiCheckEdgeTest {
	private static final int NONE = ReversiConst.REVERSI_STS_NONE;
	private static final int BLACK = ReversiConst.REVERSI_STS_BLACK;
	private static final int WHITE = ReversiConst.REVERSI_STS_WHITE;

	private static Reversi board(int[][] stones) {
		Reversi reversi = new Reversi(stones.length, stones.length);
		for (int y = 0; y < stones.length; y++) {
			for (int x = 0; x < stones.length; x++) reversi.setMasuStsForcibly(stones[y][x], y, x);
		}
		return reversi;
	}

	/** Checks a line from each corner in the three directions, with the last two squares given. */
	private static void assertLines(int beforeEnd, int end, int expected) {
		for (int size : new int[] { 6, 8 }) {
			for (int corner = 0; corner < 4; corner++) {
				for (int direction = 1; direction < 4; direction++) {
					int cornerY = corner / 2 * (size - 1);
					int cornerX = corner % 2 * (size - 1);
					int stepY = direction / 2 * (cornerY == 0 ? 1 : -1);
					int stepX = direction % 2 * (cornerX == 0 ? 1 : -1);
					int[][] stones = new int[size][size];
					stones[cornerY + (size - 2) * stepY][cornerX + (size - 2) * stepX] = beforeEnd;
					stones[cornerY + (size - 1) * stepY][cornerX + (size - 1) * stepX] = end;
					int y = cornerY + stepY;
					int x = cornerX + stepX;
					assertEquals(expected, board(stones).checkEdge(BLACK, y, x), "size " + size + ", square " + y + "," + x);
				}
			}
		}
	}

	@Test
	void ownStoneAtTheEndIsSeen() {
		assertLines(NONE, BLACK, 1);
	}

	@Test
	void opposingStoneAtTheEndIsSeen() {
		for (int other : new int[] { WHITE, ReversiConst.REVERSI_STS_BLUE, ReversiConst.REVERSI_STS_RED }) assertLines(BLACK, other, 0);
	}

	@Test
	void mirroredBoardsGetTheSameAnswer() {
		Random random = new Random(1);
		int size = 8;
		int last = size - 1;
		for (int n = 0; n < 200; n++) {
			int[][] stones = new int[size][size];
			int[][] flippedY = new int[size][size];
			int[][] flippedX = new int[size][size];
			int[][] flippedBoth = new int[size][size];
			for (int y = 0; y < size; y++) {
				for (int x = 0; x < size; x++) {
					int stone = random.nextInt(5);
					stones[y][x] = stone;
					flippedY[last - y][x] = stone;
					flippedX[y][last - x] = stone;
					flippedBoth[last - y][last - x] = stone;
				}
			}
			for (int[] square : new int[][] { { 0, 1 }, { 1, 0 }, { 1, 1 } }) {
				int y = square[0];
				int x = square[1];
				int expected = board(stones).checkEdge(BLACK, y, x);
				String name = "board " + n + ", square " + y + "," + x;
				assertEquals(expected, board(flippedY).checkEdge(BLACK, last - y, x), name);
				assertEquals(expected, board(flippedX).checkEdge(BLACK, y, last - x), name);
				assertEquals(expected, board(flippedBoth).checkEdge(BLACK, last - y, last - x), name);
			}
		}
	}
}
