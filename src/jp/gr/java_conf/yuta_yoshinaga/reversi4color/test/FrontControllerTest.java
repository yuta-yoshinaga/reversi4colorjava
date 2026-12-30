package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller.FrontController;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller.NoCacheFilter;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPlay;
import net.arnx.jsonic.JSON;

/** Checks the replies that the shared page of reversigo relies on. */
class FrontControllerTest {
	/** Four players on a 6x6 board, in the form that the shared page sends. */
	private static final String PARA = "{\"mMode\":1,\"mType\":2,\"mPlayer\":1,\"mAssist\":1,\"mGameSpd\":0,\"mEndAnim\":1,"
			+ "\"mMasuCntMenu\":0,\"mMasuCnt\":6,\"mPlayCpuInterVal\":0,\"mPlayDrawInterVal\":0,\"mEndDrawInterVal\":100,"
			+ "\"mEndInterVal\":500,\"mTheme\":\"Cerulean\",\"mPlayerColor1\":\"#000000\",\"mPlayerColor2\":\"#ffffff\",\"mPlayerColor3\":\"#0000ff\",\"mPlayerColor4\":\"#ff0000\","
			+ "\"mBackGroundColor\":\"#00ff00\",\"mBorderColor\":\"#000000\"}";

	private final Map<String, Object> session = new HashMap<String, Object>();
	private final HttpSession httpSession = fake(HttpSession.class, (proxy, method, args) -> {
		if (method.getName().equals("getAttribute")) return session.get(args[0]);
		if (method.getName().equals("setAttribute")) session.put((String) args[0], args[1]);
		return null;
	});
	/** What the browser has stored: the value of the game cookie, or null. */
	private String savedGame;
	private boolean https;

	/// フロントコントローラーの応答情報
	private static class Reply {
		int status = 200;
		Map<String, String> headers = new HashMap<String, String>();
		Cookie cookie;
		String auth;
		List<Map<String, Object>> funcs;

		int count(String func) {
			int count = 0;
			for (Map<String, Object> event : funcs) {
				if (func.equals(event.get("func"))) count++;
			}
			return count;
		}

		String value(String func, int param) {
			for (Map<String, Object> event : funcs) {
				if (func.equals(event.get("func"))) return (String) event.get("param" + param);
			}
			return "";
		}

		Map<String, String> lastMarks() {
			Map<String, String> marks = new HashMap<String, String>();
			for (Map<String, Object> event : funcs) {
				if ("DrawSingle".equals(event.get("func"))) {
					marks.put(event.get("param1") + "," + event.get("param2"), (String) event.get("param4"));
				}
			}
			return marks;
		}

		String stoneAt(String y, String x) {
			for (Map<String, Object> event : funcs) {
				if ("DrawSingle".equals(event.get("func")) && y.equals(event.get("param1")) && x.equals(event.get("param2"))) {
					return (String) event.get("param3");
				}
			}
			return "";
		}

		String dialog() {
			for (Map<String, Object> event : funcs) {
				if ("ViewMsgDlg".equals(event.get("func"))) return (String) event.get("param1");
			}
			return "";
		}
	}

