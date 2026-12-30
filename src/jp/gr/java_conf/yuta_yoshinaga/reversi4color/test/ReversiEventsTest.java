package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller.FrontController;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.CallbacksJson;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.FuncsJson;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiConst;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiHistory;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPlay;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPlayDelegate;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPoint;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiSetting;

/** Carries out the events as the page does, and compares what the player sees with the game. */
class ReversiEventsTest {
	private static final int CPU = ReversiConst.DEF_MODE_ONE;
	private static final int FOUR = ReversiConst.DEF_MODE_TWO;

	private static PrintStream out;

	/** The controller prints every event. */
	@BeforeAll
	static void silence() {
		out = System.out;
		System.setOut(new PrintStream(new ByteArrayOutputStream()) {
			@Override
			public void println(String text) {
			}
		});
	}

	@AfterAll
	static void restoreOutput() {
		System.setOut(out);
	}

	/** Captures the visible game state produced by callbacks. */
	private static class Page {
		final ReversiPlay play = new ReversiPlay();
		final int size;
		final int[][] stones;
		final int[][] marks;
		String turn = "";
		String score = "";
		String lastMove = "";
		String moves = "";
		String canUndo = "";
		String result = "";
		String dialog = "";
		int results = 0;
		int events = 0;

		Page(int mode, int type, int player, int assist, int endAnim, int size, long seed) {
			this.size = size;
			stones = new int[size][size];
			marks = new int[size][size];
			ReversiSetting setting = new ReversiSetting();
			setting.setmMode(mode);
			setting.setmType(type);
			setting.setmPlayer(player);
			setting.setmAssist(assist);
			setting.setmEndAnim(endAnim);
			setting.setmMasuCnt(size);
			play.setR(new Random(seed));
			play.setmDelegate(new ReversiPlayDelegate(new FrontController()));
			play.setmSetting(setting);
			send(play::reset);
		}

		void send(Runnable command) {
			play.setmCallbacks(new CallbacksJson());
			command.run();
			List<FuncsJson> events = play.getmCallbacks().getFuncs();
			this.events = events.size();
			String before = "";
			for (FuncsJson event : events) {
				switch (event.getFunc()) {
				case "DrawSingle" -> {
					int y = Integer.parseInt(event.getParam1());
					int x = Integer.parseInt(event.getParam2());
					stones[y][x] = Integer.parseInt(event.getParam3());
					marks[y][x] = Integer.parseInt(event.getParam4());
				}
				case "CurColMsg" -> turn = event.getParam1();
				case "CurStsMsg" -> score = event.getParam1();
				case "LastMove" -> lastMove = event.getParam1() + "," + event.getParam2();
				case "Moves" -> {
					moves = event.getParam1();
					canUndo = event.getParam2();
				}
				case "GameResult" -> {
					result = event.getParam1() + "," + event.getParam2() + "," + event.getParam3();
					results++;
				}
				case "ViewMsgDlg" -> {
					dialog = event.getParam1() + ":" + event.getParam2();
					// The page shows the result that came before the message.
					assertEquals("ゲーム終了".equals(event.getParam1()), "GameResult".equals(before));
				}
				default -> assertEquals("Wait", event.getFunc());
				}
				before = event.getFunc();
			}
		}

		void playAny(Random random) {
			int color = play.getmCurColor();
			ReversiPoint point = play.getmReversi().getPoint(color, random.nextInt(play.getmReversi().getPointCnt(color)));
			send(() -> play.play(point.getY(), point.getX()));
		}

		int shown(int color) {
			int count = 0;
			for (int[] row : stones) {
				for (int stone : row) if (stone == color) count++;
			}
			return count;
		}

		String counts() {
			return "プレイヤー1 = " + shown(1) + " プレイヤー2 = " + shown(2) + " プレイヤー3 = " + shown(3) + " プレイヤー4 = " + shown(4);
		}

