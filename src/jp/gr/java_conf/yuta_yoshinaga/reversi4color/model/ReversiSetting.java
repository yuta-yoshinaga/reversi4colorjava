////////////////////////////////////////////////////////////////////////////////
///	@file			ReversiSetting.java
///	@brief			アプリ設定クラス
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

////////////////////////////////////////////////////////////////////////////////
///	@class		ReversiSetting
///	@brief		アプリ設定クラス
///
////////////////////////////////////////////////////////////////////////////////
public class ReversiSetting implements Serializable
{
	private int mMode;														//!< 現在のモード
	private int mType;														//!< 現在のタイプ
	private int mPlayer;													//!< プレイヤーの色
	private int mAssist;													//!< アシスト
	private int mGameSpd;													//!< ゲームスピード
	private int mEndAnim;													//!< ゲーム終了アニメーション
	private int mMasuCntMenu;												//!< マスの数
	private int mMasuCnt;													//!< マスの数
	private int mPlayCpuInterVal;											//!< CPU対戦時のインターバル(msec)
	private int mPlayDrawInterVal;											//!< 描画のインターバル(msec)
	private int mEndDrawInterVal;											//!< 終了アニメーション描画のインターバル(msec)
	private int mEndInterVal;												//!< 終了アニメーションのインターバル(msec)
	private String mPlayerColor1;											//!< プレイヤー1の色
	private String mPlayerColor2;											//!< プレイヤー2の色
	private String mPlayerColor3;											//!< プレイヤー3の色
	private String mPlayerColor4;											//!< プレイヤー4の色
	private String mBackGroundColor;										//!< 背景の色
	private String mBorderColor;											//!< 枠線の色

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMode
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMode() {
		return mMode;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMode	現在のモード
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMode(int mMode) {
		this.mMode = mMode;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mType
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmType() {
		return mType;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mType	現在のタイプ
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmType(int mType) {
		this.mType = mType;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mPlayer
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmPlayer() {
		return mPlayer;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mPlayer	プレイヤーの色
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmPlayer(int mPlayer) {
		this.mPlayer = mPlayer;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mAssist
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmAssist() {
		return mAssist;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mAssist	アシスト
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmAssist(int mAssist) {
		this.mAssist = mAssist;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mGameSpd
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmGameSpd() {
		return mGameSpd;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mGameSpd	ゲームスピード
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmGameSpd(int mGameSpd) {
		this.mGameSpd = mGameSpd;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mEndAnim
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmEndAnim() {
		return mEndAnim;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mEndAnim	ゲーム終了アニメーション
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmEndAnim(int mEndAnim) {
		this.mEndAnim = mEndAnim;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuCntMenu
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuCntMenu() {
		return mMasuCntMenu;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuCntMenu	マスの数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuCntMenu(int mMasuCntMenu) {
		this.mMasuCntMenu = mMasuCntMenu;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuCnt
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuCnt() {
		return mMasuCnt;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuCnt	マスの数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuCnt(int mMasuCnt) {
		this.mMasuCnt = mMasuCnt;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mPlayCpuInterVal
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmPlayCpuInterVal() {
		return mPlayCpuInterVal;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mPlayCpuInterVal	CPU対戦時のインターバル(msec)
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmPlayCpuInterVal(int mPlayCpuInterVal) {
		this.mPlayCpuInterVal = mPlayCpuInterVal;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mPlayDrawInterVal
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmPlayDrawInterVal() {
		return mPlayDrawInterVal;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mPlayDrawInterVal	描画のインターバル(msec)
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmPlayDrawInterVal(int mPlayDrawInterVal) {
		this.mPlayDrawInterVal = mPlayDrawInterVal;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mEndDrawInterVal
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmEndDrawInterVal() {
		return mEndDrawInterVal;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mEndDrawInterVal	終了アニメーション描画のインターバル(msec)
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmEndDrawInterVal(int mEndDrawInterVal) {
		this.mEndDrawInterVal = mEndDrawInterVal;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mEndInterVal
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmEndInterVal() {
		return mEndInterVal;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mEndInterVal	終了アニメーションのインターバル(msec)
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmEndInterVal(int mEndInterVal) {
		this.mEndInterVal = mEndInterVal;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			String mPlayerColor1
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public String getmPlayerColor1() {
		return mPlayerColor1;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mPlayerColor1	プレイヤー1の色
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmPlayerColor1(String mPlayerColor1) {
		this.mPlayerColor1 = mPlayerColor1;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			String mPlayerColor2
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public String getmPlayerColor2() {
		return mPlayerColor2;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mPlayerColor2	プレイヤー2の色
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmPlayerColor2(String mPlayerColor2) {
		this.mPlayerColor2 = mPlayerColor2;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			String mPlayerColor3
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public String getmPlayerColor3() {
		return mPlayerColor3;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mPlayerColor3	プレイヤー3の色
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmPlayerColor3(String mPlayerColor3) {
		this.mPlayerColor3 = mPlayerColor3;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			String mPlayerColor4
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public String getmPlayerColor4() {
		return mPlayerColor4;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mPlayerColor4	プレイヤー4の色
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmPlayerColor4(String mPlayerColor4) {
		this.mPlayerColor4 = mPlayerColor4;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			String mBackGroundColor
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public String getmBackGroundColor() {
		return mBackGroundColor;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mBackGroundColor	背景の色
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmBackGroundColor(String mBackGroundColor) {
		this.mBackGroundColor = mBackGroundColor;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			String mBorderColor
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public String getmBorderColor() {
		return mBorderColor;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mBorderColor	枠線の色
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmBorderColor(String mBorderColor) {
		this.mBorderColor = mBorderColor;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			設定値が有効な範囲か確認
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2017.10.20
	///
	////////////////////////////////////////////////////////////////////////////////
	/// @brief 設定値が有効な範囲か確認
	/// @return 全項目が有効な場合は true
	public boolean checkValues() {
		return (this.mMode == ReversiConst.DEF_MODE_ONE || this.mMode == ReversiConst.DEF_MODE_TWO)
				&& this.mType >= ReversiConst.DEF_TYPE_EASY && this.mType <= ReversiConst.DEF_TYPE_FAIR
				&& this.mPlayer >= ReversiConst.REVERSI_STS_BLACK && this.mPlayer <= ReversiConst.REVERSI_STS_RED
				&& this.mAssist >= ReversiConst.DEF_ASSIST_OFF && this.mAssist <= ReversiConst.DEF_ASSIST_ON
				&& this.mGameSpd >= ReversiConst.DEF_GAME_SPD_FAST && this.mGameSpd <= ReversiConst.DEF_GAME_SPD_SLOW
				&& this.mEndAnim >= ReversiConst.DEF_END_ANIM_OFF && this.mEndAnim <= ReversiConst.DEF_END_ANIM_ON
				&& this.mMasuCnt >= ReversiConst.DEF_MASU_CNT_6_VAL && this.mMasuCnt <= ReversiConst.DEF_MASU_CNT_MAX_VAL
				&& this.mEndDrawInterVal >= 0 && this.mEndInterVal >= 0
				&& isValidColor(this.mPlayerColor1) && isValidColor(this.mPlayerColor2)
				&& isValidColor(this.mPlayerColor3) && isValidColor(this.mPlayerColor4)
				&& isValidColor(this.mBackGroundColor) && isValidColor(this.mBorderColor);
	}

	/// @brief 色文字列の有効性を確認
	/// @param[in] color	色文字列
	/// @return 有効な場合は true
	private static boolean isValidColor(String color) {
		return color != null && color.getBytes(java.nio.charset.StandardCharsets.UTF_8).length <= 64;
	}

	/// @brief 設定を初期化
	public ReversiSetting()
	{
		this.reset();
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			リセット
	///	@author			Yuta Yoshinaga
	///	@date			2017.10.20
	///
	////////////////////////////////////////////////////////////////////////////////
	public void reset()
	{
		this.mMode = ReversiConst.DEF_MODE_ONE;								// 現在のモード
		this.mType = ReversiConst.DEF_TYPE_NOR;								// 現在のタイプ
		this.mPlayer = ReversiConst.REVERSI_STS_BLACK;						// プレイヤーの色
		this.mAssist = ReversiConst.DEF_ASSIST_ON;							// アシスト
		this.mGameSpd = ReversiConst.DEF_GAME_SPD_MID;						// ゲームスピード
		this.mEndAnim = ReversiConst.DEF_END_ANIM_ON;						// ゲーム終了アニメーション
		this.mMasuCntMenu = ReversiConst.DEF_MASU_CNT_12;					// マスの数
		this.mMasuCnt = ReversiConst.DEF_MASU_CNT_12_VAL;					// マスの数
		this.mPlayCpuInterVal = ReversiConst.DEF_GAME_SPD_MID_VAL2;			// CPU対戦時のインターバル(msec)
		this.mPlayDrawInterVal = ReversiConst.DEF_GAME_SPD_MID_VAL;			// 描画のインターバル(msec)
		this.mEndDrawInterVal = 100;										// 終了アニメーション描画のインターバル(msec)
		this.mEndInterVal = 500;											// 終了アニメーションのインターバル(msec)
		this.mPlayerColor1 = "#000000";										// プレイヤー1の色
		this.mPlayerColor2 = "#FFFFFF";										// プレイヤー2の色
		this.mPlayerColor3 = "#0000FF";										// プレイヤー3の色
		this.mPlayerColor4 = "#FF0000";										// プレイヤー4の色
		this.mBackGroundColor = "#00FF00";									// 背景の色
		this.mBorderColor = "#000000";										// 枠線の色
	}
}
