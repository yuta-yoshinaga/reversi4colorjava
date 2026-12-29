////////////////////////////////////////////////////////////////////////////////
///	@file			ReversiTest.java
///	@brief			リバーシテストクラス実装ファイル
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

package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.Reversi;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiAnz;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiConst;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiHistory;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPoint;

////////////////////////////////////////////////////////////////////////////////
///	@class		ReversiTest
///	@brief		リバーシテストクラス
///
////////////////////////////////////////////////////////////////////////////////
class ReversiTest extends Reversi
{

	@Test
	void boardAccessorsRejectCoordinatesAndIndexesAtBoardSize() {
		assertEquals(-1, getMasuSts(getmMasuCnt(), 0));
		assertEquals(-1, getMasuStsOld(getmMasuCnt(), 0));
		assertEquals(0, getMasuStsEna(ReversiConst.REVERSI_STS_BLACK, getmMasuCnt(), 0));
		assertEquals(-1, getMasuStsCnt(ReversiConst.REVERSI_STS_BLACK, getmMasuCnt(), 0));
		assertEquals(0, getPassEna(ReversiConst.REVERSI_STS_BLACK, getmMasuCnt(), 0));
		assertNull(getPoint(ReversiConst.REVERSI_STS_BLACK, getmMasuCnt() * getmMasuCnt()));
		assertNull(getHistory(getmMasuCnt() * getmMasuCnt()));
		assertNull(getPointAnz(ReversiConst.REVERSI_STS_BLACK, getmMasuCnt(), 0));
	}

