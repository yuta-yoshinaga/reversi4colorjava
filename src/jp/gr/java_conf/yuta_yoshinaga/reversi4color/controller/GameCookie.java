package jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller;

import java.util.regex.Pattern;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiConst;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPlay;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiSetting;

////////////////////////////////////////////////////////////////////////////////
/// @brief 進行中の対局をブラウザの cookie に保存する。サーバーは再起動でセッションを失うため
////////////////////////////////////////////////////////////////////////////////
public final class GameCookie {
	private static final String NAME = "reversi-game";						//!< cookie の名前
	private static final String PATH = "/FrontController";					//!< cookie を送るパス
	private static final int MAX_AGE = 30 * 24 * 60 * 60;					//!< cookie の期限(秒)
	/// 項目の並びの版。並びを変えるときは番号を上げ、前の版も読む
	private static final String FORMAT = "2";
	private static final int FIELDS = 10;									//!< 項目の数
	private static final int RADIX = 36;									//!< 座標 1 つを 1 文字で表す基数
	/// 値の最大の長さ。設定に 64 文字、着手 1 つに 2 文字
	private static final int MAX_LENGTH = 64 + 2 * ReversiConst.DEF_MASU_CNT_MAX_VAL * ReversiConst.DEF_MASU_CNT_MAX_VAL;
	private static final Pattern NUMBER = Pattern.compile("[0-9]{1,9}");	//!< 設定の形
	private static final Pattern MOVES = Pattern.compile("[0-9a-z]*");		//!< 着手の形

	/// @brief インスタンスは作らない
	private GameCookie() {
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 対局を文字列にする
	/// @param[in] play 進行中の対局
	/// @return 版、設定、待ったの有無、着手をピリオドでつないだ文字列
	public static String encode(ReversiPlay play) {
		ReversiSetting s = play.getmSetting();
		StringBuilder value = new StringBuilder(FORMAT);
		int[] fields = { s.getmMode(), s.getmType(), s.getmPlayer(), s.getmAssist(), s.getmGameSpd(), s.getmEndAnim(),
				s.getmMasuCnt(), play.undone() ? 1 : 0 };
		for (int field : fields) value.append('.').append(field);
		value.append('.');
		for (int[] move : play.moves()) {
			value.append(Character.forDigit(move[0], RADIX)).append(Character.forDigit(move[1], RADIX));
		}
		return value.toString();
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 文字列から対局を復元する。ブラウザの値は信用せず、続けられない値なら IllegalArgumentException
	/// @param[in] value cookie の値
	/// @return 復元した対局
	public static ReversiPlay decode(String value) {
		if (value.length() > MAX_LENGTH) throw new IllegalArgumentException("too long");
		String[] fields = value.split("\\.", -1);
		if (fields.length != FIELDS || !FORMAT.equals(fields[0])) throw new IllegalArgumentException("unknown format");
		int[] numbers = new int[FIELDS - 2];
		for (int i = 0; i < numbers.length; i++) {
			if (!NUMBER.matcher(fields[i + 1]).matches()) throw new IllegalArgumentException("invalid number");
			numbers[i] = Integer.parseInt(fields[i + 1]);
		}
		String digits = fields[FIELDS - 1];
		if (numbers[7] > 1 || digits.length() % 2 != 0 || !MOVES.matcher(digits).matches()) {
			throw new IllegalArgumentException("invalid moves");
		}
		ReversiSetting setting = new ReversiSetting();
		setting.setmMode(numbers[0]);
		setting.setmType(numbers[1]);
		setting.setmPlayer(numbers[2]);
		setting.setmAssist(numbers[3]);
		setting.setmGameSpd(numbers[4]);
		setting.setmEndAnim(numbers[5]);
		setting.setmMasuCnt(numbers[6]);
		int[][] moves = new int[digits.length() / 2][];
		for (int i = 0; i < moves.length; i++) {
			moves[i] = new int[] { Character.digit(digits.charAt(2 * i), RADIX), Character.digit(digits.charAt(2 * i + 1), RADIX) };
		}
		return ReversiPlay.restore(setting, moves, numbers[7] == 1);
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief リクエストの cookie から対局を復元する
	/// @param[in] request HTTPリクエスト
	/// @return 対局。cookie がないか、続けられない値なら null
	public static ReversiPlay read(HttpServletRequest request) {
		Cookie[] cookies = request.getCookies();
		if (cookies == null) return null;
		for (Cookie cookie : cookies) {
			if (!NAME.equals(cookie.getName())) continue;
			try {
				return decode(cookie.getValue());
			} catch (IllegalArgumentException ex) {
				System.out.println("ignore saved game: " + ex.getMessage());
			}
		}
		return null;
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 対局を応答の cookie に入れる。終わった対局なら cookie を消す
	/// @param[in] request HTTPリクエスト
	/// @param[in,out] response HTTPレスポンス
	/// @param[in] play 対局
	public static void write(HttpServletRequest request, HttpServletResponse response, ReversiPlay play) {
		Cookie cookie = new Cookie(NAME, play.ended() ? "" : encode(play));
		cookie.setPath(PATH);
		cookie.setMaxAge(play.ended() ? 0 : MAX_AGE);
		cookie.setHttpOnly(true);
		cookie.setSecure(request.isSecure());
		cookie.setAttribute("SameSite", "Lax");
		response.addCookie(cookie);
	}
}
