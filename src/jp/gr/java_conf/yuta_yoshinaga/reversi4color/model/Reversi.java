////////////////////////////////////////////////////////////////////////////////
///	@file			Reversi.java
///	@brief			リバーシクラス実装ファイル
///	@author			Yuta Yoshinaga
///	@date			2018.04.01
///	$Version:		$
///	$Revision:		$
///
/// (c) 2018 Yuta Yoshinaga.
///
/// - 本ソフトウェアの一部又は全てを無断で複写複製（コピー）することは、
///   著作権侵害にあたりますので、これを禁止します。
/// - 本製品の使用に起因する侵害または特許権その他権利の侵害に関しては
///   当方は一切その責任を負いません。
///
////////////////////////////////////////////////////////////////////////////////

package jp.gr.java_conf.yuta_yoshinaga.reversi4color.model;

import java.io.Serializable;

////////////////////////////////////////////////////////////////////////////////
///	@class		Reversi
///	@brief		リバーシクラス
///
////////////////////////////////////////////////////////////////////////////////
public class Reversi implements Serializable
{
	private int mMasuSts[][];											//!< マスの状態
	private int mMasuStsOld[][];										//!< 以前のマスの状態
	private int mMasuStsEnaB[][];										//!< 黒の置ける場所
	private int mMasuStsCntB[][];										//!< 黒の獲得コマ数
	private ReversiPoint mMasuPointB[];									//!< 黒の置ける場所座標一覧
	private int mMasuPointCntB;											//!< 黒の置ける場所座標一覧数
	private int mMasuBetCntB;											//!< 黒コマ数
	private int mMasuStsEnaW[][];										//!< 白の置ける場所
	private int mMasuStsCntW[][];										//!< 白の獲得コマ数
	private ReversiPoint mMasuPointW[];									//!< 白の置ける場所座標一覧
	private int mMasuPointCntW;											//!< 白の置ける場所座標一覧数
	private int mMasuBetCntW;											//!< 白コマ数
	private int mMasuStsEnaL[][];										//!< 青の置ける場所
	private int mMasuStsCntL[][];										//!< 青の獲得コマ数
	private ReversiPoint mMasuPointL[];									//!< 青の置ける場所座標一覧
	private int mMasuPointCntL;											//!< 青の置ける場所座標一覧数
	private int mMasuBetCntL;											//!< 青コマ数
	private int mMasuStsEnaR[][];										//!< 赤の置ける場所
	private int mMasuStsCntR[][];										//!< 赤の獲得コマ数
	private ReversiPoint mMasuPointR[];									//!< 赤の置ける場所座標一覧
	private int mMasuPointCntR;											//!< 赤の置ける場所座標一覧数
	private int mMasuBetCntR;											//!< 赤コマ数
	private int mMasuCnt;												//!< 縦横マス数
	private int mMasuCntMax;											//!< 縦横マス最大数
	private ReversiHistory mMasuHist[];									//!< 履歴
	private int mMasuHistCur;											//!< 履歴現在位置

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuSts[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuSts() {
		return mMasuSts;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuSts	マスの状態
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuSts(int[][] mMasuSts) {
		this.mMasuSts = mMasuSts;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuStsOld[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuStsOld() {
		return mMasuStsOld;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuStsOld	以前のマスの状態
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuStsOld(int[][] mMasuStsOld) {
		this.mMasuStsOld = mMasuStsOld;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuStsEnaB[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuStsEnaB() {
		return mMasuStsEnaB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuStsEnaB	黒の置ける場所
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuStsEnaB(int[][] mMasuStsEnaB) {
		this.mMasuStsEnaB = mMasuStsEnaB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuStsCntB[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuStsCntB() {
		return mMasuStsCntB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuStsCntB	黒の獲得コマ数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuStsCntB(int[][] mMasuStsCntB) {
		this.mMasuStsCntB = mMasuStsCntB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			ReversiPoint mMasuPointB[]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiPoint[] getmMasuPointB() {
		return mMasuPointB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuPointB	黒の置ける場所座標一覧
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuPointB(ReversiPoint[] mMasuPointB) {
		this.mMasuPointB = mMasuPointB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuPointCntB
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuPointCntB() {
		return mMasuPointCntB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuPointCntB	黒の置ける場所座標一覧数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuPointCntB(int mMasuPointCntB) {
		this.mMasuPointCntB = mMasuPointCntB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuBetCntB
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuBetCntB() {
		return mMasuBetCntB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuBetCntB	黒コマ数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuBetCntB(int mMasuBetCntB) {
		this.mMasuBetCntB = mMasuBetCntB;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuStsEnaW[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuStsEnaW() {
		return mMasuStsEnaW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuStsEnaW	白の置ける場所
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuStsEnaW(int[][] mMasuStsEnaW) {
		this.mMasuStsEnaW = mMasuStsEnaW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuStsCntW[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuStsCntW() {
		return mMasuStsCntW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuStsCntW	白の獲得コマ数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuStsCntW(int[][] mMasuStsCntW) {
		this.mMasuStsCntW = mMasuStsCntW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			ReversiPoint mMasuPointW[]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiPoint[] getmMasuPointW() {
		return mMasuPointW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuPointW	白の置ける場所座標一覧
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuPointW(ReversiPoint[] mMasuPointW) {
		this.mMasuPointW = mMasuPointW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuPointCntW
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuPointCntW() {
		return mMasuPointCntW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuPointCntW	白の置ける場所座標一覧数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuPointCntW(int mMasuPointCntW) {
		this.mMasuPointCntW = mMasuPointCntW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuBetCntW
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuBetCntW() {
		return mMasuBetCntW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuBetCntW	白コマ数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuBetCntW(int mMasuBetCntW) {
		this.mMasuBetCntW = mMasuBetCntW;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuStsEnaL[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuStsEnaL() {
		return mMasuStsEnaL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuStsEnaL	青の置ける場所
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuStsEnaL(int[][] mMasuStsEnaL) {
		this.mMasuStsEnaL = mMasuStsEnaL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuStsCntL[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuStsCntL() {
		return mMasuStsCntL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuStsCntL	青の獲得コマ数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuStsCntL(int[][] mMasuStsCntL) {
		this.mMasuStsCntL = mMasuStsCntL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			ReversiPoint mMasuPointL[]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiPoint[] getmMasuPointL() {
		return mMasuPointL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuPointL	青の置ける場所座標一覧
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuPointL(ReversiPoint[] mMasuPointL) {
		this.mMasuPointL = mMasuPointL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuPointCntL
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuPointCntL() {
		return mMasuPointCntL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuPointCntL	青の置ける場所座標一覧数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuPointCntL(int mMasuPointCntL) {
		this.mMasuPointCntL = mMasuPointCntL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuBetCntL
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuBetCntL() {
		return mMasuBetCntL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuBetCntL	青コマ数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuBetCntL(int mMasuBetCntL) {
		this.mMasuBetCntL = mMasuBetCntL;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuStsEnaR[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuStsEnaR() {
		return mMasuStsEnaR;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuStsEnaR	赤の置ける場所
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuStsEnaR(int[][] mMasuStsEnaR) {
		this.mMasuStsEnaR = mMasuStsEnaR;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuStsCntR[][]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int[][] getmMasuStsCntR() {
		return mMasuStsCntR;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuStsCntR	赤の獲得コマ数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuStsCntR(int[][] mMasuStsCntR) {
		this.mMasuStsCntR = mMasuStsCntR;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			ReversiPoint mMasuPointR[]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiPoint[] getmMasuPointR() {
		return mMasuPointR;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuPointR	赤の置ける場所座標一覧
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuPointR(ReversiPoint[] mMasuPointR) {
		this.mMasuPointR = mMasuPointR;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuPointCntR
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuPointCntR() {
		return mMasuPointCntR;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuPointCntR	赤の置ける場所座標一覧数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuPointCntR(int mMasuPointCntR) {
		this.mMasuPointCntR = mMasuPointCntR;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuBetCntR
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuBetCntR() {
		return mMasuBetCntR;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuBetCntR	赤コマ数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuBetCntR(int mMasuBetCntR) {
		this.mMasuBetCntR = mMasuBetCntR;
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
	///	@param[in]		mMasuCnt	縦横マス数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuCnt(int mMasuCnt) {
		this.mMasuCnt = mMasuCnt;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuCntMax
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuCntMax() {
		return mMasuCntMax;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuCntMax	縦横マス最大数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuCntMax(int mMasuCntMax) {
		this.mMasuCntMax = mMasuCntMax;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			ReversiHistory mMasuHist[]
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiHistory[] getmMasuHist() {
		return mMasuHist;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuHist	履歴一覧
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuHist(ReversiHistory[] mMasuHist) {
		this.mMasuHist = mMasuHist;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲッター
	///	@return			int mMasuHistCur
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getmMasuHistCur() {
		return mMasuHistCur;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			セッター
	///	@param[in]		mMasuHistCur	履歴現在位置
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void setmMasuHistCur(int mMasuHistCur) {
		this.mMasuHistCur = mMasuHistCur;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			コンストラクタ
	///	@param[in]		masuCnt	縦横マス数
	///	@param[in]		masuMax	縦横マス最大数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public Reversi(int masuCnt,int masuMax)
	{
		this.mMasuCnt		= masuCnt;
		this.mMasuCntMax	= masuMax;
		this.mMasuSts		= new int [this.mMasuCntMax][this.mMasuCntMax];
		this.mMasuStsOld	= new int [this.mMasuCntMax][this.mMasuCntMax];
		this.mMasuStsEnaB	= new int [this.mMasuCntMax][this.mMasuCntMax];
		this.mMasuStsCntB	= new int [this.mMasuCntMax][this.mMasuCntMax];
		for(int i=0;i<this.mMasuCntMax;i++){
			for(int j=0;j<this.mMasuCntMax;j++){
			}
		}
		this.mMasuPointB	= new ReversiPoint [this.mMasuCntMax * this.mMasuCntMax];
		for(int i=0;i<(this.mMasuCntMax * this.mMasuCntMax);i++){
			this.mMasuPointB[i] = new ReversiPoint();
		}
		this.mMasuPointCntB	= 0;
		this.mMasuStsEnaW	= new int [this.mMasuCntMax][this.mMasuCntMax];
		this.mMasuStsCntW	= new int [this.mMasuCntMax][this.mMasuCntMax];
		for(int i=0;i<this.mMasuCntMax;i++){
			for(int j=0;j<this.mMasuCntMax;j++){
			}
		}
		this.mMasuPointW	= new ReversiPoint [this.mMasuCntMax * this.mMasuCntMax];
		for(int i=0;i<(this.mMasuCntMax * this.mMasuCntMax);i++){
			this.mMasuPointW[i] = new ReversiPoint();
		}
		this.mMasuPointCntW	= 0;
		this.mMasuStsEnaL	= new int [this.mMasuCntMax][this.mMasuCntMax];
		this.mMasuStsCntL	= new int [this.mMasuCntMax][this.mMasuCntMax];
		for(int i=0;i<this.mMasuCntMax;i++){
			for(int j=0;j<this.mMasuCntMax;j++){
			}
		}
		this.mMasuPointL	= new ReversiPoint [this.mMasuCntMax * this.mMasuCntMax];
		for(int i=0;i<(this.mMasuCntMax * this.mMasuCntMax);i++){
			this.mMasuPointL[i] = new ReversiPoint();
		}
		this.mMasuPointCntL	= 0;
		this.mMasuStsEnaR	= new int [this.mMasuCntMax][this.mMasuCntMax];
		this.mMasuStsCntR	= new int [this.mMasuCntMax][this.mMasuCntMax];
		for(int i=0;i<this.mMasuCntMax;i++){
			for(int j=0;j<this.mMasuCntMax;j++){
			}
		}
		this.mMasuPointR	= new ReversiPoint [this.mMasuCntMax * this.mMasuCntMax];
		for(int i=0;i<(this.mMasuCntMax * this.mMasuCntMax);i++){
			this.mMasuPointR[i] = new ReversiPoint();
		}
		this.mMasuPointCntR	= 0;
		this.mMasuBetCntB = 0;
		this.mMasuBetCntW = 0;
		this.mMasuBetCntL = 0;
		this.mMasuBetCntR = 0;
		this.mMasuHist		= new ReversiHistory [this.mMasuCntMax * this.mMasuCntMax];
		for(int i=0;i<(this.mMasuCntMax * this.mMasuCntMax);i++){
			this.mMasuHist[i] = new ReversiHistory();
		}
		this.mMasuHistCur = 0;
		for (int i = 0; i < mMasuCntMax; i++){
			System.arraycopy(this.mMasuSts[i], 0, this.mMasuStsOld[i], 0, this.mMasuSts[i].length);
		}
		this.reset();
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			コンストラクタ
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public Reversi()
	{
		this(ReversiConst.REVERSI_MASU_CNT,ReversiConst.REVERSI_MASU_CNT);
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			リセット
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public void reset()
	{
		for(int i=0;i<this.mMasuCnt;i++){
			for(int j=0;j<this.mMasuCnt;j++){
				this.mMasuSts[i][j] = ReversiConst.REVERSI_STS_NONE;
			}
		}

		this.mMasuSts[(this.mMasuCnt >> 2)][(this.mMasuCnt >> 2)]													= ReversiConst.REVERSI_STS_BLACK;
		this.mMasuSts[(this.mMasuCnt >> 2) + 1][(this.mMasuCnt >> 2) + 1]											= ReversiConst.REVERSI_STS_BLACK;
		this.mMasuSts[(this.mMasuCnt - ((this.mMasuCnt >> 2) + 2))][(this.mMasuCnt >> 2)]							= ReversiConst.REVERSI_STS_BLACK;
		this.mMasuSts[(this.mMasuCnt - ((this.mMasuCnt >> 2) + 1))][(this.mMasuCnt >> 2) + 1]						= ReversiConst.REVERSI_STS_BLACK;

		this.mMasuSts[(this.mMasuCnt >> 2)][(this.mMasuCnt >> 2) + 1]												= ReversiConst.REVERSI_STS_WHITE;
		this.mMasuSts[(this.mMasuCnt >> 2) + 1][(this.mMasuCnt >> 2)]												= ReversiConst.REVERSI_STS_WHITE;
		this.mMasuSts[(this.mMasuCnt - ((this.mMasuCnt >> 2) + 2))][(this.mMasuCnt - ((this.mMasuCnt >> 2) + 2))]	= ReversiConst.REVERSI_STS_WHITE;
		this.mMasuSts[(this.mMasuCnt - ((this.mMasuCnt >> 2) + 1))][(this.mMasuCnt - ((this.mMasuCnt >> 2) + 1))]	= ReversiConst.REVERSI_STS_WHITE;

		this.mMasuSts[(this.mMasuCnt >> 2)][(this.mMasuCnt - ((this.mMasuCnt >> 2) + 1))]							= ReversiConst.REVERSI_STS_BLUE;
		this.mMasuSts[(this.mMasuCnt >> 2) + 1][(this.mMasuCnt - ((this.mMasuCnt >> 2) + 2))]						= ReversiConst.REVERSI_STS_BLUE;
		this.mMasuSts[(this.mMasuCnt - ((this.mMasuCnt >> 2) + 2))][(this.mMasuCnt >> 2) + 1]						= ReversiConst.REVERSI_STS_BLUE;
		this.mMasuSts[(this.mMasuCnt - ((this.mMasuCnt >> 2) + 1))][(this.mMasuCnt >> 2)]							= ReversiConst.REVERSI_STS_BLUE;

		this.mMasuSts[(this.mMasuCnt >> 2)][(this.mMasuCnt - ((this.mMasuCnt >> 2) + 2))]							= ReversiConst.REVERSI_STS_RED;
		this.mMasuSts[(this.mMasuCnt >> 2) + 1][(this.mMasuCnt - ((this.mMasuCnt >> 2) + 1))]						= ReversiConst.REVERSI_STS_RED;
		this.mMasuSts[(this.mMasuCnt - ((this.mMasuCnt >> 2) + 2))][(this.mMasuCnt - ((this.mMasuCnt >> 2) + 1))]	= ReversiConst.REVERSI_STS_RED;
		this.mMasuSts[(this.mMasuCnt - ((this.mMasuCnt >> 2) + 1))][(this.mMasuCnt - ((this.mMasuCnt >> 2) + 2))]	= ReversiConst.REVERSI_STS_RED;

		this.makeMasuSts(ReversiConst.REVERSI_STS_BLACK);
		this.makeMasuSts(ReversiConst.REVERSI_STS_WHITE);
		this.makeMasuSts(ReversiConst.REVERSI_STS_BLUE);
		this.makeMasuSts(ReversiConst.REVERSI_STS_RED);
		this.mMasuHistCur = 0;
		for (int i = 0; i < mMasuCntMax; i++){
			System.arraycopy(this.mMasuSts[i], 0, this.mMasuStsOld[i], 0, this.mMasuSts[i].length);
		}
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			各コマの置ける場所等のステータス作成
	///	@param[in]		color	ステータスを作成するコマ
	///	@return			ありません
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	private int makeMasuSts(int color)
	{
		int flg,okflg = 0,cnt1,cnt2,count1,count2 = 0,ret = -1,countMax = 0,loop;
		for(int i = 0;i < this.mMasuCnt;i++){								// 初期化
			for(int j = 0;j < this.mMasuCnt;j++){
				if(color == ReversiConst.REVERSI_STS_BLACK){
					this.mMasuStsEnaB[i][j] = 0;
					this.mMasuStsCntB[i][j] = 0;
				}else if(color == ReversiConst.REVERSI_STS_WHITE){
					this.mMasuStsEnaW[i][j] = 0;
					this.mMasuStsCntW[i][j] = 0;
				}else if(color == ReversiConst.REVERSI_STS_BLUE){
					this.mMasuStsEnaL[i][j] = 0;
					this.mMasuStsCntL[i][j] = 0;
				}else{
					this.mMasuStsEnaR[i][j] = 0;
					this.mMasuStsCntR[i][j] = 0;
				}
			}
		}

		loop = this.mMasuCnt * this.mMasuCnt;
		for(int i = 0;i < loop;i++){										// 初期化
			if(color == ReversiConst.REVERSI_STS_BLACK){
				this.mMasuPointB[i].setX(0);
				this.mMasuPointB[i].setY(0);
			}else if(color == ReversiConst.REVERSI_STS_WHITE){
				this.mMasuPointW[i].setX(0);
				this.mMasuPointW[i].setY(0);
			}else if(color == ReversiConst.REVERSI_STS_BLUE){
				this.mMasuPointL[i].setX(0);
				this.mMasuPointL[i].setY(0);
			}else{
				this.mMasuPointR[i].setX(0);
				this.mMasuPointR[i].setY(0);
			}
		}
		if(color == ReversiConst.REVERSI_STS_BLACK){
			this.mMasuPointCntB	= 0;
		}else if(color == ReversiConst.REVERSI_STS_WHITE){
			this.mMasuPointCntW	= 0;
		}else if(color == ReversiConst.REVERSI_STS_BLUE){
			this.mMasuPointCntL	= 0;
		}else{
			this.mMasuPointCntR	= 0;
		}
		this.mMasuBetCntB	= 0;
		this.mMasuBetCntW	= 0;
		this.mMasuBetCntL	= 0;
		this.mMasuBetCntR	= 0;

		for(int i = 0;i < this.mMasuCnt;i++){
			for(int j = 0;j < this.mMasuCnt;j++){
				okflg = 0;
				count2 = 0;
				if(this.mMasuSts[i][j] == ReversiConst.REVERSI_STS_NONE){	// 何も置かれていないマスなら
					cnt1 = i;
					count1 = flg =0;
					// *** 上方向を調べる *** //
					while((cnt1 > 0) && (this.mMasuSts[cnt1-1][j] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt1-1][j] != color)){
						flg = 1;
						cnt1--;
						count1++;
					}
					if((cnt1 > 0) && (flg == 1) && (this.mMasuSts[cnt1-1][j] == color)){
						okflg = 1;
						count2 += count1;
					}
					cnt1 = i;
					count1 = flg = 0;
					// *** 下方向を調べる *** //
					while((cnt1 < (this.mMasuCnt-1)) && (this.mMasuSts[cnt1+1][j] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt1+1][j] != color)){
						flg = 1;
						cnt1++;
						count1++;
					}
					if((cnt1 < (this.mMasuCnt-1)) && (flg == 1) && (this.mMasuSts[cnt1+1][j] == color)){
						okflg = 1;
						count2 += count1;
					}
					cnt2 = j;
					count1 = flg = 0;
					// *** 右方向を調べる *** //
					while((cnt2 < (this.mMasuCnt-1)) && (this.mMasuSts[i][cnt2+1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[i][cnt2+1] != color)){
						flg = 1;
						cnt2++;
						count1++;
					}
					if((cnt2 < (this.mMasuCnt-1)) && (flg == 1) && (this.mMasuSts[i][cnt2+1] == color)){
						okflg = 1;
						count2 += count1;
					}
					cnt2 = j;
					count1 = flg = 0;
					// *** 左方向を調べる *** //
					while((cnt2 > 0) && (this.mMasuSts[i][cnt2-1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[i][cnt2-1] != color)){
						flg = 1;
						cnt2--;
						count1++;
					}
					if((cnt2 > 0) && (flg == 1) && (this.mMasuSts[i][cnt2-1] == color)){
						okflg = 1;
						count2 += count1;
					}
					cnt2 = j;
					cnt1 = i;
					count1 = flg = 0;
					// *** 右上方向を調べる *** //
					while(((cnt2 < (this.mMasuCnt-1)) && (cnt1 > 0)) && (this.mMasuSts[cnt1-1][cnt2+1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt1-1][cnt2+1] != color)){
						flg = 1;
						cnt1--;
						cnt2++;
						count1++;
					}
					if(((cnt2 < (this.mMasuCnt-1)) && (cnt1 > 0)) && (flg == 1) && (this.mMasuSts[cnt1-1][cnt2+1] == color)){
						okflg = 1;
						count2 += count1;
					}
					cnt2 = j;
					cnt1 = i;
					count1 = flg = 0;
					// *** 左上方向を調べる *** //
					while(((cnt2 > 0) && (cnt1 > 0)) && (this.mMasuSts[cnt1-1][cnt2-1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt1-1][cnt2-1] != color)){
						flg = 1;
						cnt1--;
						cnt2--;
						count1++;
					}
					if(((cnt2 > 0) && (cnt1 > 0)) && (flg == 1) && (this.mMasuSts[cnt1-1][cnt2-1] == color)){
						okflg = 1;
						count2 += count1;
					}
					cnt2 = j;
					cnt1 = i;
					count1 = flg = 0;
					// *** 右下方向を調べる *** //
					while(((cnt2 < (this.mMasuCnt-1)) && (cnt1 < (this.mMasuCnt-1))) && (this.mMasuSts[cnt1+1][cnt2+1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt1+1][cnt2+1] != color)){
						flg = 1;
						cnt1++;
						cnt2++;
						count1++;
					}
					if(((cnt2 < (this.mMasuCnt-1)) && (cnt1 < (this.mMasuCnt-1))) && (flg == 1) && (this.mMasuSts[cnt1+1][cnt2+1] == color)){
						okflg = 1;
						count2 += count1;
					}
					cnt2 = j;
					cnt1 = i;
					count1 = flg = 0;
					// *** 左下方向を調べる *** //
					while(((cnt2 > 0) && (cnt1 < (this.mMasuCnt-1))) && (this.mMasuSts[cnt1+1][cnt2-1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt1+1][cnt2-1] != color)){
						flg = 1;
						cnt1++;
						cnt2--;
						count1++;
					}
					if(((cnt2 > 0) && (cnt1 < (this.mMasuCnt-1))) && (flg == 1) && (this.mMasuSts[cnt1+1][cnt2-1] == color)){
						okflg = 1;
						count2 += count1;
					}
					if(okflg == 1){
						if(color == ReversiConst.REVERSI_STS_BLACK){
							this.mMasuStsEnaB[i][j] = 1;
							this.mMasuStsCntB[i][j] = count2;
							// *** 置ける場所をリニアに保存、置けるポイント数も保存 *** //
							this.mMasuPointB[this.mMasuPointCntB].setY(i);
							this.mMasuPointB[this.mMasuPointCntB].setX(j);
							this.mMasuPointCntB++;
						}else if(color == ReversiConst.REVERSI_STS_WHITE){
							this.mMasuStsEnaW[i][j] = 1;
							this.mMasuStsCntW[i][j] = count2;
							// *** 置ける場所をリニアに保存、置けるポイント数も保存 *** //
							this.mMasuPointW[this.mMasuPointCntW].setY(i);
							this.mMasuPointW[this.mMasuPointCntW].setX(j);
							this.mMasuPointCntW++;
						}else if(color == ReversiConst.REVERSI_STS_BLUE){
							this.mMasuStsEnaL[i][j] = 1;
							this.mMasuStsCntL[i][j] = count2;
							// *** 置ける場所をリニアに保存、置けるポイント数も保存 *** //
							this.mMasuPointL[this.mMasuPointCntL].setY(i);
							this.mMasuPointL[this.mMasuPointCntL].setX(j);
							this.mMasuPointCntL++;
						}else{
							this.mMasuStsEnaR[i][j] = 1;
							this.mMasuStsCntR[i][j] = count2;
							// *** 置ける場所をリニアに保存、置けるポイント数も保存 *** //
							this.mMasuPointR[this.mMasuPointCntR].setY(i);
							this.mMasuPointR[this.mMasuPointCntR].setX(j);
							this.mMasuPointCntR++;
						}
						ret = 0;
						if(countMax < count2) countMax = count2;
					}
				}else if(this.mMasuSts[i][j] == ReversiConst.REVERSI_STS_BLACK){
					this.mMasuBetCntB++;
				}else if(this.mMasuSts[i][j] == ReversiConst.REVERSI_STS_WHITE){
					this.mMasuBetCntW++;
				}else if(this.mMasuSts[i][j] == ReversiConst.REVERSI_STS_BLUE){
					this.mMasuBetCntL++;
				}else if(this.mMasuSts[i][j] == ReversiConst.REVERSI_STS_RED){
					this.mMasuBetCntR++;
				}
			}
		}

		// *** 一番枚数を獲得できるマスを設定 *** //
		for(int i = 0;i < this.mMasuCnt;i++){
			for(int j = 0;j < this.mMasuCnt;j++){
				if(color == ReversiConst.REVERSI_STS_BLACK){
					if(this.mMasuStsEnaB[i][j] != 0 && this.mMasuStsCntB[i][j] == countMax){
						this.mMasuStsEnaB[i][j] = 2;
					}
				}else if(color == ReversiConst.REVERSI_STS_WHITE){
					if(this.mMasuStsEnaW[i][j] != 0 && this.mMasuStsCntW[i][j] == countMax){
						this.mMasuStsEnaW[i][j] = 2;
					}
				}else if(color == ReversiConst.REVERSI_STS_BLUE){
					if(this.mMasuStsEnaL[i][j] != 0 && this.mMasuStsCntL[i][j] == countMax){
						this.mMasuStsEnaL[i][j] = 2;
					}
				}else{
					if(this.mMasuStsEnaR[i][j] != 0 && this.mMasuStsCntR[i][j] == countMax){
						this.mMasuStsEnaR[i][j] = 2;
					}
				}
			}
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			コマをひっくり返す
	///	@param[in]		color	ひっくり返す元コマ
	///	@param[in]		y	ひっくり返す元コマのY座標
	///	@param[in]		x	ひっくり返す元コマのX座標
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	private void revMasuSts(int color,int y,int x)
	{
		int cnt1,cnt2,rcnt1,rcnt2,flg=0;

		// *** 左方向にある駒を調べる *** //
		for(flg = 0,cnt1 = x,cnt2 = y;cnt1 > 0;){
			if(this.mMasuSts[cnt2][cnt1-1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt2][cnt1-1] != color){
				// *** プレイヤー以外の色の駒があるなら *** //
				cnt1--;
			}else if(this.mMasuSts[cnt2][cnt1-1] == color){
				flg = 1;
				break;
			}else if(this.mMasuSts[cnt2][cnt1-1] == ReversiConst.REVERSI_STS_NONE){
				break;
			}
		}
		if(flg == 1){
			// *** 駒をひっくり返す *** //
			for(rcnt1 = cnt1;rcnt1 < x;rcnt1++){
				this.mMasuSts[cnt2][rcnt1] = color;
			}
		}

		// *** 右方向にある駒を調べる *** //
		for(flg = 0,cnt1 = x,cnt2 = y;cnt1 < (this.mMasuCnt-1);){
			if(this.mMasuSts[cnt2][cnt1+1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt2][cnt1+1] != color){
				// *** プレイヤー以外の色の駒があるなら *** //
				cnt1++;
			}else if(this.mMasuSts[cnt2][cnt1+1] == color){
				flg = 1;
				break;
			}else if(this.mMasuSts[cnt2][cnt1+1] == ReversiConst.REVERSI_STS_NONE){
				break;
			}
		}
		if(flg == 1){
			// *** 駒をひっくり返す *** //
			for(rcnt1 = cnt1;rcnt1 > x;rcnt1--){
				this.mMasuSts[cnt2][rcnt1] = color;
			}
		}

		// *** 上方向にある駒を調べる *** //
		for(flg = 0,cnt1 = x,cnt2 = y;cnt2 > 0;){
			if(this.mMasuSts[cnt2-1][cnt1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt2-1][cnt1] != color){
				// *** プレイヤー以外の色の駒があるなら *** //
				cnt2--;
			}else if(this.mMasuSts[cnt2-1][cnt1] == color){
				flg = 1;
				break;
			}else if(this.mMasuSts[cnt2-1][cnt1] == ReversiConst.REVERSI_STS_NONE){
				break;
			}
		}
		if(flg == 1){
			// *** 駒をひっくり返す *** //
			for(rcnt1 = cnt2;rcnt1 < y;rcnt1++){
				this.mMasuSts[rcnt1][cnt1] = color;
			}
		}

		// *** 下方向にある駒を調べる *** //
		for(flg = 0,cnt1 = x,cnt2 = y;cnt2 < (this.mMasuCnt-1);){
			if(this.mMasuSts[cnt2+1][cnt1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt2+1][cnt1] != color){
				// *** プレイヤー以外の色の駒があるなら *** //
				cnt2++;
			}else if(this.mMasuSts[cnt2+1][cnt1] == color){
				flg = 1;
				break;
			}else if(this.mMasuSts[cnt2+1][cnt1] == ReversiConst.REVERSI_STS_NONE){
				break;
			}
		}
		if(flg == 1){
			// *** 駒をひっくり返す *** //
			for(rcnt1 = cnt2;rcnt1 > y;rcnt1--){
				this.mMasuSts[rcnt1][cnt1] = color;
			}
		}

		// *** 左上方向にある駒を調べる *** //
		for(flg = 0,cnt1 = x,cnt2 = y;cnt2 > 0 && cnt1 > 0;){
			if(this.mMasuSts[cnt2-1][cnt1-1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt2-1][cnt1-1] != color){
				// *** プレイヤー以外の色の駒があるなら *** //
				cnt2--;
				cnt1--;
			}else if(this.mMasuSts[cnt2-1][cnt1-1] == color){
				flg = 1;
				break;
			}else if(this.mMasuSts[cnt2-1][cnt1-1] == ReversiConst.REVERSI_STS_NONE){
				break;
			}
		}
		if(flg == 1){
			// *** 駒をひっくり返す *** //
			for(rcnt1 = cnt2,rcnt2 = cnt1;(rcnt1 < y) && (rcnt2 < x);rcnt1++,rcnt2++){
				this.mMasuSts[rcnt1][rcnt2] = color;
			}
		}

		// *** 左下方向にある駒を調べる *** //
		for(flg = 0,cnt1 = x,cnt2 = y;cnt2 < (this.mMasuCnt-1) && cnt1 > 0;){
			if(this.mMasuSts[cnt2+1][cnt1-1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt2+1][cnt1-1] != color){
				// *** プレイヤー以外の色の駒があるなら *** //
				cnt2++;
				cnt1--;
			}else if(this.mMasuSts[cnt2+1][cnt1-1] == color){
				flg = 1;
				break;
			}else if(this.mMasuSts[cnt2+1][cnt1-1] == ReversiConst.REVERSI_STS_NONE){
				break;
			}
		}
		if(flg == 1){
			// *** 駒をひっくり返す *** //
			for(rcnt1 = cnt2,rcnt2 = cnt1;(rcnt1 > y) && (rcnt2 < x);rcnt1--,rcnt2++){
				this.mMasuSts[rcnt1][rcnt2] = color;
			}
		}

		// *** 右上方向にある駒を調べる *** //
		for(flg = 0,cnt1 = x,cnt2 = y;cnt2 > 0 && cnt1 < (this.mMasuCnt-1);){
			if(this.mMasuSts[cnt2-1][cnt1+1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt2-1][cnt1+1] != color){
				// *** プレイヤー以外の色の駒があるなら *** //
				cnt2--;
				cnt1++;
			}else if(this.mMasuSts[cnt2-1][cnt1+1] == color){
				flg = 1;
				break;
			}else if(this.mMasuSts[cnt2-1][cnt1+1] == ReversiConst.REVERSI_STS_NONE){
				break;
			}
		}
		if(flg == 1){
			// *** 駒をひっくり返す *** //
			for(rcnt1 = cnt2,rcnt2 = cnt1;(rcnt1 < y) && (rcnt2 > x);rcnt1++,rcnt2--){
				this.mMasuSts[rcnt1][rcnt2] = color;
			}
		}

		// *** 右下方向にある駒を調べる *** //
		for(flg = 0,cnt1 = x,cnt2 = y;cnt2 < (this.mMasuCnt-1) && cnt1 < (this.mMasuCnt-1);){
			if(this.mMasuSts[cnt2+1][cnt1+1] != ReversiConst.REVERSI_STS_NONE && this.mMasuSts[cnt2+1][cnt1+1] != color){
				// *** プレイヤー以外の色の駒があるなら *** //
				cnt2++;
				cnt1++;
			}else if(this.mMasuSts[cnt2+1][cnt1+1] == color){
				flg = 1;
				break;
			}else if(this.mMasuSts[cnt2+1][cnt1+1] == ReversiConst.REVERSI_STS_NONE){
				break;
			}
		}
		if(flg == 1){
			// *** 駒をひっくり返す *** //
			for(rcnt1 = cnt2,rcnt2 = cnt1;(rcnt1 > y) && (rcnt2 > x);rcnt1--,rcnt2--){
				this.mMasuSts[rcnt1][rcnt2] = color;
			}
		}
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			パラメーター範囲チェック
	///	@param[in]		para	チェックパラメーター
	///	@param[in]		min	パラメーター最小値
	///	@param[in]		max	パラメーター最大値
	///	@return			0 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	private int checkPara(int para,int min,int max)
	{
		int ret = -1;
		if(min <= para && para <= max) ret = 0;
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			マスステータスを取得
	///	@param[in]		y	取得するマスのY座標
	///	@param[in]		x	取得するマスのX座標
	///	@return			-1 : 失敗 それ以外 : マスステータス
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getMasuSts(int y,int x)
	{
		int ret = -1;
		if(this.checkPara(y,0,this.mMasuCnt - 1) == 0 && this.checkPara(x,0,this.mMasuCnt - 1) == 0) ret = this.mMasuSts[y][x];
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			以前のマスステータスを取得
	///	@param[in]		y	取得するマスのY座標
	///	@param[in]		x	取得するマスのX座標
	///	@return			-1 : 失敗 それ以外 : マスステータス
	///	@author			Yuta Yoshinaga
	///	@date			2017.10.20
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getMasuStsOld(int y, int x)
	{
		int ret = -1;
		if (this.checkPara(y, 0, this.mMasuCnt - 1) == 0 && this.checkPara(x, 0, this.mMasuCnt - 1) == 0) ret = this.mMasuStsOld[y][x];
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			指定座標に指定色を置けるかチェック
	///	@param[in]		color	コマ色
	///	@param[in]		y	マスのY座標
	///	@param[in]		x	マスのX座標
	///	@return			1 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getMasuStsEna(int color,int y,int x)
	{
		int ret = 0;
		if(this.checkPara(y,0,this.mMasuCnt - 1) == 0 && this.checkPara(x,0,this.mMasuCnt - 1) == 0){
			if(color == ReversiConst.REVERSI_STS_BLACK)			ret = this.mMasuStsEnaB[y][x];
			else if(color == ReversiConst.REVERSI_STS_WHITE)	ret = this.mMasuStsEnaW[y][x];
			else if(color == ReversiConst.REVERSI_STS_BLUE)		ret = this.mMasuStsEnaL[y][x];
			else												ret = this.mMasuStsEnaR[y][x];
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			指定座標の獲得コマ数取得
	///	@param[in]		color	コマ色
	///	@param[in]		y	マスのY座標
	///	@param[in]		x	マスのX座標
	///	@return			-1 : 失敗 それ以外 : 獲得コマ数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getMasuStsCnt(int color,int y,int x)
	{
		int ret = -1;
		if(this.checkPara(y,0,this.mMasuCnt - 1) == 0 && this.checkPara(x,0,this.mMasuCnt - 1) == 0){
			if(color == ReversiConst.REVERSI_STS_BLACK)			ret = this.mMasuStsCntB[y][x];
			else if(color == ReversiConst.REVERSI_STS_WHITE)	ret = this.mMasuStsCntW[y][x];
			else if(color == ReversiConst.REVERSI_STS_BLUE)		ret = this.mMasuStsCntL[y][x];
			else												ret = this.mMasuStsCntR[y][x];
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			指定色が現在置ける場所があるかチェック
	///	@param[in]		color	コマ色
	///	@return			0 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getColorEna(int color)
	{
		int ret = -1;
		for(int i=0;i<this.mMasuCnt;i++){
			for(int j=0;j<this.mMasuCnt;j++){
				if(this.getMasuStsEna(color,i,j) != 0){
					ret = 0;
					break;
				}
			}
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ゲーム終了かチェック
	///	@return			0 : 続行 それ以外 : ゲーム終了
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getGameEndSts()
	{
		int ret = 1;
		if(getColorEna(ReversiConst.REVERSI_STS_BLACK) == 0)	ret = 0;
		if(getColorEna(ReversiConst.REVERSI_STS_WHITE) == 0)	ret = 0;
		if(getColorEna(ReversiConst.REVERSI_STS_BLUE) == 0)		ret = 0;
		if(getColorEna(ReversiConst.REVERSI_STS_RED) == 0)		ret = 0;
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			指定座標にコマを置く
	///	@param[in]		color	コマ色
	///	@param[in]		y	マスのY座標
	///	@param[in]		x	マスのX座標
	///	@return			0 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int setMasuSts(int color,int y,int x)
	{
		int ret = -1;
		if(this.getMasuStsEna(color,y,x) != 0){
			ret = 0;
			for (int i = 0; i < mMasuCntMax; i++){
				System.arraycopy(this.mMasuSts[i], 0, this.mMasuStsOld[i], 0, this.mMasuSts[i].length);
			}
			this.mMasuSts[y][x] = color;
			this.revMasuSts(color,y,x);
			this.makeMasuSts(ReversiConst.REVERSI_STS_BLACK);
			this.makeMasuSts(ReversiConst.REVERSI_STS_WHITE);
			this.makeMasuSts(ReversiConst.REVERSI_STS_BLUE);
			this.makeMasuSts(ReversiConst.REVERSI_STS_RED);
			// *** 履歴保存 *** //
			if(this.mMasuHistCur < (this.mMasuCntMax * this.mMasuCntMax)){
				this.mMasuHist[this.mMasuHistCur].setColor(color);
				this.mMasuHist[this.mMasuHistCur].getPoint().setY(y);
				this.mMasuHist[this.mMasuHistCur].getPoint().setX(x);
				this.mMasuHistCur++;
			}
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			指定座標にコマを強制的に置く
	///	@param[in]		color	コマ色
	///	@param[in]		y	マスのY座標
	///	@param[in]		x	マスのX座標
	///	@return			0 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int setMasuStsForcibly(int color,int y,int x)
	{
		int ret = -1;
		ret = 0;
		for (int i = 0; i < mMasuCntMax; i++){
			System.arraycopy(this.mMasuSts[i], 0, this.mMasuStsOld[i], 0, this.mMasuSts[i].length);
		}
		this.mMasuSts[y][x] = color;
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			マスの数変更
	///	@param[in]		cnt	マスの数
	///	@return			0 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int setMasuCnt(int cnt)
	{
		int ret = -1,chg = 0;

		if(checkPara(cnt,0,this.mMasuCntMax) == 0){
			if(this.mMasuCnt != cnt) chg = 1;
			this.mMasuCnt = cnt;
			ret = 0;
			if(chg == 1) this.reset();
		}

		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ポイント座標取得
	///	@param[in]		color	コマ色
	///	@param[in]		num	ポイント
	///	@return			ポイント座標 null : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiPoint getPoint(int color,int num)
	{
		ReversiPoint ret = null;
		if(this.checkPara(num,0,(this.mMasuCnt * this.mMasuCnt) - 1) == 0){
			if(color == ReversiConst.REVERSI_STS_BLACK)			ret = this.mMasuPointB[num];
			else if(color == ReversiConst.REVERSI_STS_WHITE)	ret = this.mMasuPointW[num];
			else if(color == ReversiConst.REVERSI_STS_BLUE)		ret = this.mMasuPointL[num];
			else												ret = this.mMasuPointR[num];
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			ポイント座標数取得
	///	@param[in]		color	コマ色
	///	@return			ポイント座標数取得
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getPointCnt(int color)
	{
		int ret = 0;
		if(color == ReversiConst.REVERSI_STS_BLACK)			ret = this.mMasuPointCntB;
		else if(color == ReversiConst.REVERSI_STS_WHITE)	ret = this.mMasuPointCntW;
		else if(color == ReversiConst.REVERSI_STS_BLUE)		ret = this.mMasuPointCntL;
		else												ret = this.mMasuPointCntR;
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			コマ数取得
	///	@param[in]		color	コマ色
	///	@return			コマ数取得
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getBetCnt(int color)
	{
		int ret = 0;
		if(color == ReversiConst.REVERSI_STS_BLACK)			ret = this.mMasuBetCntB;
		else if(color == ReversiConst.REVERSI_STS_WHITE)	ret = this.mMasuBetCntW;
		else if(color == ReversiConst.REVERSI_STS_BLUE)		ret = this.mMasuBetCntL;
		else												ret = this.mMasuBetCntR;
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			履歴取得
	///	@param[in]		num	ポイント
	///	@return			履歴 null : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public ReversiHistory getHistory(int num)
	{
		ReversiHistory ret = null;
		if(this.checkPara(num,0,(this.mMasuCnt * this.mMasuCnt) - 1) == 0){
			ret = this.mMasuHist[num];
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			履歴数取得
	///	@return			履歴数
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getHistoryCnt()
	{
		int ret = 0;
		ret = this.mMasuHistCur;
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			角の隣に置いても角を取られないマス検索
	///	@param[in]		color	色
	///	@param[in]		y	Y座標
	///	@param[in]		x	X座標
	///	@return			0 : 取られる それ以外 : 取られない
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int checkEdge(int color,int y,int x)
	{
		int style = 0,flg1 = 0,flg2 = 0;
		int loop,loop2;
		if(y == 0 && x == 1){
			for(loop = x,flg1 = 0,flg2 = 0;loop < this.mMasuCnt;loop++){
				if(this.getMasuSts(y,loop) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(y,loop) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(y,loop) != color) && (this.getMasuSts(y,loop) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == 1 && x == 0){
			for(loop = y,flg1 = 0,flg2 = 0;loop < this.mMasuCnt;loop++){
				if(this.getMasuSts(loop,x) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(loop,x) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(loop,x) != color) && (this.getMasuSts(loop,x) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == 1 && x == 1){
			for(loop = y,flg1 = 0,flg2 = 0;loop < this.mMasuCnt;loop++){
				if(this.getMasuSts(loop,loop) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(loop,loop) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(loop,loop) != color) && (this.getMasuSts(loop,loop) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == 0 && x == (this.mMasuCnt-2)){
			for(loop = x,flg1 = 0,flg2 = 0;loop >= 0;loop--){
				if(this.getMasuSts(y,loop) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(y,loop) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(y,loop) != color) && (this.getMasuSts(y,loop) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == 1 && x == (this.mMasuCnt-1)){
			for(loop = y,flg1 = 0,flg2 = 0;loop < this.mMasuCnt;loop++){
				if(this.getMasuSts(loop,x) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(loop,x) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(loop,x) != color) && (this.getMasuSts(loop,x) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == 1 && x == (this.mMasuCnt-2)){
			for(loop = y,loop2 = x,flg1 = 0,flg2 = 0;loop < this.mMasuCnt;loop++,loop2--){
				if(this.getMasuSts(loop,loop2) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(loop,loop2) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(loop,loop2) != color) && (this.getMasuSts(loop,loop2) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == (this.mMasuCnt-2) && x == 0){
			for(loop = y,flg1 = 0,flg2 = 0;loop >= 0;loop--){
				if(this.getMasuSts(loop,x) == color) flg1=1;
				if(flg1 == 1 && this.getMasuSts(loop,x) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(loop,x) != color) && (this.getMasuSts(loop,x) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == (this.mMasuCnt-1) && x == 1){
			for(loop = x,flg1 = 0,flg2 = 0;loop < this.mMasuCnt;loop++){
				if(this.getMasuSts(y,loop) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(y,loop) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(y,loop) != color) && (this.getMasuSts(y,loop) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == (this.mMasuCnt-2) && x == 1){
			for(loop = y,loop2 = x,flg1 = 0,flg2 = 0;loop >= 0;loop--,loop2++){
				if(this.getMasuSts(loop,loop2) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(loop,loop2) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(loop,loop2) != color) && (this.getMasuSts(loop,loop2) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == (this.mMasuCnt-2) && x == (this.mMasuCnt-1)){
			for(loop = y,flg1 = 0,flg2 = 0;loop >= 0;loop--){
				if(this.getMasuSts(loop,x) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(loop,x) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(loop,x) != color) && (this.getMasuSts(loop,x) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == (this.mMasuCnt-1) && x == (this.mMasuCnt-2)){
			for(loop = x,flg1 = 0,flg2 = 0;loop >= 0;loop--){
				if(this.getMasuSts(y,loop) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(y,loop) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(y,loop) != color) && (this.getMasuSts(y,loop) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}
		if(y == (this.mMasuCnt-2) && x == (this.mMasuCnt-2)){
			for(loop = y,loop2 = x,flg1 = 0,flg2 = 0;loop >= 0;loop--,loop2--){
				if(this.getMasuSts(loop,loop2) == color) flg1 = 1;
				if(flg1 == 1 && this.getMasuSts(loop,loop2) == ReversiConst.REVERSI_STS_NONE) break;
				if((flg1 == 1) && (this.getMasuSts(loop,loop2) != color) && (this.getMasuSts(loop,loop2) != ReversiConst.REVERSI_STS_NONE)) flg2 = 1;
			}
			if((flg1 == 1) && (flg2 == 0)) style = 1;
		}

		return style;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			指定座標が角か取得
	///	@param[in]		y	Y座標
	///	@param[in]		x	X座標
	///	@return			0 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getEdgeSideZero(int y,int x)
	{
		int ret = -1;
		if(
				(y == 0 && x == 0)
			||	(y == 0 && x == (this.mMasuCnt-1))
			||	(y == (this.mMasuCnt-1) && x == 0)
			||	(y == (this.mMasuCnt-1) && x == (this.mMasuCnt-1))
		){
			ret = 0;
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			指定座標が角の一つ手前か取得
	///	@param[in]		y	Y座標
	///	@param[in]		x	X座標
	///	@return			0 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getEdgeSideOne(int y,int x)
	{
		int ret = -1;
		if(
				(y == 0 && x == 1)
			||	(y == 0 && x == (this.mMasuCnt-2))
			||	(y == 1 && x == 0)
			||	(y == 1 && x == 1)
			||	(y == 1 && x == (this.mMasuCnt-2))
			||	(y == 1 && x == (this.mMasuCnt-1))
			||	(y == (this.mMasuCnt-2) && x == 0)
			||	(y == (this.mMasuCnt-2) && x == 1)
			||	(y == (this.mMasuCnt-2) && x == (this.mMasuCnt-2))
			||	(y == (this.mMasuCnt-2) && x == (this.mMasuCnt-1))
			||	(y == (this.mMasuCnt-1) && x == 1)
			||	(y == (this.mMasuCnt-1) && x == (this.mMasuCnt-2))
		){
			ret = 0;
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			指定座標が角の二つ手前か取得
	///	@param[in]		y	Y座標
	///	@param[in]		x	X座標
	///	@return			0 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getEdgeSideTwo(int y,int x)
	{
		int ret = -1;
		if(
				(y == 0 && x == 2)
			||	(y == 0 && x == (this.mMasuCnt-3))
			||	(y == 2 && x == 0)
			||	(y == 2 && x == 2)
			||	(y == 2 && x == (this.mMasuCnt-3))
			||	(y == 2 && x == (this.mMasuCnt-1))
			||	(y == (this.mMasuCnt-3) && x == 0)
			||	(y == (this.mMasuCnt-3) && x == 2)
			||	(y == (this.mMasuCnt-3) && x == (this.mMasuCnt-3))
			||	(y == (this.mMasuCnt-3) && x == (this.mMasuCnt-1))
			||	(y == (this.mMasuCnt-1) && x == 2)
			||	(y == (this.mMasuCnt-1) && x == (this.mMasuCnt-3))
		){
			ret = 0;
		}
		return ret;
	}

	////////////////////////////////////////////////////////////////////////////////
	///	@brief			指定座標が角の三つ以上手前か取得
	///	@param[in]		y	Y座標
	///	@param[in]		x	X座標
	///	@return			0 : 成功 それ以外 : 失敗
	///	@author			Yuta Yoshinaga
	///	@date			2018.04.01
	///
	////////////////////////////////////////////////////////////////////////////////
	public int getEdgeSideThree(int y,int x){
		int ret = -1;
		if(
				(y == 0 && (3 <= x && x <= (this.mMasuCnt-4)))
			||	((3 <= y && y <= (this.mMasuCnt-4)) && x == 0)
			||	(y == (this.mMasuCnt-1) && (3 <= x && x <= (this.mMasuCnt-4)))
			||	((3 <= y && y <= (this.mMasuCnt-4)) && x == (this.mMasuCnt-1))
		){
			ret = 0;
		}
		return ret;
	}
}
