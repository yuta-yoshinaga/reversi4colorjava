////////////////////////////////////////////////////////////////////////////////
///	@file			ReversiPlay.java
///	@brief			リバーシプレイクラス実装ファイル
///	@author			Yuta Yoshinaga
///	@date			2018.04.01
///	$Version:		$
///	$Revision:		$
///
/// Copyright (c) 2018 Yuta Yoshinaga. All Rights reserved.
///
/// - 本ソフトウェアの一部又は全てを無断で複写複製（コピー）することは、
///   著作権侵害にあたりますので、これを禁止します。
/// - 本製品の使用に起因する侵害または特許権その他権利の侵害に関しては
///   当社は一切その責任を負いません。
///
////////////////////////////////////////////////////////////////////////////////

package jp.gr.java_conf.yuta_yoshinaga.reversi4color.model;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Random;

////////////////////////////////////////////////////////////////////////////////
///	@class		ReversiPlay
///	@brief		リバーシプレイクラス
///
////////////////////////////////////////////////////////////////////////////////
public class ReversiPlay implements Serializable
{
	private Reversi mReversi;								//!< リバーシクラス
	private ReversiSetting mSetting;						//!< リバーシ設定クラス
	private int mCurColor;									//!< 現在の色
	private ReversiPoint[] mCpu;							//!< CPU用ワーク
	private ReversiPoint[] mEdge;							//!< CPU用角マスワーク
	private int mGameEndSts;								//!< ゲーム終了ステータス
	private int mPlayLock;									//!< プレイロック
	private boolean mUndone;							//!< 待った使用済みフラグ
	private Random r;										//!< 乱数
	private ReversiPlayDelegate mDelegate;					//!< デリゲート
	private CallbacksJson mCallbacks;						//!< コールバック

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				Reversi getmReversi()
	///	@return			Reversi mReversi
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public Reversi getmReversi() {
		return mReversi;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setmReversi(Reversi mReversi)
	///	@param[in]		Reversi mReversi
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmReversi(Reversi mReversi) {
		this.mReversi = mReversi;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				ReversiSetting getmSetting()
	///	@return			ReversiSetting mSetting
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiSetting getmSetting() {
		return mSetting;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setmSetting(ReversiSetting mSetting)
	///	@param[in]		ReversiSetting mSetting
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmSetting(ReversiSetting mSetting) {
		this.mSetting = mSetting;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				int getmCurColor()
	///	@return			int mCurColor
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmCurColor() {
		return mCurColor;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setmCurColor(int mCurColor)
	///	@param[in]		int mCurColor
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmCurColor(int mCurColor) {
		this.mCurColor = mCurColor;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				ReversiPoint[] getmCpu()
	///	@return			ReversiPoint[] mCpu
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiPoint[] getmCpu() {
		return mCpu;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setmCpu(ReversiPoint[] mCpu)
	///	@param[in]		ReversiPoint[] mCpu
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmCpu(ReversiPoint[] mCpu) {
		this.mCpu = mCpu;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				ReversiPoint[] getmEdge()
	///	@return			ReversiPoint[] mEdge
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiPoint[] getmEdge() {
		return mEdge;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setmEdge(ReversiPoint[] mEdge)
	///	@param[in]		ReversiPoint[] mEdge
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmEdge(ReversiPoint[] mEdge) {
		this.mEdge = mEdge;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				int getmGameEndSts()
	///	@return			int mGameEndSts
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmGameEndSts() {
		return mGameEndSts;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setmGameEndSts(int mGameEndSts)
	///	@param[in]		int mGameEndSts
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmGameEndSts(int mGameEndSts) {
		this.mGameEndSts = mGameEndSts;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				int getmPlayLock()
	///	@return			int mPlayLock
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmPlayLock() {
		return mPlayLock;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setmPlayLock(int mPlayLock)
	///	@param[in]		int mPlayLock
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmPlayLock(int mPlayLock) {
		this.mPlayLock = mPlayLock;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				Random getR()
	///	@return			Random r
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public Random getR() {
		return r;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setR(Random r)
	///	@param[in]		Random r
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setR(Random r) {
		this.r = r;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				ReversiPlayDelegate getmDelegate()
	///	@return			ReversiPlayDelegate mDelegate
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiPlayDelegate getmDelegate() {
		return mDelegate;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setmDelegate(ReversiPlayDelegate mDelegate)
	///	@param[in]		ReversiPlayDelegate mDelegate
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmDelegate(ReversiPlayDelegate mDelegate) {
		this.mDelegate = mDelegate;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@fn				CallbacksJson getmCallbacks()
	///	@return			CallbacksJson mCallbacks
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public CallbacksJson getmCallbacks() {
		return mCallbacks;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@fn				void setmCallbacks(CallbacksJson mCallbacks)
	///	@param[in]		CallbacksJson mCallbacks
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmCallbacks(CallbacksJson mCallbacks) {
		this.mCallbacks = mCallbacks;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			コンストラクタ
	///	@fn				ReversiPlay()
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiPlay()
	{
		this.mReversi	= new Reversi(ReversiConst.DEF_MASU_CNT_MAX_VAL, ReversiConst.DEF_MASU_CNT_MAX_VAL);
		this.mSetting	= new ReversiSetting();
		this.mCpu		= new ReversiPoint[ReversiConst.DEF_MASU_CNT_MAX_VAL * ReversiConst.DEF_MASU_CNT_MAX_VAL];
		this.mEdge		= new ReversiPoint[ReversiConst.DEF_MASU_CNT_MAX_VAL * ReversiConst.DEF_MASU_CNT_MAX_VAL];
		for (int i = 0; i < (ReversiConst.DEF_MASU_CNT_MAX_VAL * ReversiConst.DEF_MASU_CNT_MAX_VAL); i++) {
			this.mCpu[i]	= new ReversiPoint();
			this.mEdge[i]	= new ReversiPoint();
		}
		this.mCurColor	= 0;
		this.mGameEndSts= 0;
		this.mPlayLock	= 0;
		this.r			= new Random();
		this.mDelegate	= null;
		this.mCallbacks	= null;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			リバーシプレイ
	///	@fn				void reversiPlay(int y, int x)
	///	@param[in]		int y			Y座標
	///	@param[in]		int x			X座標
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void reversiPlay(int y, int x)
	{
		if(this.mPlayLock == 1 || this.ended()) return;
		this.mPlayLock = 1;
		if (this.mReversi.setMasuSts(this.mCurColor, y, x) != 0) {
			this.ViewMsgDlgLocal("エラー", "そのマスには置けません。");
			this.mPlayLock = 0;
			return;
		}
		if (this.mSetting.getmType() == ReversiConst.DEF_TYPE_HARD) this.mReversi.AnalysisReversi(0, 0, 0, 0);
		if (this.mSetting.getmAssist() == ReversiConst.DEF_ASSIST_ON) {
			// *** メッセージ送信 *** //
			this.execMessage(ReversiConst.LC_MSG_ERASE_INFO_ALL, null);
		}
		this.sendDrawMsg(y, x);														// 描画
		this.sendLastMove();
		this.drawUpdate(ReversiConst.DEF_ASSIST_OFF);								// その他コマ描画
		int cpuEna = 0;
		int next = this.nextPlayable(this.mCurColor);
		if (next == ReversiConst.REVERSI_STS_NONE) {
			this.reversiPlayEnd();
		} else if (this.mSetting.getmMode() == ReversiConst.DEF_MODE_TWO) {			// 四人対戦
			this.mCurColor = next;
			this.drawUpdate(this.mSetting.getmAssist());							// 次のプレイヤーコマ描画
		} else if (next != this.mCurColor) {										// CPU対戦
			cpuEna = 1;
		} else if (this.mSetting.getmAssist() == ReversiConst.DEF_ASSIST_ON) {		// CPUはすべてパス
			this.execMessage(ReversiConst.LC_MSG_DRAW_INFO_ALL, null);
		}
		this.WaitLocal(cpuEna == 1 ? this.mSetting.getmPlayCpuInterVal() : 0);
		this.reversiPlaySub(cpuEna, next);
		this.mPlayLock = 0;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			リバーシプレイサブ
	///	@fn				void reversiPlaySub(int cpuEna, int tmpCol)
	///	@param[in]		int cpuEna
	///	@param[in]		int tmpCol
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void reversiPlaySub(int cpuEna, int tmpCol)
	{
		while (cpuEna == 1 && this.reversiPlayCpu(tmpCol, cpuEna) == 1) {
			tmpCol = this.nextPlayable(tmpCol);
			if (tmpCol == ReversiConst.REVERSI_STS_NONE) this.reversiPlayEnd();
			if (tmpCol == ReversiConst.REVERSI_STS_NONE || tmpCol == this.mCurColor) cpuEna = 0;
		}
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			リバーシプレイ終了
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void reversiPlayEnd()
	{
		if (this.mGameEndSts == 0) {
			this.mGameEndSts = 1;
			int waitTime = this.gameEndAnimExec();					// 終了アニメ実行
			this.mPlayLock = 1;
			this.WaitLocal(waitTime);
			this.sendResult();

			if (this.mSetting.getmEndAnim() == ReversiConst.DEF_END_ANIM_ON) {
				// *** メッセージ送信 *** //
				this.execMessage(ReversiConst.LC_MSG_CUR_COL, null);
				// *** メッセージ送信 *** //
				this.execMessage(ReversiConst.LC_MSG_CUR_STS, null);
			}
		}
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			結果メッセージ送信
	////////////////////////////////////////////////////////////////////////////////
	private void sendResult()
	{
		int mode = this.mSetting.getmMode();
		int player = mode == ReversiConst.DEF_MODE_ONE ? this.mSetting.getmPlayer() : 0;
		int level = mode == ReversiConst.DEF_MODE_ONE ? this.mSetting.getmType() : 0;
		int winner = this.winner(player);
		String msg;
		if (winner == ReversiConst.REVERSI_STS_NONE) msg = "引き分けです。";
		else if (mode == ReversiConst.DEF_MODE_TWO) msg = "プレイヤー" + winner + "の勝ちです。";
		else msg = winner == player ? "あなたの勝ちです。" : "あなたの負けです。";
		if (mode == ReversiConst.DEF_MODE_ONE && this.mUndone) {
			player = 0;
			level = 0;
			msg += "\n待ったを使ったので、戦績には数えません。";
		}
		if (this.mDelegate != null) this.mCallbacks.getFuncs().add(this.mDelegate.GameResult(winner, player, level));
		this.ViewMsgDlgLocal("ゲーム終了", this.score() + msg);
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			勝者の取得。最多の色が複数あるときは、プレイヤーの色、番号の小さい色の順に選ぶ
	///	@fn				int winner(int player)
	///	@param[in]		int player		CPU対戦のプレイヤーの色。四人対戦は0
	///	@return			勝者の色。4色とも同数なら0
	///
	////////////////////////////////////////////////////////////////////////////////
	private int winner(int player)
	{
		int most = 0;
		int same = 0;
		int winner = ReversiConst.REVERSI_STS_NONE;
		for (int color = ReversiConst.REVERSI_STS_MIN + 1; color <= ReversiConst.REVERSI_STS_MAX; color++) {
			int count = this.mReversi.getBetCnt(color);
			if (count > most) {
				most = count;
				same = 0;
				winner = color;
			}
			if (count == most) {
				same++;
				if (color == player) winner = color;
			}
		}
		return same == ReversiConst.REVERSI_STS_MAX ? ReversiConst.REVERSI_STS_NONE : winner;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			各プレイヤーのコマ数の文字列の取得
	///	@fn				String score()
	///	@return			コマ数の文字列
	///
	////////////////////////////////////////////////////////////////////////////////
	private String score()
	{
		StringBuilder text = new StringBuilder();
		for (int color = ReversiConst.REVERSI_STS_MIN + 1; color <= ReversiConst.REVERSI_STS_MAX; color++) {
			if (text.length() > 0) text.append(' ');
			text.append("プレイヤー").append(color).append(" = ").append(this.mReversi.getBetCnt(color));
		}
		return text.toString();
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲーム終了判定
	///	@return			終了時は true
	////////////////////////////////////////////////////////////////////////////////
	public boolean ended()
	{
		return this.mGameEndSts != 0;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			現在の対局設定で続行
	///	@param[in]		setting	新しい設定
	///	@return			続行できた場合は true
	////////////////////////////////////////////////////////////////////////////////
	public boolean continueGame(ReversiSetting setting)
	{
		if (this.ended() || this.mSetting.getmMode() != setting.getmMode()
				|| this.mSetting.getmType() != setting.getmType()
				|| this.mSetting.getmPlayer() != setting.getmPlayer()
				|| this.mSetting.getmMasuCnt() != setting.getmMasuCnt()) return false;
		this.mSetting = setting;
		this.applyGameSpd();
		this.redraw();
		return true;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			対局盤面を再描画
	////////////////////////////////////////////////////////////////////////////////
	public void redraw()
	{
		this.drawUpdateForcibly(this.ended() ? ReversiConst.DEF_ASSIST_OFF : this.mSetting.getmAssist());
		if (this.ended()) this.sendResult();
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲーム速度設定を反映
	////////////////////////////////////////////////////////////////////////////////
	private void applyGameSpd()
	{
		int end = ReversiConst.DEF_GAME_SPD_SLOW_END;
		if (this.mSetting.getmGameSpd() == ReversiConst.DEF_GAME_SPD_FAST) {
			this.mSetting.setmPlayDrawInterVal(ReversiConst.DEF_GAME_SPD_FAST_VAL);
			this.mSetting.setmPlayCpuInterVal(ReversiConst.DEF_GAME_SPD_FAST_VAL2);
			end = ReversiConst.DEF_GAME_SPD_FAST_END;
		} else if (this.mSetting.getmGameSpd() == ReversiConst.DEF_GAME_SPD_MID) {
			this.mSetting.setmPlayDrawInterVal(ReversiConst.DEF_GAME_SPD_MID_VAL);
			this.mSetting.setmPlayCpuInterVal(ReversiConst.DEF_GAME_SPD_MID_VAL2);
			end = ReversiConst.DEF_GAME_SPD_MID_END;
		} else {
			this.mSetting.setmPlayDrawInterVal(ReversiConst.DEF_GAME_SPD_SLOW_VAL);
			this.mSetting.setmPlayCpuInterVal(ReversiConst.DEF_GAME_SPD_SLOW_VAL2);
		}
		int size = this.mSetting.getmMasuCnt();
		this.mSetting.setmEndDrawInterVal(end / (size * size));
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			リバーシプレイコンピューター
	///	@fn				int reversiPlayCpu(int color, int cpuEna)
	///	@param[in]		int color		CPU色
	///	@param[in]		int cpuEna		CPU有効フラグ
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int reversiPlayCpu(int color, int cpuEna)
	{
		int update = 0;
		int setY;
		int setX;
		int [] othColor = new int [3];

		for (; ;) {
			if (cpuEna == 1) {
				cpuEna = 0;
				// *** CPU対戦 *** //
				int pCnt = this.mReversi.getPointCnt(color);
				ReversiPoint pInfo = this.mReversi.getPoint(color, r.nextInt(pCnt));
				if (pInfo != null) {
					setY = pInfo.getY();
					setX = pInfo.getX();
					if (this.mSetting.getmType() != ReversiConst.DEF_TYPE_EASY) {	// 強いコンピューター
						int cpuflg0, cpuflg1, cpuflg2, cpuflg3, mem, mem2, mem3, mem4, rcnt1, rcnt2, kadocnt, loop, pcnt, passCnt, othBet, ownBet, endZone;
						cpuflg0 = 0;
						cpuflg1 = 0;
						cpuflg2 = 0;
						cpuflg3 = 0;
						mem = -1;
						mem2 = -1;
						mem3 = -1;
						mem4 = -1;
						rcnt1 = 0;
						rcnt2 = 0;
						kadocnt = 0;
						loop = this.mSetting.getmMasuCnt() * this.mSetting.getmMasuCnt();
						pcnt = 0;
						passCnt = 0;
						if(color == ReversiConst.REVERSI_STS_BLACK){
							othColor[0] = ReversiConst.REVERSI_STS_WHITE;
							othColor[1] = ReversiConst.REVERSI_STS_BLUE;
							othColor[2] = ReversiConst.REVERSI_STS_RED;
						}else if(color == ReversiConst.REVERSI_STS_WHITE){
							othColor[0] = ReversiConst.REVERSI_STS_BLACK;
							othColor[1] = ReversiConst.REVERSI_STS_BLUE;
							othColor[2] = ReversiConst.REVERSI_STS_RED;
						}else if(color == ReversiConst.REVERSI_STS_BLUE){
							othColor[0] = ReversiConst.REVERSI_STS_BLACK;
							othColor[1] = ReversiConst.REVERSI_STS_WHITE;
							othColor[2] = ReversiConst.REVERSI_STS_RED;
						}else{
							othColor[0] = ReversiConst.REVERSI_STS_BLACK;
							othColor[1] = ReversiConst.REVERSI_STS_WHITE;
							othColor[2] = ReversiConst.REVERSI_STS_BLUE;
						}
						othBet = 0;
						for(int i=0;i<3;i++){
							othBet += this.mReversi.getBetCnt(othColor[i]);			// 対戦相手のコマ数
						}
						ownBet = this.mReversi.getBetCnt(color);					// 自分のコマ数
						endZone = 0;
						if ((loop - (othBet + ownBet)) <= 16) endZone = 1;			// ゲーム終盤フラグON
						for (int i = 0; i < loop; i++) {
							this.mCpu[i].setX(0);
							this.mCpu[i].setY (0);
							this.mEdge[i].setX(0);
							this.mEdge[i].setY(0);
						}

						for (int i = 0; i < this.mSetting.getmMasuCnt(); i++) {
							for (int j = 0; j < this.mSetting.getmMasuCnt(); j++) {
								if (this.mReversi.getMasuStsEna(color, i, j) != 0) {
									// *** 角の一つ手前なら別のとこに格納 *** //
									if (this.mReversi.getEdgeSideOne(i, j) == 0) {
										this.mEdge[kadocnt].setX(j);
										this.mEdge[kadocnt].setY(i);
										kadocnt++;
									} else {
										this.mCpu[rcnt1].setX(j);
										this.mCpu[rcnt1].setY(i);
										rcnt1++;
									}
									if (this.mSetting.getmType() == ReversiConst.DEF_TYPE_NOR) {
										// *** 角に置けるなら優先的にとらせるため場所を記憶させる *** //
										if (this.mReversi.getEdgeSideZero(i, j) == 0) {
											cpuflg1 = 1;
											rcnt2 = (rcnt1 - 1);
										}
										// *** 角の二つ手前も優先的にとらせるため場所を記憶させる *** //
										if (cpuflg1 == 0) {
											if (this.mReversi.getEdgeSideTwo(i, j) == 0) {
												cpuflg2 = 1;
												rcnt2 = (rcnt1 - 1);
											}
										}
										// *** 角の三つ手前も優先的にとらせるため場所を記憶させる *** //
										if (cpuflg1 == 0 && cpuflg2 == 0) {
											if (this.mReversi.getEdgeSideThree(i, j) == 0) {
												cpuflg0 = 1;
												rcnt2 = (rcnt1 - 1);
											}
										}
									}
									// *** パーフェクトゲームなら *** //
									if (this.mReversi.getMasuStsCnt(color, i, j) == othBet) {
										setY = i;
										setX = j;
										pcnt = 1;
									}
									// *** 相手をパスさせるなら *** //
									if (pcnt == 0) {
										if (this.mReversi.getPassEna(color, i, j) != 0) {
											setY = i;
											setX = j;
											passCnt = 1;
										}
									}
								}
							}
						}

						if (pcnt == 0 && passCnt == 0) {
							int badPoint = -1;
							int goodPoint = -1;
							int pointCnt = -1;
							int ownPointCnt = -1;
							ReversiAnz tmpAnz;
							if (rcnt1 != 0) {
								for (int i = 0; i < rcnt1; i++) {
									if (this.mSetting.getmType() == ReversiConst.DEF_TYPE_HARD) {
										tmpAnz = this.mReversi.getPointAnz(color, this.mCpu[i].getY(), this.mCpu[i].getX());
										if (tmpAnz != null) {
											if (badPoint == -1) {
												badPoint = tmpAnz.getBadPoint();
												goodPoint = tmpAnz.getGoodPoint();
												pointCnt = tmpAnz.getPointCnt();
												ownPointCnt = tmpAnz.getOwnPointCnt();
												mem2 = i;
												mem3 = i;
												mem4 = i;
											} else {
												if (tmpAnz.getBadPoint() < badPoint) {
													badPoint = tmpAnz.getBadPoint();
													mem2 = i;
												}
												if (goodPoint < tmpAnz.getGoodPoint()) {
													goodPoint = tmpAnz.getGoodPoint();
													mem3 = i;
												}
												if (tmpAnz.getPointCnt() < pointCnt) {
													pointCnt = tmpAnz.getPointCnt();
													ownPointCnt = tmpAnz.getOwnPointCnt();
													mem4 = i;
												} else if (tmpAnz.getPointCnt() == pointCnt) {
													if (ownPointCnt < tmpAnz.getOwnPointCnt()) {
														ownPointCnt = tmpAnz.getOwnPointCnt();
														mem4 = i;
													}
												}
											}
										}
									}
									if (this.mReversi.getMasuStsEna(color, this.mCpu[i].getY(), this.mCpu[i].getX()) == 2) {
										mem = i;
									}
								}
								if (mem2 != -1) {
									if (endZone != 0) {								// 終盤なら枚数重視
										if (mem3 != -1) {
											mem2 = mem3;
										}
									} else {
										if (mem4 != -1) {
											mem2 = mem4;
										}
									}
									mem = mem2;
								}
								if (mem == -1) mem = r.nextInt(rcnt1);
							} else if (kadocnt != 0) {
								for (int i = 0; i < kadocnt; i++) {
									if (this.mSetting.getmType() == ReversiConst.DEF_TYPE_HARD) {
										tmpAnz = this.mReversi.getPointAnz(color, this.mEdge[i].getY(), this.mEdge[i].getX());
										if (tmpAnz != null) {
											if (badPoint == -1) {
												badPoint = tmpAnz.getBadPoint();
												goodPoint = tmpAnz.getGoodPoint();
												pointCnt = tmpAnz.getPointCnt();
												ownPointCnt = tmpAnz.getOwnPointCnt();
												mem2 = i;
												mem3 = i;
												mem4 = i;
											} else {
												if (tmpAnz.getBadPoint() < badPoint) {
													badPoint = tmpAnz.getBadPoint();
													mem2 = i;
												}
												if (goodPoint < tmpAnz.getGoodPoint()) {
													goodPoint = tmpAnz.getGoodPoint();
													mem3 = i;
												}
												if (tmpAnz.getPointCnt() < pointCnt) {
													pointCnt = tmpAnz.getPointCnt();
													ownPointCnt = tmpAnz.getOwnPointCnt();
													mem4 = i;
												} else if (tmpAnz.getPointCnt() == pointCnt) {
													if (ownPointCnt < tmpAnz.getOwnPointCnt()) {
														ownPointCnt = tmpAnz.getOwnPointCnt();
														mem4 = i;
													}
												}
											}
										}
									}
									if (this.mReversi.getMasuStsEna(color, this.mEdge[i].getY(), this.mEdge[i].getX()) == 2) {
										mem = i;
									}
								}
								if (mem2 != -1) {
									if (endZone != 0) {								// 終盤なら枚数重視
										if (mem3 != -1) {
											mem2 = mem3;
										}
									} else {
										if (mem4 != -1) {
											mem2 = mem4;
										}
									}
									mem = mem2;
								}
								if (mem == -1) mem = r.nextInt(kadocnt);
								// *** 置いても平気な角があればそこに置く*** //
								for (int i = 0; i < kadocnt; i++) {
									if (this.mReversi.checkEdge(color, this.mEdge[i].getY(), this.mEdge[i].getX()) != 0) {
										if ((cpuflg0 == 0) && (cpuflg1 == 0) && (cpuflg2 == 0)) {
											cpuflg3 = 1;
											rcnt2 = i;
										}
									}
								}
							}
							if ((cpuflg1 == 0) && (cpuflg2 == 0) && (cpuflg0 == 0) && (cpuflg3 == 0)) {
								rcnt2 = mem;
							}
							if (rcnt1 != 0) {
								setY = this.mCpu[rcnt2].getY();
								setX = this.mCpu[rcnt2].getX();
							} else if (kadocnt != 0) {
								setY = this.mEdge[rcnt2].getY();
								setX = this.mEdge[rcnt2].getX();
							}
						}
					}

					if (this.mReversi.setMasuSts(color, setY, setX) == 0) {
						if (this.mSetting.getmType() == ReversiConst.DEF_TYPE_HARD) this.mReversi.AnalysisReversi(0, 0, 0, 0);
						this.sendDrawMsg(setY, setX);								// 描画
						this.sendLastMove();
						update = 1;
					}
				}
			} else {
				break;
			}
		}
		if (update == 1) {
			this.drawUpdate(ReversiConst.DEF_ASSIST_OFF);
			if (this.mSetting.getmAssist() == ReversiConst.DEF_ASSIST_ON) {
				// *** メッセージ送信 *** //
				this.execMessage(ReversiConst.LC_MSG_DRAW_INFO_ALL, null);
			}
		}

		return update;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			マス描画更新
	///	@fn				void drawUpdate(int assist)
	///	@param[in]		int assist	アシスト設定
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void drawUpdate(int assist)
	{
		if (assist == ReversiConst.DEF_ASSIST_ON) {
			for (int i = 0; i < this.mSetting.getmMasuCnt(); i++) {
				for (int j = 0; j < this.mSetting.getmMasuCnt(); j++) {
					this.sendDrawInfoMsg(i, j);
				}
			}
		}
		int waitTime = this.mSetting.getmPlayDrawInterVal();
		for (int i = 0; i < this.mSetting.getmMasuCnt(); i++) {
			for (int j = 0; j < this.mSetting.getmMasuCnt(); j++) {
				if(this.mReversi.getMasuSts(i,j) != this.mReversi.getMasuStsOld(i,j)){
					this.WaitLocal(waitTime);
					this.sendDrawMsg(i, j);
				}
			}
		}
		// *** メッセージ送信 *** //
		this.execMessage(ReversiConst.LC_MSG_CUR_COL, null);
		// *** メッセージ送信 *** //
		this.execMessage(ReversiConst.LC_MSG_CUR_STS, null);
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			マス描画強制更新
	///	@param[in]		assist	アシスト設定
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void drawUpdateForcibly(int assist)
	{
		// *** メッセージ送信 *** //
		this.execMessage(ReversiConst.LC_MSG_DRAW_ALL, null);
		if (assist == ReversiConst.DEF_ASSIST_ON) {
			// *** メッセージ送信 *** //
			this.execMessage(ReversiConst.LC_MSG_DRAW_INFO_ALL, null);
		} else {
			// *** メッセージ送信 *** //
			this.execMessage(ReversiConst.LC_MSG_ERASE_INFO_ALL, null);
		}
		// *** メッセージ送信 *** //
		this.sendLastMove();
		this.sendMoves();
		// *** メッセージ送信 *** //
		this.execMessage(ReversiConst.LC_MSG_CUR_COL, null);
		// *** メッセージ送信 *** //
		this.execMessage(ReversiConst.LC_MSG_CUR_STS, null);
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			リセット処理
	///	@fn				void reset()
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void reset()
	{
		this.applyGameSpd();
		boolean cpu = this.mSetting.getmMode() == ReversiConst.DEF_MODE_ONE;
		this.mCurColor = cpu ? this.mSetting.getmPlayer() : ReversiConst.REVERSI_STS_BLACK;
		this.mReversi.setMasuCnt(this.mSetting.getmMasuCnt());						// マスの数設定
		// *** プレイヤー1の色から始め、プレイヤーの番までCPUが打つ。プレイヤーが打てない局面になったらやり直す *** //
		int color;
		do {
			this.mReversi.reset();
			color = ReversiConst.REVERSI_STS_BLACK;
			while (color != ReversiConst.REVERSI_STS_NONE && color < this.mCurColor) {
				ReversiPoint point = this.mReversi.getPoint(color, r.nextInt(this.mReversi.getPointCnt(color)));
				this.mReversi.setMasuSts(color, point.getY(), point.getX());
				int next = this.nextPlayable(color);
				color = next < color ? ReversiConst.REVERSI_STS_NONE : next;
			}
		} while (color != this.mCurColor);
		if (this.mSetting.getmType() == ReversiConst.DEF_TYPE_HARD) this.mReversi.AnalysisReversi(0, 0, 0, 0);
		this.mPlayLock = 1;
		this.mGameEndSts = 0;
		this.mUndone = false;
		this.drawUpdateForcibly(this.mSetting.getmAssist());
		// *** 終了通知 *** //
		// *** メッセージ送信 *** //
		this.execMessage(ReversiConst.LC_MSG_DRAW_END, null);
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			次の色取得
	///	@fn				int getNextCol(int color)
	///	@param[in]		int color	現在の色
	///	@return			次の色
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getNextCol(int color)
	{
		int ret = color;
		if(color == ReversiConst.REVERSI_STS_BLACK)			ret = ReversiConst.REVERSI_STS_WHITE;
		else if(color == ReversiConst.REVERSI_STS_WHITE)	ret = ReversiConst.REVERSI_STS_BLUE;
		else if(color == ReversiConst.REVERSI_STS_BLUE)		ret = ReversiConst.REVERSI_STS_RED;
		else												ret = ReversiConst.REVERSI_STS_BLACK;
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			次にコマを置ける色の取得。置けない色は飛ばす
	///	@fn				int nextPlayable(int color)
	///	@param[in]		int color		今の色
	///	@return			次の色。どの色も置けないときは0
	///
	////////////////////////////////////////////////////////////////////////////////
	private int nextPlayable(int color)
	{
		for (int i = 0; i < ReversiConst.REVERSI_STS_MAX; i++) {
			color = this.getNextCol(color);
			if (this.mReversi.getColorEna(color) == 0) return color;
		}
		return ReversiConst.REVERSI_STS_NONE;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲーム終了アニメーション
	///	@fn				int gameEndAnimExec()
	///	@return			ウェイト時間
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int gameEndAnimExec()
	{
		int bCnt,wCnt,lCnt,rCnt,bCnt2,wCnt2,lCnt2,rCnt2,bEnd,wEnd,lEnd,rEnd;
		int ret = 0;

		if (this.mSetting.getmEndAnim() == ReversiConst.DEF_END_ANIM_ON) {
			bCnt = this.mReversi.getBetCnt(ReversiConst.REVERSI_STS_BLACK);
			wCnt = this.mReversi.getBetCnt(ReversiConst.REVERSI_STS_WHITE);
			lCnt = this.mReversi.getBetCnt(ReversiConst.REVERSI_STS_BLUE);
			rCnt = this.mReversi.getBetCnt(ReversiConst.REVERSI_STS_RED);

			// *** 色、コマ数表示消去 *** //
			// *** メッセージ送信 *** //
			this.execMessage(ReversiConst.LC_MSG_CUR_COL_ERASE, null);
			// *** メッセージ送信 *** //
			this.execMessage(ReversiConst.LC_MSG_CUR_STS_ERASE, null);

			this.WaitLocal(this.mSetting.getmEndInterVal());
			// *** マス消去 *** //
			for (int i = 0; i < this.mSetting.getmMasuCnt(); i++) {
				for (int j = 0; j < this.mSetting.getmMasuCnt(); j++) {
					this.mReversi.setMasuStsForcibly(ReversiConst.REVERSI_STS_NONE, i, j);
				}
			}
			// *** メッセージ送信 *** //
			this.execMessage(ReversiConst.LC_MSG_ERASE_ALL, null);
			this.sendLastMove();

			// *** マス描画 *** //
			bCnt2 = 0;
			wCnt2 = 0;
			lCnt2 = 0;
			rCnt2 = 0;
			bEnd = 0;
			wEnd = 0;
			lEnd = 0;
			rEnd = 0;
			for (int i = 0; i < this.mSetting.getmMasuCnt(); i++) {
				for (int j = 0; j < this.mSetting.getmMasuCnt(); j++) {
					if (bCnt2 < bCnt) {
						bCnt2++;
						this.mReversi.setMasuStsForcibly(ReversiConst.REVERSI_STS_BLACK, i, j);
						this.sendDrawMsg(i, j);
					} else {
						bEnd = 1;
					}
					if (wCnt2 < wCnt) {
						wCnt2++;
						this.mReversi.setMasuStsForcibly(ReversiConst.REVERSI_STS_WHITE, (this.mSetting.getmMasuCnt() - 1) - i, (this.mSetting.getmMasuCnt() - 1) - j);
						this.sendDrawMsg((this.mSetting.getmMasuCnt() - 1) - i, (this.mSetting.getmMasuCnt() - 1) - j);
					} else {
						wEnd = 1;
					}
					if(bEnd == 1){
						if(lCnt2 < lCnt){
							lCnt2++;
							this.mReversi.setMasuStsForcibly(ReversiConst.REVERSI_STS_BLUE,i,j);
							this.sendDrawMsg(i,j);
						}else{
							lEnd = 1;
						}
					}
					if(wEnd == 1){
						if(rCnt2 < rCnt){
							rCnt2++;
							this.mReversi.setMasuStsForcibly(ReversiConst.REVERSI_STS_RED,(this.mSetting.getmMasuCnt() - 1) - i,(this.mSetting.getmMasuCnt() - 1) - j);
							this.sendDrawMsg((this.mSetting.getmMasuCnt() - 1) - i,(this.mSetting.getmMasuCnt() - 1) - j);
						}else{
							rEnd = 1;
						}
					}
					if(bEnd == 1 && wEnd == 1 && lEnd == 1 && rEnd == 1){
						break;
					}else{
						this.WaitLocal(this.mSetting.getmEndDrawInterVal());
					}
				}
			}
			ret = 0;
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			最後の着手位置を送信。終了アニメーションは石を並べ替えるので、そのあとは位置なし(-1)
	////////////////////////////////////////////////////////////////////////////////
	private void sendLastMove()
	{
		int y = -1;
		int x = -1;
		if (!(this.ended() && this.mSetting.getmEndAnim() == ReversiConst.DEF_END_ANIM_ON) && this.mReversi.getHistoryCnt() > 0) {
			ReversiPoint point = this.mReversi.getHistory(this.mReversi.getHistoryCnt() - 1).getPoint();
			y = point.getY();
			x = point.getX();
		}
		if (this.mDelegate != null) this.mCallbacks.getFuncs().add(this.mDelegate.LastMove(y, x));
	}

	/// @brief 着手の一覧と、待ったができるかを送信
	private void sendMoves()
	{
		StringBuilder moves = new StringBuilder();
		for (int i = 0; i < this.mReversi.getHistoryCnt(); i++) {
			ReversiHistory history = this.mReversi.getHistory(i);
			if (moves.length() > 0) moves.append(' ');
			moves.append(history.getColor()).append((char) ('a' + history.getPoint().getX())).append(history.getPoint().getY() + 1);
		}
		if (this.mDelegate != null) this.mCallbacks.getFuncs().add(this.mDelegate.Moves(moves.toString(), this.movesToKeep() >= 0));
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 設定と着手から進行中の対局を復元。続けられない値なら IllegalArgumentException
	/// @param[in] setting 対局設定
	/// @param[in] moves 着手 {y, x} の一覧
	/// @param[in] undone 待ったを使ったか
	/// @return 復元した対局
	public static ReversiPlay restore(ReversiSetting setting, int[][] moves, boolean undone)
	{
		if (!setting.checkValues()) throw new IllegalArgumentException("invalid setting");
		ReversiPlay play = new ReversiPlay();
		play.mSetting = setting;
		play.applyGameSpd();
		play.mReversi.setMasuCnt(setting.getmMasuCnt());
		int turn = play.replay(moves);
		if (turn == ReversiConst.REVERSI_STS_NONE) throw new IllegalArgumentException("illegal move");
		// 進行中の対局では、応答のあとの手番の色は必ず打てる
		if (play.mReversi.getColorEna(turn) != 0) throw new IllegalArgumentException("ended game");
		if (setting.getmMode() == ReversiConst.DEF_MODE_ONE && turn != setting.getmPlayer()) throw new IllegalArgumentException("turn of the CPU");
		play.mCurColor = turn;
		play.mUndone = undone;
		return play;
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 着手一覧を返す
	/// @return 着手 {y, x} の一覧
	public int[][] moves()
	{
		int count = this.mReversi.getHistoryCnt();
		int[][] result = new int[count][2];
		for (int i = 0; i < count; i++) {
			ReversiPoint point = this.mReversi.getHistory(i).getPoint();
			result[i][0] = point.getY();
			result[i][1] = point.getX();
		}
		return result;
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 待ったのあとに残す手数を返す
	/// @return 残す手数。戻せないときは -1
	private int movesToKeep()
	{
		int count = this.mReversi.getHistoryCnt();
		if (this.ended()) return -1;
		if (this.mSetting.getmMode() == ReversiConst.DEF_MODE_TWO) return count - 1;
		for (int i = count - 1; i >= 0; i--) {
			if (this.mReversi.getHistory(i).getColor() == this.mCurColor) return i;
		}
		return -1;
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 最初の盤から着手を打ち直す
	/// @param[in] moves 着手 {y, x} の一覧
	/// @return 次の手番。打てない手があれば REVERSI_STS_NONE
	private int replay(int[][] moves)
	{
		this.mReversi.reset();
		int color = ReversiConst.REVERSI_STS_BLACK;
		for (int[] move : moves) {
			if (this.mReversi.setMasuSts(color, move[0], move[1]) != 0) return ReversiConst.REVERSI_STS_NONE;
			int next = this.nextPlayable(color);
			if (next != ReversiConst.REVERSI_STS_NONE) color = next;
		}
		return color;
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 待った。二人対戦は 1 手、CPU 対戦は自分の番まで戻して描き直す
	public void undo()
	{
		int keep = this.movesToKeep();
		if (keep >= 0) {
			this.mCurColor = this.replay(Arrays.copyOf(this.moves(), keep));
			this.mUndone = true;
		}
		this.redraw();
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief プレイヤーの着手を進め、着手の一覧を送信
	/// @param[in] y Y 座標
	/// @param[in] x X 座標
	public void play(int y, int x)
	{
		this.reversiPlay(y, x);
		this.sendMoves();
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief この対局で待ったを使ったかを返す
	/// @return 使ったなら true
	public boolean undone()
	{
		return this.mUndone;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			描画メッセージ送信
	///	@fn				void sendDrawMsg(int y, int x)
	///	@param[in]		int y			Y座標
	///	@param[in]		int x			X座標
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void sendDrawMsg(int y, int x)
	{
		ReversiPoint mTmpPoint = new ReversiPoint();
		mTmpPoint.setY(y);
		mTmpPoint.setX(x);
		// *** メッセージ送信 *** //
		this.execMessage(ReversiConst.LC_MSG_DRAW, mTmpPoint);
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			情報描画メッセージ送信
	///	@fn				void sendDrawInfoMsg(int y, int x)
	///	@param[in]		int y			Y座標
	///	@param[in]		int x			X座標
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void sendDrawInfoMsg(int y, int x)
	{
		ReversiPoint mTmpPoint = new ReversiPoint();
		mTmpPoint.setY(y);
		mTmpPoint.setX(x);
		// *** メッセージ送信 *** //
		this.execMessage(ReversiConst.LC_MSG_DRAW_INFO, mTmpPoint);
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			メッセージ
	///	@fn				void execMessage(int what, Object obj)
	///	@param[in]		int what
	///	@param[in]		Object obj
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	private void execMessage(int what, Object obj)
	{
		int dMode, dBack, dCnt;
		if (what == ReversiConst.LC_MSG_DRAW) {
			// *** マス描画 *** //
			ReversiPoint msgPoint = (ReversiPoint)obj;
			dMode = this.mReversi.getMasuSts(msgPoint.getY(), msgPoint.getX());
			dBack = this.mReversi.getMasuStsEna(this.mCurColor, msgPoint.getY(), msgPoint.getX());
			dCnt = this.mReversi.getMasuStsCnt(this.mCurColor, msgPoint.getY(), msgPoint.getX());
			this.DrawSingleLocal(msgPoint.getY(), msgPoint.getX(), dMode, dBack, String.valueOf(dCnt));
		} else if (what == ReversiConst.LC_MSG_ERASE) {
			// *** マス消去 *** //
			ReversiPoint msgPoint = (ReversiPoint)obj;
			this.DrawSingleLocal(msgPoint.getY(), msgPoint.getX(), 0, 0, "0");
		} else if (what == ReversiConst.LC_MSG_DRAW_INFO) {
			// *** マス情報描画 *** //
			ReversiPoint msgPoint = (ReversiPoint)obj;
			dMode = this.mReversi.getMasuSts(msgPoint.getY(), msgPoint.getX());
			dBack = this.mReversi.getMasuStsEna(this.mCurColor, msgPoint.getY(), msgPoint.getX());
			dCnt = this.mReversi.getMasuStsCnt(this.mCurColor, msgPoint.getY(), msgPoint.getX());
			this.DrawSingleLocal(msgPoint.getY(), msgPoint.getX(), dMode, dBack, String.valueOf(dCnt));
		} else if (what == ReversiConst.LC_MSG_ERASE_INFO) {
			// *** マス情報消去 *** //
			ReversiPoint msgPoint = (ReversiPoint)obj;
			dMode = this.mReversi.getMasuSts(msgPoint.getY(), msgPoint.getX());
			this.DrawSingleLocal(msgPoint.getY(), msgPoint.getX(), dMode, 0, "0");
		} else if (what == ReversiConst.LC_MSG_DRAW_ALL) {
			// *** 全マス描画 *** //
			for (int i = 0; i < this.mSetting.getmMasuCnt(); i++) {
				for (int j = 0; j < this.mSetting.getmMasuCnt(); j++) {
					dMode = this.mReversi.getMasuSts(i, j);
					dBack = this.mReversi.getMasuStsEna(this.mCurColor, i, j);
					dCnt = this.mReversi.getMasuStsCnt(this.mCurColor, i, j);
					this.DrawSingleLocal(i, j, dMode, dBack, String.valueOf(dCnt));
				}
			}
		} else if (what == ReversiConst.LC_MSG_ERASE_ALL) {
			// *** 全マス消去 *** //
			for (int i = 0; i < this.mSetting.getmMasuCnt(); i++) {
				for (int j = 0; j < this.mSetting.getmMasuCnt(); j++) {
					this.DrawSingleLocal(i, j, 0, 0, "0");
				}
			}
		} else if (what == ReversiConst.LC_MSG_DRAW_INFO_ALL) {
			// *** 全マス情報描画 *** //
			for (int i = 0; i < this.mSetting.getmMasuCnt(); i++) {
				for (int j = 0; j < this.mSetting.getmMasuCnt(); j++) {
					dMode = this.mReversi.getMasuSts(i, j);
					dBack = this.mReversi.getMasuStsEna(this.mCurColor, i, j);
					dCnt = this.mReversi.getMasuStsCnt(this.mCurColor, i, j);
					this.DrawSingleLocal(i, j, dMode, dBack, String.valueOf(dCnt));
				}
			}
		} else if (what == ReversiConst.LC_MSG_ERASE_INFO_ALL) {
			// *** 全マス情報消去 *** //
			for (int i = 0; i < this.mSetting.getmMasuCnt(); i++) {
				for (int j = 0; j < this.mSetting.getmMasuCnt(); j++) {
					dMode = this.mReversi.getMasuSts(i, j);
					this.DrawSingleLocal(i, j, dMode, 0, "0");
				}
			}
		} else if (what == ReversiConst.LC_MSG_DRAW_END) {
			this.mPlayLock = 0;
		} else if (what == ReversiConst.LC_MSG_CUR_COL) {
			String tmpStr = "";
			if (this.mSetting.getmMode() == ReversiConst.DEF_MODE_ONE) {
				if (this.mCurColor == ReversiConst.REVERSI_STS_BLACK)		tmpStr = "あなたはプレイヤー1です ";
				else if (this.mCurColor == ReversiConst.REVERSI_STS_WHITE)	tmpStr = "あなたはプレイヤー2です ";
				else if (this.mCurColor == ReversiConst.REVERSI_STS_BLUE)	tmpStr = "あなたはプレイヤー3です ";
				else														tmpStr = "あなたはプレイヤー4です ";
			} else {
				if (this.mCurColor == ReversiConst.REVERSI_STS_BLACK)		tmpStr = "プレイヤー1の番です ";
				else if (this.mCurColor == ReversiConst.REVERSI_STS_WHITE)	tmpStr = "プレイヤー2の番です ";
				else if (this.mCurColor == ReversiConst.REVERSI_STS_BLUE)	tmpStr = "プレイヤー3の番です ";
				else														tmpStr = "プレイヤー4の番です ";
			}
			this.CurColMsgLocal(tmpStr);
		} else if (what == ReversiConst.LC_MSG_CUR_COL_ERASE) {
			this.CurColMsgLocal("");
		} else if (what == ReversiConst.LC_MSG_CUR_STS) {
			String tmpStr = this.score();
			this.CurStsMsgLocal(tmpStr);
		} else if (what == ReversiConst.LC_MSG_CUR_STS_ERASE) {
			this.CurStsMsgLocal("");
		} else if (what == ReversiConst.LC_MSG_MSG_DLG) {
		} else if (what == ReversiConst.LC_MSG_DRAW_ALL_RESET) {
		}
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			メッセージダイアログ
	///	@fn				void ViewMsgDlgLocal(String title , String msg)
	///	@param[in]		String title	タイトル
	///	@param[in]		String msg		メッセージ
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	private void ViewMsgDlgLocal(String title , String msg)
	{
		if(this.mDelegate != null) this.mCallbacks.getFuncs().add(this.mDelegate.ViewMsgDlg(title, msg));
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			1マス描画
	///	@fn				void DrawSingleLocal(int y, int x, int sts, int bk, String text)
	///	@param[in]		int y		Y座標
	///	@param[in]		int x		X座標
	///	@param[in]		int sts		ステータス
	///	@param[in]		int bk		背景
	///	@param[in]		String text	テキスト
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	private void DrawSingleLocal(int y, int x, int sts, int bk, String text)
	{
		if(this.mDelegate != null) this.mCallbacks.getFuncs().add(this.mDelegate.DrawSingle(y, x, sts, bk, text));
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			現在の色メッセージ
	///	@fn				void CurColMsgLocal(String text)
	///	@param[in]		String text	テキスト
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	private void CurColMsgLocal(String text)
	{
		if(this.mDelegate != null) this.mCallbacks.getFuncs().add(this.mDelegate.CurColMsg(text));
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			現在のステータスメッセージ
	///	@fn				void CurStsMsgLocal(String text)
	///	@param[in]		String text	テキスト
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	private void CurStsMsgLocal(String text)
	{
		if(this.mDelegate != null) this.mCallbacks.getFuncs().add(this.mDelegate.CurStsMsg(text));
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ウェイト
	///	@fn				void WaitLocal(int time)
	///	@param[in]		int time	ウェイト時間(msec)
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	private void WaitLocal(int time)
	{
		if(this.mDelegate != null) this.mCallbacks.getFuncs().add(this.mDelegate.Wait(time));
	}
}
