////////////////////////////////////////////////////////////////////////////////
///	@file			FrontController.java
///	@brief			フロントコントローラークラス実装ファイル
///	@author			Yuta Yoshinaga
///	@date			2018.04.01
///	$Version:		$
///	$Revision:		$
///
/// (c) 2018 Yuta Yoshinaga.
///
/// Released under the MIT License. See the LICENSE file for details.
///
////////////////////////////////////////////////////////////////////////////////

package jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.CallbacksJson;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.FuncsJson;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ResJson;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPlay;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPlayDelegate;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPlayInterface;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiSetting;
import net.arnx.jsonic.JSON;

////////////////////////////////////////////////////////////////////////////////
///	@class		FrontController
///	@brief		Servlet implementation class FrontController
///
////////////////////////////////////////////////////////////////////////////////
@WebServlet("/FrontController")
public class FrontController extends HttpServlet implements ReversiPlayInterface{
	private static final long serialVersionUID = 1L;			//!< シリアルバージョン

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			コンストラクタ
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	/// @see HttpServlet#HttpServlet()
	///
	////////////////////////////////////////////////////////////////////////////////
	public FrontController() {
		super();
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			POST
	///	@param[in]		request	HTTPリクエスト
	///	@param[in,out]	response	HTTPレスポンス
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	/// @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	///
	////////////////////////////////////////////////////////////////////////////////
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(true);
		String json;
		// 同じブラウザの二つの要求（たとえば二度押し）が同じ対局を同時に変えないようにする。
		synchronized (session) {
			json = answer(request, response, session);
		}
		response.setContentType("application/json");
		response.setCharacterEncoding("utf-8");
		System.out.println(json);
		response.getWriter().append(json);
	}