	@SuppressWarnings("unchecked")
	private static <T> T fake(Class<T> type, InvocationHandler handler) {
		return (T) Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[] { type }, handler);
	}

	private HttpServletResponse response(Reply reply, StringWriter body) {
		PrintWriter writer = new PrintWriter(body, true);
		return fake(HttpServletResponse.class, (proxy, method, args) -> {
			if (method.getName().equals("getWriter")) return writer;
			if (method.getName().equals("setStatus")) reply.status = (Integer) args[0];
			if (method.getName().equals("addCookie")) reply.cookie = (Cookie) args[0];
			if (method.getName().equals("setHeader")) reply.headers.put((String) args[0], (String) args[1]);
			return null;
		});
	}

	/** Sends one command. The parameters are names and values in turn. */
	@SuppressWarnings("unchecked")
	private Reply post(String... parameters) throws Exception {
		Map<String, String> fields = new HashMap<String, String>();
		for (int i = 0; i < parameters.length; i += 2) fields.put(parameters[i], parameters[i + 1]);
		HttpServletRequest request = fake(HttpServletRequest.class, (proxy, method, args) -> {
			if (method.getName().equals("getMethod")) return "POST";
			if (method.getName().equals("getParameter")) return fields.get(args[0]);
			if (method.getName().equals("getSession")) return httpSession;
			if (method.getName().equals("isSecure")) return https;
			if (method.getName().equals("getCookies")) return savedGame == null ? null : new Cookie[] { new Cookie("other", "1"), new Cookie("reversi-game", savedGame) };
			return null;
		});
		Reply reply = new Reply();
		StringWriter body = new StringWriter();
		new FrontController().service(request, response(reply, body));
		if (reply.cookie != null) savedGame = reply.cookie.getMaxAge() == 0 ? null : reply.cookie.getValue();
		Map<String, Object> json = (Map<String, Object>) JSON.decode(body.toString());
		reply.auth = (String) json.get("auth");
		reply.funcs = (List<Map<String, Object>>) ((Map<String, Object>) json.get("callbacks")).get("funcs");
		return reply;
	}

	private void assertRefused(int status, Reply reply) {
		assertEquals(status, reply.status);
		assertEquals("", reply.auth);
		assertEquals(0, reply.funcs.size());
	}

	@Test
	void moveWithoutGameIsConflict() throws Exception {
		assertRefused(409, post("func", "reversiPlay", "y", "0", "x", "0"));
		assertRefused(409, post("func", "reversiPlay", "y", "0", "x", "0"));
		assertEquals(0, session.size());
	}

	@Test
	void resetWithoutGameIsConflict() throws Exception {
		assertRefused(409, post("func", "reset"));
		assertRefused(409, post("func", "reset"));
		assertEquals(0, session.size());
	}

	@Test
	void setSettingStartsGameWithItsSize() throws Exception {
		Reply reply = post("func", "setSetting", "para", PARA);
		assertEquals(200, reply.status);
		assertEquals("[SUCCESS]", reply.auth);
		Set<String> squares = new HashSet<String>();
		for (Map<String, Object> event : reply.funcs) {
			if ("DrawSingle".equals(event.get("func"))) squares.add(event.get("param1") + "," + event.get("param2"));
		}
		assertEquals(36, squares.size());
	}

	@Test
	void legalMoveIsDrawnAndRepeatIsRefused() throws Exception {
		post("func", "setSetting", "para", PARA);
		Reply move = post("func", "reversiPlay", "y", "0", "x", "2");
		assertEquals(200, move.status);
		assertEquals("[SUCCESS]", move.auth);
		assertEquals("", move.dialog());
		Reply repeat = post("func", "reversiPlay", "y", "0", "x", "2");
		assertEquals(200, repeat.status);
		assertEquals("エラー", repeat.dialog());
	}

	@Test
	void lastMoveAndGameResultEventsUseStringParameters() {
		FrontController controller = new FrontController();
		var lastMove = controller.LastMove(-1, 5);
		assertEquals("LastMove", lastMove.getFunc());
		assertEquals("-1", lastMove.getParam1());
		assertEquals("5", lastMove.getParam2());
		var result = controller.GameResult(2, 1, 3);
		assertEquals("GameResult", result.getFunc());
		assertEquals("2", result.getParam1());
		assertEquals("1", result.getParam2());
		assertEquals("3", result.getParam3());
	}

	@Test
	void lastMoveIsIncludedOnStartMoveAndRedraw() throws Exception {
		Reply start = post("func", "setSetting", "para", PARA);
		assertEquals("-1", start.value("LastMove", 1));
		assertEquals("-1", start.value("LastMove", 2));
		Reply move = post("func", "reversiPlay", "y", "0", "x", "2");
		assertEquals("0", move.value("LastMove", 1));
		assertEquals("2", move.value("LastMove", 2));
		Reply redraw = post("func", "redraw");
		assertEquals("0", redraw.value("LastMove", 1));
		assertEquals("2", redraw.value("LastMove", 2));
		Reply continued = post("func", "resume", "para", PARA);
		assertEquals("0", continued.value("LastMove", 1));
		assertEquals("2", continued.value("LastMove", 2));
	}

	@Test
	void resetKeepsTheSettings() throws Exception {
		Reply start = post("func", "setSetting", "para", PARA);
		Reply reset = post("func", "reset");
		assertEquals(200, reset.status);
		assertEquals("[SUCCESS]", reset.auth);
		assertEquals(start.count("DrawSingle"), reset.count("DrawSingle"));
	}

	@Test
	void invalidSettingIsBadRequestAndKeepsTheGame() throws Exception {
		assertRefused(400, post("func", "setSetting", "para", "{"));
		assertRefused(400, post("func", "setSetting"));
		assertEquals(0, session.size());
		post("func", "setSetting", "para", PARA);
		assertRefused(400, post("func", "setSetting", "para", "{"));
		assertEquals("", post("func", "reversiPlay", "y", "0", "x", "2").dialog());
	}

	@Test
	void invalidSettingsAreRefusedWithoutChangingTheGame() throws Exception {
		String[] invalid = {
				PARA.replace("\"mMasuCnt\":6", "\"mMasuCnt\":0"),
				PARA.replace("\"mMasuCnt\":6", "\"mMasuCnt\":5"),
				PARA.replace("\"mMasuCnt\":6", "\"mMasuCnt\":21"),
				PARA.replace("\"mMasuCnt\":6", "\"mMasuCnt\":100"),
				PARA.replace("\"mMode\":1", "\"mMode\":2"),
				PARA.replace("\"mMode\":1", "\"mMode\":-1"),
				PARA.replace("\"mType\":2", "\"mType\":4"),
				PARA.replace("\"mType\":2", "\"mType\":-1"),
				PARA.replace("\"mPlayer\":1", "\"mPlayer\":0"),
				PARA.replace("\"mPlayer\":1", "\"mPlayer\":5")
		};
		for (String para : invalid) {
			post("func", "setSetting", "para", PARA);
			assertRefused(400, post("func", "setSetting", "para", para));
			assertEquals("", post("func", "reversiPlay", "y", "0", "x", "2").dialog());
		}
	}

	@Test
	void validBoundariesAreAccepted() throws Exception {
		for (String para : new String[] { PARA, PARA.replace("\"mMasuCnt\":6", "\"mMasuCnt\":20"),
				PARA.replace("\"mPlayer\":1", "\"mPlayer\":3"), PARA.replace("\"mPlayer\":1", "\"mPlayer\":4") }) {
			assertEquals(200, post("func", "setSetting", "para", para).status);
		}
	}

	@Test
	void invalidCoordinatesShowErrorAndKeepTheGamePlayable() throws Exception {
		String[][] invalidMoves = {
				{ "y", "abc", "x", "3" },
				{ "x", "3" },
				{ "y", "1" },
				{ "y", "99999999999", "x", "3" },
				{ "y", "-1", "x", "3" },
				{ "y", "6", "x", "3" }
		};
		for (String[] move : invalidMoves) {
			post("func", "setSetting", "para", PARA);
			String[] parameters = new String[move.length + 2];
			parameters[0] = "func";
			parameters[1] = "reversiPlay";
			System.arraycopy(move, 0, parameters, 2, move.length);
			Reply invalid = post(parameters);
			assertEquals(200, invalid.status);
			assertEquals("エラー", invalid.dialog());
			assertEquals("", post("func", "reversiPlay", "y", "0", "x", "2").dialog());
		}
		post("func", "setSetting", "para", PARA.replace("\"mMasuCnt\":6", "\"mMasuCnt\":20"));
		Reply outside20 = post("func", "reversiPlay", "y", "20", "x", "3");
		assertEquals(200, outside20.status);
		assertEquals("エラー", outside20.dialog());
		assertEquals("", post("func", "reversiPlay", "y", "4", "x", "6").dialog());
	}

	@Test
	void resumeStartsNewGameWithoutGameAndContinuesMatchingGame() throws Exception {
		Reply start = post("func", "resume", "para", PARA);
		assertEquals("プレイヤー1の番です ", start.value("CurColMsg", 1));
		post("func", "reversiPlay", "y", "0", "x", "2");
		Reply resumed = post("func", "resume", "para", PARA);
		assertEquals("プレイヤー2の番です ", resumed.value("CurColMsg", 1));
		assertEquals("1", resumed.stoneAt("0", "2"));
	}

	@Test
	void resumeStartsNewGameWhenGameIdentityChanges() throws Exception {
		String[] changed = {
				PARA.replace("\"mMode\":1", "\"mMode\":0"),
				PARA.replace("\"mType\":2", "\"mType\":1"),
				PARA.replace("\"mPlayer\":1", "\"mPlayer\":2"),
				PARA.replace("\"mMasuCnt\":6", "\"mMasuCnt\":8")
		};
		for (String para : changed) {
			post("func", "setSetting", "para", PARA);
			post("func", "reversiPlay", "y", "0", "x", "2");
			Reply resumed = post("func", "resume", "para", para);
			assertEquals("0", resumed.stoneAt("0", "2"));
		}
	}

	@Test
	void resumeAndRedrawKeepAssistMarksOff() throws Exception {
		String para = PARA.replace("\"mAssist\":1", "\"mAssist\":0");
		post("func", "setSetting", "para", PARA);
		assertEquals("1", post("func", "reversiPlay", "y", "0", "x", "2").stoneAt("0", "2"));
		for (Reply reply : new Reply[] { post("func", "resume", "para", para), post("func", "redraw") }) {
			assertEquals(36, reply.lastMarks().size());
			assertEquals("1", reply.stoneAt("0", "2"));
			for (String mark : reply.lastMarks().values()) assertEquals("0", mark);
		}
	}

	@Test
	void endedGameCannotResumeAndRedrawSendsOneResultWithoutMarks() throws Exception {
		post("func", "setSetting", "para", PARA);
		ReversiPlay play = (ReversiPlay) session.get("rvPlay");
		play.setmGameEndSts(1);
		Reply resumed = post("func", "resume", "para", PARA);
		assertEquals("プレイヤー1の番です ", resumed.value("CurColMsg", 1));
		play = (ReversiPlay) session.get("rvPlay");
		play.setmGameEndSts(1);
		Reply redrawn = post("func", "redraw");
		assertEquals(1, redrawn.count("ViewMsgDlg"));
		assertEquals("ゲーム終了", redrawn.dialog());
		assertEquals(36, redrawn.lastMarks().size());
		for (String mark : redrawn.lastMarks().values()) assertEquals("0", mark);
	}

	@Test
	void invalidResumeKeepsTheCurrentGame() throws Exception {
		post("func", "setSetting", "para", PARA);
		post("func", "reversiPlay", "y", "0", "x", "2");
		assertRefused(400, post("func", "resume", "para", "{"));
		assertEquals("", post("func", "reversiPlay", "y", "0", "x", "0").dialog());
	}

	@Test
	void redrawConflictsWithoutGameAndRedrawsWithoutChangingIt() throws Exception {
		assertRefused(409, post("func", "redraw"));
		post("func", "setSetting", "para", PARA);
		post("func", "reversiPlay", "y", "0", "x", "2");
		Reply redrawn = post("func", "redraw");
		assertEquals(36, redrawn.lastMarks().size());
		assertEquals("プレイヤー2の番です ", redrawn.value("CurColMsg", 1));
		assertEquals("", post("func", "reversiPlay", "y", "0", "x", "0").dialog());
	}

	@Test
	void undoConflictsWithoutGameAndRestoresPreviousTurn() throws Exception {
		assertRefused(409, post("func", "undo"));
		post("func", "setSetting", "para", PARA);
		post("func", "reversiPlay", "y", "0", "x", "2");
		Reply undone = post("func", "undo");
		assertEquals("", undone.value("Moves", 1));
		assertEquals("", undone.value("Moves", 2));
		assertEquals("プレイヤー1の番です ", undone.value("CurColMsg", 1));
	}

	@Test
	void unknownCommandDoesNothing() throws Exception {
		assertRefused(200, post("func", "notACommand"));
		assertRefused(200, post());
		assertEquals(0, session.size());
	}

	@Test
	void filterMakesBrowsersCheckTheFiles() throws Exception {
		Reply reply = new Reply();
		int[] calls = { 0 };
		FilterChain chain = (request, response) -> calls[0]++;
		new NoCacheFilter().doFilter(null, response(reply, new StringWriter()), chain);
		assertEquals("no-cache", reply.headers.get("Cache-Control"));
		assertEquals(1, calls[0]);
	}

	/** A restart loses the sessions, but not the cookies of the browser. */
	private void restartServer() {
		session.clear();
	}

	@Test
	void gameContinuesAfterARestart() throws Exception {
		post("func", "setSetting", "para", PARA);
		post("func", "reversiPlay", "y", "0", "x", "2");
		List<Map<String, Object>> before = post("func", "redraw").funcs;
		restartServer();
		assertEquals(before, post("func", "redraw").funcs);
		restartServer();
		assertEquals(before, post("func", "resume", "para", PARA).funcs);
		restartServer();
		assertEquals("1c1 2a1", post("func", "reversiPlay", "y", "0", "x", "0").value("Moves", 1));
		restartServer();
		assertEquals("1c1", post("func", "undo").value("Moves", 1));
		restartServer();
		assertEquals("", post("func", "reset").value("Moves", 1));
	}

	@Test
	void damagedCookieIsLikeNoGame() throws Exception {
		for (String value : new String[] { "", "damaged", "2.1.2.1.1.0.1.6.0.00" }) {
			savedGame = value;
			for (String func : new String[] { "redraw", "undo", "reset", "reversiPlay" }) {
				Reply reply = post("func", func, "y", "0", "x", "2");
				assertRefused(409, reply);
				assertEquals(null, reply.cookie);
			}
		}
		assertEquals("", post("func", "resume", "para", PARA).value("Moves", 1));
	}

	@Test
	void theGameOfTheSessionIsPreferredToTheCookie() throws Exception {
		post("func", "setSetting", "para", PARA);
		post("func", "reversiPlay", "y", "0", "x", "2");
		savedGame = "2.1.2.1.1.0.1.8.0.";
		assertEquals("1c1", post("func", "redraw").value("Moves", 1));
	}

	@Test
	void gameCookieIsProtected() throws Exception {
		Cookie cookie = post("func", "setSetting", "para", PARA).cookie;
		assertEquals("2.1.2.1.1.0.1.6.0.", cookie.getValue());
		assertEquals("/FrontController", cookie.getPath());
		assertEquals(2592000, cookie.getMaxAge());
		assertEquals(true, cookie.isHttpOnly());
		assertEquals("Lax", cookie.getAttribute("SameSite"));
		assertEquals(false, cookie.getSecure());
		https = true;
		assertEquals(true, post("func", "redraw").cookie.getSecure());
	}

	@Test
	void refusedAndUnknownCommandsDoNotWriteTheCookie() throws Exception {
		assertEquals(null, post("func", "setSetting", "para", "{").cookie);
		assertEquals(null, post("func", "redraw").cookie);
		post("func", "setSetting", "para", PARA);
		assertEquals(null, post("func", "setSetting", "para", "{").cookie);
		assertEquals(null, post("func", "notACommand").cookie);
	}

	@Test
	void theEndOfTheGameRemovesTheCookie() throws Exception {
		Reply reply = post("func", "setSetting", "para", PARA);
		while (reply.count("GameResult") == 0) {
			String[] square = reply.lastMarks().entrySet().stream().filter(e -> !"0".equals(e.getValue())).findFirst().orElseThrow().getKey().split(",");
			post("func", "reversiPlay", "y", square[0], "x", square[1]);
			reply = post("func", "redraw");
		}
		assertEquals(0, reply.cookie.getMaxAge());
		assertEquals("", reply.cookie.getValue());
		restartServer();
		assertRefused(409, post("func", "redraw"));
	}

	/** Two requests of one browser must not change the game at the same time, for example after a double click. */
	@Test
	void requestsOfOneSessionTakeTurns() throws Exception {
		post("func", "setSetting", "para", PARA);
		Thread second = new Thread(() -> {
			try {
				post("func", "undo");
			} catch (Exception ex) {
				throw new IllegalStateException(ex);
			}
		});
		synchronized (httpSession) {
			second.start();
			while (second.getState() != Thread.State.BLOCKED && second.getState() != Thread.State.TERMINATED) Thread.sleep(1);
			assertEquals(Thread.State.BLOCKED, second.getState());
		}
		second.join();
	}
}