		void assertShowsTheGame(String name) {
			boolean marked = !play.ended() && play.getmSetting().getmAssist() == ReversiConst.DEF_ASSIST_ON;
			for (int y = 0; y < size; y++) {
				for (int x = 0; x < size; x++) {
					String at = name + " at " + y + "," + x;
					assertEquals(play.getmReversi().getMasuSts(y, x), stones[y][x], at);
					assertEquals(marked ? play.getmReversi().getMasuStsEna(play.getmCurColor(), y, x) : 0, marks[y][x], at);
				}
			}
			assertEquals(counts(), score.trim(), name);
			StringBuilder history = new StringBuilder();
			for (int i = 0; i < play.getmReversi().getHistoryCnt(); i++) {
				ReversiHistory move = play.getmReversi().getHistory(i);
				history.append(i == 0 ? "" : " ").append(move.getColor()).append((char) ('a' + move.getPoint().getX())).append(move.getPoint().getY() + 1);
				lastPlayed = move.getPoint().getY() + "," + move.getPoint().getX();
			}
			assertEquals(history.toString(), moves, name);
		}

		/** Coordinates of the most recent move. */
		private String lastPlayed = "-1,-1";
	}

	/** The winner of the counts on the page: the player shares the first place, and nobody else needs to. */
	private static int winner(Page page, int player) {
		int most = 0;
		int first = 0;
		int shared = 0;
		for (int color = 1; color <= 4; color++) most = Math.max(most, page.shown(color));
		for (int color = 4; color >= 1; color--) {
			if (page.shown(color) != most) continue;
			first = color;
			shared++;
		}
		if (shared == 4) return 0;
		return player != 0 && page.shown(player) == most ? player : first;
	}

	private void wholeGame(int mode, int type, int player, int assist, int endAnim, int size, long seed) {
		String name = "mode " + mode + ", type " + type + ", player " + player + ", size " + size + ", seed " + seed;
		Page page = new Page(mode, type, player, assist, endAnim, size, seed);
		Random random = new Random(seed);
		while (!page.play.ended()) {
			page.assertShowsTheGame(name);
			assertEquals(page.lastPlayed, page.lastMove, name);
			assertEquals((mode == CPU ? "あなたはプレイヤー" + player + "です " : "プレイヤー" + page.play.getmCurColor() + "の番です "), page.turn, name);
			page.playAny(random);
		}
		page.assertShowsTheGame(name);
		assertEquals(endAnim == 1 ? "-1,-1" : page.lastPlayed, page.lastMove, name);
		assertEquals("", page.canUndo, name);
		int winner = winner(page, mode == CPU ? player : 0);
		assertEquals(winner + (mode == CPU ? "," + player + "," + type : ",0,0"), page.result, name);
		String text = winner == 0 ? "引き分けです。" : mode == FOUR ? "プレイヤー" + winner + "の勝ちです。"
				: winner == player ? "あなたの勝ちです。" : "あなたの負けです。";
		assertEquals("ゲーム終了:" + page.counts() + text, page.dialog, name);
		assertEquals(1, page.results, name);

		// Drawing the finished game again shows the same board and the result once more.
		String dialog = page.dialog;
		page.send(page.play::redraw);
		page.assertShowsTheGame(name);
		assertEquals(dialog, page.dialog, name);
		assertEquals(2, page.results, name);
	}

	@Test
	void thePageShowsWholeGames() {
		for (int[] options : new int[][] { { 0, 1 }, { 1, 0 }, { 1, 1 } }) wholeGames(options[0], options[1]);
	}

	private void wholeGames(int assist, int endAnim) {
		for (long seed = 1; seed <= 4; seed++) {
			wholeGame(FOUR, ReversiConst.DEF_TYPE_NOR, 1, assist, endAnim, 6, seed);
			for (int player = 1; player <= 4; player++) {
				wholeGame(CPU, (int) seed % 4, player, assist, endAnim, seed == 4 ? 12 : 8, seed);
			}
		}
	}

	/** Ends a game with this many stones of each color. */
	private static Page ended(int mode, int player, int... counts) {
		Page page = new Page(mode, ReversiConst.DEF_TYPE_NOR, player, 0, 0, 6, 1);
		page.play.getmReversi().setmMasuBetCntB(counts[0]);
		page.play.getmReversi().setmMasuBetCntW(counts[1]);
		page.play.getmReversi().setmMasuBetCntL(counts[2]);
		page.play.getmReversi().setmMasuBetCntR(counts[3]);
		page.send(page.play::reversiPlayEnd);
		return page;
	}