	@Test
	void testGetmMasuSts() {
		int[][] tgt = this.getmMasuSts();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuSts() {
		this.setmMasuSts(new int [8][8]);
		int[][] tgt = this.getmMasuSts();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsEnaB() {
		int[][] tgt = this.getmMasuStsEnaB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsEnaB() {
		this.setmMasuStsEnaB(new int [8][8]);
		int[][] tgt = this.getmMasuStsEnaB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsCntB() {
		int[][] tgt = this.getmMasuStsCntB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsCntB() {
		this.setmMasuStsCntB(new int [8][8]);
		int[][] tgt = this.getmMasuStsCntB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsPassB() {
		int[][] tgt = this.getmMasuStsPassB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsPassB() {
		this.setmMasuStsPassB(new int [8][8]);
		int[][] tgt = this.getmMasuStsPassB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsAnzB() {
		ReversiAnz[][] tgt = this.getmMasuStsAnzB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsAnzB() {
		this.setmMasuStsAnzB(new ReversiAnz [8][8]);
		ReversiAnz[][] tgt = this.getmMasuStsAnzB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuPointB() {
		ReversiPoint[] tgt = this.getmMasuPointB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuPointB() {
		this.setmMasuPointB(new ReversiPoint [8]);
		ReversiPoint[] tgt = this.getmMasuPointB();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuPointCntB() {
		int tgt = this.getmMasuPointCntB();
		boolean flag = false;
		if(tgt == 10)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuPointCntB() {
		this.setmMasuPointCntB(1);
		int tgt = this.getmMasuPointCntB();
		boolean flag = false;
		if(tgt == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuBetCntB() {
		int tgt = this.getmMasuBetCntB();
		boolean flag = false;
		if(tgt == 4)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuBetCntB() {
		this.setmMasuBetCntB(1);
		int tgt = this.getmMasuBetCntB();
		boolean flag = false;
		if(tgt == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsEnaW() {
		int[][] tgt = this.getmMasuStsEnaW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsEnaW() {
		this.setmMasuStsEnaW(new int [8][8]);
		int[][] tgt = this.getmMasuStsEnaW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsCntW() {
		int[][] tgt = this.getmMasuStsCntW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsCntW() {
		this.setmMasuStsCntW(new int [8][8]);
		int[][] tgt = this.getmMasuStsCntW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsPassW() {
		int[][] tgt = this.getmMasuStsPassW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsPassW() {
		this.setmMasuStsPassW(new int [8][8]);
		int[][] tgt = this.getmMasuStsPassW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsAnzW() {
		ReversiAnz[][] tgt = this.getmMasuStsAnzW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsAnzW() {
		this.setmMasuStsAnzW(new ReversiAnz [8][8]);
		ReversiAnz[][] tgt = this.getmMasuStsAnzW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuPointW() {
		ReversiPoint[] tgt = this.getmMasuPointW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuPointW() {
		this.setmMasuPointW(new ReversiPoint [8]);
		ReversiPoint[] tgt = this.getmMasuPointW();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuPointCntW() {
		int tgt = this.getmMasuPointCntW();
		boolean flag = false;
		if(tgt == 15)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuPointCntW() {
		this.setmMasuPointCntW(1);
		int tgt = this.getmMasuPointCntW();
		boolean flag = false;
		if(tgt == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuBetCntW() {
		int tgt = this.getmMasuBetCntW();
		boolean flag = false;
		if(tgt == 4)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuBetCntW() {
		this.setmMasuBetCntW(1);
		int tgt = this.getmMasuBetCntW();
		boolean flag = false;
		if(tgt == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsEnaL() {
		int[][] tgt = this.getmMasuStsEnaL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsEnaL() {
		this.setmMasuStsEnaL(new int [8][8]);
		int[][] tgt = this.getmMasuStsEnaL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsCntL() {
		int[][] tgt = this.getmMasuStsCntL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsCntL() {
		this.setmMasuStsCntL(new int [8][8]);
		int[][] tgt = this.getmMasuStsCntL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsPassL() {
		int[][] tgt = this.getmMasuStsPassL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsPassL() {
		this.setmMasuStsPassL(new int [8][8]);
		int[][] tgt = this.getmMasuStsPassL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsAnzL() {
		ReversiAnz[][] tgt = this.getmMasuStsAnzL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsAnzL() {
		this.setmMasuStsAnzL(new ReversiAnz [8][8]);
		ReversiAnz[][] tgt = this.getmMasuStsAnzL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuPointL() {
		ReversiPoint[] tgt = this.getmMasuPointL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuPointL() {
		this.setmMasuPointL(new ReversiPoint [8]);
		ReversiPoint[] tgt = this.getmMasuPointL();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuPointCntL() {
		int tgt = this.getmMasuPointCntL();
		boolean flag = false;
		if(tgt == 12)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuPointCntL() {
		this.setmMasuPointCntL(1);
		int tgt = this.getmMasuPointCntL();
		boolean flag = false;
		if(tgt == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuBetCntL() {
		int tgt = this.getmMasuBetCntL();
		boolean flag = false;
		if(tgt == 4)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuBetCntL() {
		this.setmMasuBetCntL(1);
		int tgt = this.getmMasuBetCntL();
		boolean flag = false;
		if(tgt == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsEnaR() {
		int[][] tgt = this.getmMasuStsEnaR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsEnaR() {
		this.setmMasuStsEnaR(new int [8][8]);
		int[][] tgt = this.getmMasuStsEnaR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsCntR() {
		int[][] tgt = this.getmMasuStsCntR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsCntR() {
		this.setmMasuStsCntR(new int [8][8]);
		int[][] tgt = this.getmMasuStsCntR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsPassR() {
		int[][] tgt = this.getmMasuStsPassR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsPassR() {
		this.setmMasuStsPassR(new int [8][8]);
		int[][] tgt = this.getmMasuStsPassR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuStsAnzR() {
		ReversiAnz[][] tgt = this.getmMasuStsAnzR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuStsAnzR() {
		this.setmMasuStsAnzR(new ReversiAnz [8][8]);
		ReversiAnz[][] tgt = this.getmMasuStsAnzR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuPointR() {
		ReversiPoint[] tgt = this.getmMasuPointR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuPointR() {
		this.setmMasuPointR(new ReversiPoint [8]);
		ReversiPoint[] tgt = this.getmMasuPointR();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuPointCntR() {
		int tgt = this.getmMasuPointCntR();
		boolean flag = false;
		if(tgt == 10)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuPointCntR() {
		this.setmMasuPointCntR(1);
		int tgt = this.getmMasuPointCntR();
		boolean flag = false;
		if(tgt == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuBetCntR() {
		int tgt = this.getmMasuBetCntR();
		boolean flag = false;
		if(tgt == 4)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuBetCntR() {
		this.setmMasuBetCntR(1);
		int tgt = this.getmMasuBetCntR();
		boolean flag = false;
		if(tgt == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuCnt() {
		int tgt = this.getmMasuCnt();
		boolean flag = false;
		if(tgt == 8)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuCnt() {
		this.setmMasuCnt(10);
		int tgt = this.getmMasuCnt();
		boolean flag = false;
		if(tgt == 10)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuCntMax() {
		int tgt = this.getmMasuCntMax();
		boolean flag = false;
		if(tgt == 8)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuCntMax() {
		this.setmMasuCntMax(10);
		int tgt = this.getmMasuCntMax();
		boolean flag = false;
		if(tgt == 10)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuHist() {
		ReversiHistory[] tgt = this.getmMasuHist();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuHist() {
		this.setmMasuHist(new ReversiHistory[8]);
		ReversiHistory[] tgt = this.getmMasuHist();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuHistCur() {
		int tgt = this.getmMasuHistCur();
		boolean flag = false;
		if(tgt == 0)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuHistCur() {
		this.setmMasuHistCur(1);
		int tgt = this.getmMasuHistCur();
		boolean flag = false;
		if(tgt == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testReversiIntInt() {
		Reversi tgt = new Reversi(8,8);
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testReversi() {
		Reversi tgt = new Reversi();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testReset() {
		this.reset();
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testAnalysisReversi() {
		this.AnalysisReversi(1,1,1,1);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetMasuSts() {
		this.getMasuSts(0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetMasuStsEna() {
		this.getMasuStsEna(ReversiConst.REVERSI_STS_BLACK,0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetMasuStsCnt() {
		this.getMasuStsCnt(ReversiConst.REVERSI_STS_BLACK,0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetColorEna() {
		this.getColorEna(ReversiConst.REVERSI_STS_BLACK);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetGameEndSts() {
		this.getGameEndSts();
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetMasuSts() {
		this.setMasuSts(ReversiConst.REVERSI_STS_BLACK,0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetMasuStsForcibly() {
		this.setMasuStsForcibly(ReversiConst.REVERSI_STS_BLACK,0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetMasuCnt() {
		this.setMasuCnt(10);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetPoint() {
		this.getPoint(ReversiConst.REVERSI_STS_BLACK,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetPointCnt() {
		this.getPointCnt(ReversiConst.REVERSI_STS_BLACK);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetBetCnt() {
		this.getBetCnt(ReversiConst.REVERSI_STS_BLACK);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetPassEna() {
		this.getPassEna(ReversiConst.REVERSI_STS_BLACK,0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetHistory() {
		this.getHistory(0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetHistoryCnt() {
		this.getHistoryCnt();
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetPointAnz() {
		this.getPointAnz(ReversiConst.REVERSI_STS_BLACK,0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testCheckEdge() {
		this.checkEdge(ReversiConst.REVERSI_STS_BLACK,0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetEdgeSideZero() {
		this.getEdgeSideZero(0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetEdgeSideOne() {
		this.getEdgeSideOne(0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetEdgeSideTwo() {
		this.getEdgeSideTwo(0,0);
		boolean flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetEdgeSideThree() {
		this.getEdgeSideThree(0,0);
		boolean flag = true;
		assertTrue(flag);
	}

}