	/// @brief 要求を処理し、応答の JSON を作る
	/// @param[in] request	HTTPリクエスト
	/// @param[in] response	HTTPレスポンス
	/// @param[in] session	対局を持つセッション
	/// @return 応答の JSON
	private String answer(HttpServletRequest request, HttpServletResponse response, HttpSession session) {
		ResJson resJson = new ResJson();
		resJson.setAuth("");
		resJson.setCallbacks(new CallbacksJson());
		String func = request.getParameter("func");
		ReversiPlay rvPlay = (ReversiPlay) session.getAttribute("rvPlay");
		if (rvPlay == null) {
			rvPlay = GameCookie.read(request);
			if (rvPlay != null) rvPlay.setmDelegate(new ReversiPlayDelegate((ReversiPlayInterface)this));
		}
		if ("setSetting".equals(func) || "resume".equals(func)) {
			String para = request.getParameter("para");
			ReversiSetting setting = null;
			try {
				if (para != null && !para.trim().isEmpty()) setting = JSON.decode(para, ReversiSetting.class);
			} catch (RuntimeException ex) {
				System.out.println("setSetting para could not be interpreted");
			}
			if (setting == null || !setting.checkValues()) {
				response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			} else {
				boolean started = rvPlay != null;
				if (!started) {
					rvPlay = new ReversiPlay();
					rvPlay.setmDelegate(new ReversiPlayDelegate((ReversiPlayInterface)this));
				}
				rvPlay.setmCallbacks(new CallbacksJson());
				if (!started || !"resume".equals(func) || !rvPlay.continueGame(setting)) {
					rvPlay.setmSetting(setting);
					rvPlay.reset();
				}
				saveGame(session, request, response, rvPlay);
				resJson.setAuth("[SUCCESS]");
				resJson.setCallbacks(rvPlay.getmCallbacks());
			}
		} else if ("redraw".equals(func)) {
			if (rvPlay == null) {
				response.setStatus(HttpServletResponse.SC_CONFLICT);
			} else {
				rvPlay.setmCallbacks(new CallbacksJson());
				rvPlay.redraw();
				saveGame(session, request, response, rvPlay);
				resJson.setAuth("[SUCCESS]");
				resJson.setCallbacks(rvPlay.getmCallbacks());
			}
		} else if ("undo".equals(func)) {
			if (rvPlay == null) {
				response.setStatus(HttpServletResponse.SC_CONFLICT);
			} else {
				rvPlay.setmCallbacks(new CallbacksJson());
				rvPlay.undo();
				saveGame(session, request, response, rvPlay);
				resJson.setAuth("[SUCCESS]");
				resJson.setCallbacks(rvPlay.getmCallbacks());
			}
		} else if ("reset".equals(func) || "reversiPlay".equals(func)) {
			if (rvPlay == null) {
				response.setStatus(HttpServletResponse.SC_CONFLICT);
			} else {
				rvPlay.setmCallbacks(new CallbacksJson());
				if ("reset".equals(func)) rvPlay.reset();
				else rvPlay.play(parseCoordinate(request.getParameter("y")), parseCoordinate(request.getParameter("x")));
				saveGame(session, request, response, rvPlay);
				resJson.setAuth("[SUCCESS]");
				resJson.setCallbacks(rvPlay.getmCallbacks());
			}
		}
		return JSON.encode(resJson);
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 対局をセッションと Cookie に保存
	/// @param[in] session	HTTP セッション
	/// @param[in] request	HTTP リクエスト
	/// @param[in] response	HTTP レスポンス
	/// @param[in] play	対局
	private static void saveGame(HttpSession session, HttpServletRequest request, HttpServletResponse response, ReversiPlay play) {
		session.setAttribute("rvPlay", play);
		GameCookie.write(request, response, play);
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			座標パラメータを整数に変換
	///	@param[in]		value	座標文字列
	///	@return			整数に変換できない場合は -1
	////////////////////////////////////////////////////////////////////////////////
	private static int parseCoordinate(String value) {
		try {
			return Integer.parseInt(value);
		} catch (NumberFormatException ex) {
			return -1;
		}
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			メッセージダイアログ
	///	@param[in]		title	タイトル
	///	@param[in]		msg	メッセージ
	///	@return			FuncsJson
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public FuncsJson ViewMsgDlg(String title , String msg)
	{
		FuncsJson funcs = new FuncsJson();
		funcs.setFunc("ViewMsgDlg");
		funcs.setParam1(title);
		funcs.setParam2(msg);
		System.out.println("ViewMsgDlg title = " + title + " msg = " + msg);
		return funcs;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			1マス描画
	///	@param[in]		y	Y座標
	///	@param[in]		x	X座標
	///	@param[in]		sts	ステータス
	///	@param[in]		bk	背景
	///	@param[in]		text	テキスト
	///	@return			FuncsJson
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public FuncsJson DrawSingle(int y, int x, int sts, int bk, String text)
	{
		FuncsJson funcs = new FuncsJson();
		funcs.setFunc("DrawSingle");
		funcs.setParam1(String.valueOf(y));
		funcs.setParam2(String.valueOf(x));
		funcs.setParam3(String.valueOf(sts));
		funcs.setParam4(String.valueOf(bk));
		funcs.setParam5(text);
		System.out.println("DrawSingle y = " + y + " x = " + x + " sts = " + sts + " bk = " + bk + " text = " + text);
		return funcs;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			現在の色メッセージ
	///	@param[in]		text	テキスト
	///	@return			FuncsJson
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public FuncsJson CurColMsg(String text)
	{
		FuncsJson funcs = new FuncsJson();
		funcs.setFunc("CurColMsg");
		funcs.setParam1(text);
		System.out.println("CurColMsg text = " + text);
		return funcs;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			現在のステータスメッセージ
	///	@param[in]		text	テキスト
	///	@return			FuncsJson
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public FuncsJson CurStsMsg(String text)
	{
		FuncsJson funcs = new FuncsJson();
		funcs.setFunc("CurStsMsg");
		funcs.setParam1(text);
		System.out.println("CurStsMsg text = " + text);
		return funcs;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ウェイト
	///	@param[in]		time	ウェイト時間(msec)
	///	@return			FuncsJson
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public FuncsJson Wait(int time)
	{
		FuncsJson funcs = new FuncsJson();
		funcs.setFunc("Wait");
		funcs.setParam1(String.valueOf(time));
		System.out.println("Wait time = " + time);
		return funcs;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			最後の着手位置
	///	@param[in]		y	Y座標
	///	@param[in]		x	X座標
	///	@return			FuncsJson
	////////////////////////////////////////////////////////////////////////////////
	public FuncsJson LastMove(int y, int x)
	{
		FuncsJson funcs = new FuncsJson();
		funcs.setFunc("LastMove");
		funcs.setParam1(String.valueOf(y));
		funcs.setParam2(String.valueOf(x));
		System.out.println("LastMove y = " + y + " x = " + x);
		return funcs;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			着手の一覧
	///	@param[in]		moves	着手の一覧
	///	@param[in]		canUndo	待ったができるか
	///	@return			FuncsJson
	////////////////////////////////////////////////////////////////////////////////
	public FuncsJson Moves(String moves, boolean canUndo)
	{
		FuncsJson funcs = new FuncsJson();
		funcs.setFunc("Moves");
		funcs.setParam1(moves);
		funcs.setParam2(canUndo ? "1" : "");
		return funcs;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			対局結果
	///	@param[in]		winner	勝者の色。引き分けは 0
	///	@param[in]		player	プレイヤーの色
	///	@param[in]		level	CPU の強さ
	///	@return			FuncsJson
	////////////////////////////////////////////////////////////////////////////////
	public FuncsJson GameResult(int winner, int player, int level)
	{
		FuncsJson funcs = new FuncsJson();
		funcs.setFunc("GameResult");
		funcs.setParam1(String.valueOf(winner));
		funcs.setParam2(String.valueOf(player));
		funcs.setParam3(String.valueOf(level));
		System.out.println("GameResult winner = " + winner + " player = " + player + " level = " + level);
		return funcs;
	}

}