	@Test
	void results() {
		assertResult(0, 2, 12, 12, 6, 6, 2, "あなたの勝ちです。"); // a shared first place is a win for the player
		assertResult(0, 3, 12, 12, 6, 6, 1, "あなたの負けです。");
		assertResult(0, 4, 9, 9, 9, 9, 0, "引き分けです。");
		assertResult(0, 4, 0, 0, 0, 36, 4, "あなたの勝ちです。");
		assertResult(0, 1, 11, 12, 12, 1, 2, "あなたの負けです。");
		assertResult(1, 1, 5, 6, 12, 13, 4, "プレイヤー4の勝ちです。");
		assertResult(1, 1, 5, 6, 13, 12, 3, "プレイヤー3の勝ちです。");
		assertResult(1, 1, 9, 9, 9, 9, 0, "引き分けです。");
	}

	private static void assertResult(int mode, int player, int black, int white, int blue, int red, int winner, String text) {
		Page page = ended(mode, player, black, white, blue, red);
		assertEquals(winner + (mode == CPU ? "," + player + ",1" : ",0,0"), page.result);
		assertEquals("ゲーム終了:プレイヤー1 = " + black + " プレイヤー2 = " + white + " プレイヤー3 = " + blue + " プレイヤー4 = " + red + text, page.dialog);
	}

	/** The page cannot wait minutes for the stones to be sorted on a large board. */
	@Test
	void theEndAnimationIsEquallyShortOnEveryBoard() {
		int[] limits = { 1000, 3000, 6000 };
		for (int speed = 0; speed < 3; speed++) {
			for (int size : new int[] { 6, 12, 20 }) {
				Page page = new Page(FOUR, 1, 1, 0, 1, size, 1);
				page.play.getmSetting().setmGameSpd(speed);
				page.send(page.play::reset);
				assertEquals(limits[speed] / (size * size), page.play.getmSetting().getmEndDrawInterVal());
			}
		}
	}

	@Test
	void changedHintsAndSpeedContinueTheGame() {
		Page page = new Page(FOUR, 1, 1, 1, 1, 6, 1);
		page.playAny(new Random(1));
		String moves = page.moves;
		ReversiSetting setting = new ReversiSetting();
		setting.setmMode(FOUR);
		setting.setmMasuCnt(6);
		setting.setmAssist(0);
		setting.setmGameSpd(2);
		setting.setmEndAnim(0);
		boolean[] continued = { false };
		page.send(() -> continued[0] = page.play.continueGame(setting));
		assertTrue(continued[0]);
		assertEquals(moves, page.moves);
		page.assertShowsTheGame("no hints");
		assertEquals(1000, page.play.getmSetting().getmPlayCpuInterVal());
	}

	/** The marks are sent once in a reply, not after every move of the CPU. */
	@Test
	void marksAreSentOnceInAReply() {
		int size = 8;
		int compared = 0;
		for (int player = 1; player <= 4; player++) {
			Page with = new Page(CPU, ReversiConst.DEF_TYPE_NOR, player, ReversiConst.DEF_ASSIST_ON, ReversiConst.DEF_END_ANIM_OFF, size, player);
			Page without = new Page(CPU, ReversiConst.DEF_TYPE_NOR, player, ReversiConst.DEF_ASSIST_OFF, ReversiConst.DEF_END_ANIM_OFF, size, player);
			Random random = new Random(player);
			Random same = new Random(player);
			while (!with.play.ended()) {
				with.playAny(random);
				without.playAny(same);
				assertEquals(without.moves, with.moves);
				int more = with.events - without.events;
				// Every square is cleared once and marked once.
				assertTrue(more <= 2 * size * size, "player " + player + ": " + more + " more events");
				compared++;
			}
		}
		assertTrue(compared > 20);
	}

	@Test
	void nothingHappensAfterTheEnd() {
		Page page = new Page(CPU, ReversiConst.DEF_TYPE_EASY, 1, ReversiConst.DEF_ASSIST_ON, ReversiConst.DEF_END_ANIM_OFF, 6, 1);
		Random random = new Random(1);
		while (!page.play.ended()) page.playAny(random);
		String moves = page.moves;
		page.dialog = "";
		page.send(() -> page.play.play(0, 0));
		assertEquals("", page.dialog);
		assertEquals(1, page.results);
		assertEquals(moves, page.moves);
	}
}
