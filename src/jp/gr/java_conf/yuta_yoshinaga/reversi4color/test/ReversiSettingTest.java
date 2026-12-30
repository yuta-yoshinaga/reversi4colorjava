////////////////////////////////////////////////////////////////////////////////
///	@file			ReversiSettingTest.java
///	@brief			アプリ設定テストクラス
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

package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiConst;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiSetting;

////////////////////////////////////////////////////////////////////////////////
///	@class		ReversiSettingTest
///	@brief		アプリ設定テストクラス
///
////////////////////////////////////////////////////////////////////////////////
class ReversiSettingTest extends ReversiSetting
{

	@Test
	void testGetmMode() {
		int tgt = this.getmMode();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_MODE_ONE)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMode() {
		this.setmMode(ReversiConst.DEF_MODE_TWO);
		int tgt = this.getmMode();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_MODE_TWO)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmType() {
		int tgt = this.getmType();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_TYPE_NOR)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmType() {
		this.setmType(ReversiConst.DEF_TYPE_NOR);
		int tgt = this.getmType();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_TYPE_NOR)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmPlayer() {
		int tgt = this.getmPlayer();
		boolean flag = false;
		if(tgt == ReversiConst.REVERSI_STS_BLACK)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmPlayer() {
		this.setmPlayer(ReversiConst.REVERSI_STS_WHITE);
		int tgt = this.getmPlayer();
		boolean flag = false;
		if(tgt == ReversiConst.REVERSI_STS_WHITE)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmAssist() {
		int tgt = this.getmAssist();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_ASSIST_ON)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmAssist() {
		this.setmAssist(ReversiConst.DEF_ASSIST_OFF);
		int tgt = this.getmAssist();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_ASSIST_OFF)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmGameSpd() {
		int tgt = this.getmGameSpd();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_GAME_SPD_MID)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmGameSpd() {
		this.setmGameSpd(ReversiConst.DEF_GAME_SPD_SLOW);
		int tgt = this.getmGameSpd();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_GAME_SPD_SLOW)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmEndAnim() {
		int tgt = this.getmEndAnim();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_END_ANIM_ON)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmEndAnim() {
		this.setmGameSpd(ReversiConst.DEF_END_ANIM_OFF);
		int tgt = this.getmGameSpd();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_END_ANIM_OFF)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuCntMenu() {
		int tgt = this.getmMasuCntMenu();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_MASU_CNT_12)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuCntMenu() {
		this.setmMasuCntMenu(ReversiConst.DEF_MASU_CNT_10);
		int tgt = this.getmMasuCntMenu();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_MASU_CNT_10)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmMasuCnt() {
		int tgt = this.getmMasuCnt();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_MASU_CNT_12_VAL)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmMasuCnt() {
		this.setmMasuCnt(ReversiConst.DEF_MASU_CNT_10_VAL);
		int tgt = this.getmMasuCnt();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_MASU_CNT_10_VAL)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmPlayCpuInterVal() {
		int tgt = this.getmPlayCpuInterVal();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_GAME_SPD_MID_VAL2)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmPlayCpuInterVal() {
		this.setmPlayCpuInterVal(ReversiConst.DEF_GAME_SPD_SLOW_VAL2);
		int tgt = this.getmPlayCpuInterVal();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_GAME_SPD_SLOW_VAL2)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmPlayDrawInterVal() {
		int tgt = this.getmPlayDrawInterVal();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_GAME_SPD_MID_VAL)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmPlayDrawInterVal() {
		this.setmPlayDrawInterVal(ReversiConst.DEF_GAME_SPD_SLOW_VAL);
		int tgt = this.getmPlayDrawInterVal();
		boolean flag = false;
		if(tgt == ReversiConst.DEF_GAME_SPD_SLOW_VAL)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmEndDrawInterVal() {
		int tgt = this.getmEndDrawInterVal();
		boolean flag = false;
		if(tgt == 100)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmEndDrawInterVal() {
		this.setmEndDrawInterVal(1000);
		int tgt = this.getmEndDrawInterVal();
		boolean flag = false;
		if(tgt == 1000)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmEndInterVal() {
		int tgt = this.getmEndInterVal();
		boolean flag = false;
		if(tgt == 500)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmEndInterVal() {
		this.setmEndInterVal(5000);
		int tgt = this.getmEndInterVal();
		boolean flag = false;
		if(tgt == 5000)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmPlayerColor1() {
		String tgt = this.getmPlayerColor1();
		boolean flag = false;
		if(tgt.equals("#000000"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmPlayerColor1() {
		this.setmPlayerColor1("#111111");
		String tgt = this.getmPlayerColor1();
		boolean flag = false;
		if(tgt.equals("#111111"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmPlayerColor2() {
		String tgt = this.getmPlayerColor2();
		boolean flag = false;
		if(tgt.equals("#FFFFFF"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmPlayerColor2() {
		this.setmPlayerColor2("#222222");
		String tgt = this.getmPlayerColor2();
		boolean flag = false;
		if(tgt.equals("#222222"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmPlayerColor3() {
		String tgt = this.getmPlayerColor3();
		boolean flag = false;
		if(tgt.equals("#0000FF"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmPlayerColor3() {
		this.setmPlayerColor3("#333333");
		String tgt = this.getmPlayerColor3();
		boolean flag = false;
		if(tgt.equals("#333333"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmPlayerColor4() {
		String tgt = this.getmPlayerColor4();
		boolean flag = false;
		if(tgt.equals("#FF0000"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmPlayerColor4() {
		this.setmPlayerColor4("#444444");
		String tgt = this.getmPlayerColor4();
		boolean flag = false;
		if(tgt.equals("#444444"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmBackGroundColor() {
		String tgt = this.getmBackGroundColor();
		boolean flag = false;
		if(tgt.equals("#00FF00"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmBackGroundColor() {
		this.setmBackGroundColor("#333333");
		String tgt = this.getmBackGroundColor();
		boolean flag = false;
		if(tgt.equals("#333333"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetmBorderColor() {
		String tgt = this.getmBorderColor();
		boolean flag = false;
		if(tgt.equals("#000000"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetmBorderColor() {
		this.setmBorderColor("#444444");
		String tgt = this.getmBorderColor();
		boolean flag = false;
		if(tgt.equals("#444444"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void checkValuesValidatesEveryAllowedRange() {
		ReversiSetting setting = new ReversiSetting();
		setting.reset();
		assertTrue(setting.checkValues());
		setting.setmMasuCntMenu(-1);
		setting.setmPlayCpuInterVal(-1);
		setting.setmPlayDrawInterVal(-1);
		assertTrue(setting.checkValues());

		setting.setmMode(-1);
		assertFalse(setting.checkValues());
		setting.setmMode(ReversiConst.DEF_MODE_ONE);
		assertTrue(setting.checkValues());
		setting.setmMode(ReversiConst.DEF_MODE_TWO);
		assertTrue(setting.checkValues());
		setting.setmMode(2);
		assertFalse(setting.checkValues());
		setting.setmMode(ReversiConst.DEF_MODE_ONE);

		setting.setmType(ReversiConst.DEF_TYPE_EASY - 1);
		assertFalse(setting.checkValues());
		setting.setmType(ReversiConst.DEF_TYPE_EASY);
		assertTrue(setting.checkValues());
		setting.setmType(ReversiConst.DEF_TYPE_HARD);
		assertTrue(setting.checkValues());
		setting.setmType(ReversiConst.DEF_TYPE_HARD + 1);
		assertTrue(setting.checkValues());
		setting.setmType(ReversiConst.DEF_TYPE_FAIR + 1);
		assertFalse(setting.checkValues());
		setting.setmType(ReversiConst.DEF_TYPE_HARD);

		setting.setmPlayer(0);
		assertFalse(setting.checkValues());
		setting.setmPlayer(ReversiConst.REVERSI_STS_BLACK);
		assertTrue(setting.checkValues());
		setting.setmPlayer(ReversiConst.REVERSI_STS_WHITE);
		assertTrue(setting.checkValues());
		setting.setmPlayer(ReversiConst.REVERSI_STS_RED);
		assertTrue(setting.checkValues());
		setting.setmPlayer(5);
		assertFalse(setting.checkValues());
		setting.setmPlayer(ReversiConst.REVERSI_STS_BLACK);

		setting.setmAssist(-1);
		assertFalse(setting.checkValues());
		setting.setmAssist(ReversiConst.DEF_ASSIST_OFF);
		assertTrue(setting.checkValues());
		setting.setmAssist(ReversiConst.DEF_ASSIST_ON);
		assertTrue(setting.checkValues());
		setting.setmAssist(2);
		assertFalse(setting.checkValues());
		setting.setmAssist(ReversiConst.DEF_ASSIST_ON);

		setting.setmGameSpd(-1);
		assertFalse(setting.checkValues());
		setting.setmGameSpd(ReversiConst.DEF_GAME_SPD_FAST);
		assertTrue(setting.checkValues());
		setting.setmGameSpd(ReversiConst.DEF_GAME_SPD_SLOW);
		assertTrue(setting.checkValues());
		setting.setmGameSpd(3);
		assertFalse(setting.checkValues());
		setting.setmGameSpd(ReversiConst.DEF_GAME_SPD_MID);

		setting.setmEndAnim(-1);
		assertFalse(setting.checkValues());
		setting.setmEndAnim(ReversiConst.DEF_END_ANIM_OFF);
		assertTrue(setting.checkValues());
		setting.setmEndAnim(ReversiConst.DEF_END_ANIM_ON);
		assertTrue(setting.checkValues());
		setting.setmEndAnim(2);
		assertFalse(setting.checkValues());
		setting.setmEndAnim(ReversiConst.DEF_END_ANIM_ON);

		setting.setmMasuCnt(ReversiConst.DEF_MASU_CNT_6_VAL - 1);
		assertFalse(setting.checkValues());
		setting.setmMasuCnt(ReversiConst.DEF_MASU_CNT_6_VAL);
		assertTrue(setting.checkValues());
		setting.setmMasuCnt(ReversiConst.DEF_MASU_CNT_MAX_VAL);
		assertTrue(setting.checkValues());
		setting.setmMasuCnt(ReversiConst.DEF_MASU_CNT_MAX_VAL + 1);
		assertFalse(setting.checkValues());
		setting.setmMasuCnt(7);
		assertTrue(setting.checkValues());
		setting.setmMasuCnt(ReversiConst.DEF_MASU_CNT_12_VAL);

		setting.setmEndDrawInterVal(-1);
		assertFalse(setting.checkValues());
		setting.setmEndDrawInterVal(0);
		assertTrue(setting.checkValues());
		setting.setmEndDrawInterVal(1);
		assertTrue(setting.checkValues());
		setting.setmEndDrawInterVal(100);
		setting.setmEndInterVal(-1);
		assertFalse(setting.checkValues());
		setting.setmEndInterVal(0);
		assertTrue(setting.checkValues());
		setting.setmEndInterVal(1);
		assertTrue(setting.checkValues());
		setting.setmEndInterVal(500);

		String[] colors = { "player1", "player2", "player3", "player4", "background", "border" };
		for (String color : colors) {
			setColor(setting, color, "a".repeat(64));
			assertTrue(setting.checkValues());
			setColor(setting, color, "a".repeat(65));
			assertFalse(setting.checkValues());
			setColor(setting, color, null);
			assertFalse(setting.checkValues());
			setColor(setting, color, "#000000");
			assertTrue(setting.checkValues());
		}
	}

	private static void setColor(ReversiSetting setting, String color, String value) {
		switch (color) {
		case "player1" -> setting.setmPlayerColor1(value);
		case "player2" -> setting.setmPlayerColor2(value);
		case "player3" -> setting.setmPlayerColor3(value);
		case "player4" -> setting.setmPlayerColor4(value);
		case "background" -> setting.setmBackGroundColor(value);
		case "border" -> setting.setmBorderColor(value);
		default -> throw new IllegalArgumentException(color);
		}
	}

	@Test
	void testReversiSetting() {
		ReversiSetting tgt = new ReversiSetting();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testReset() {
		this.reset();
		boolean flag = true;
		if(this.getmMode() != ReversiConst.DEF_MODE_ONE)						flag = false;
		if(this.getmType() != ReversiConst.DEF_TYPE_NOR)						flag = false;
		if(this.getmPlayer() != ReversiConst.REVERSI_STS_BLACK)					flag = false;
		if(this.getmAssist() != ReversiConst.DEF_ASSIST_ON)						flag = false;
		if(this.getmGameSpd() != ReversiConst.DEF_GAME_SPD_MID)					flag = false;
		if(this.getmEndAnim() != ReversiConst.DEF_END_ANIM_ON)					flag = false;
		if(this.getmMasuCntMenu() != ReversiConst.DEF_MASU_CNT_12)				flag = false;
		if(this.getmMasuCnt() != ReversiConst.DEF_MASU_CNT_12_VAL)				flag = false;
		if(this.getmPlayCpuInterVal() != ReversiConst.DEF_GAME_SPD_MID_VAL2)	flag = false;
		if(this.getmPlayDrawInterVal() != ReversiConst.DEF_GAME_SPD_MID_VAL)	flag = false;
		if(this.getmEndDrawInterVal() != 100)									flag = false;
		if(this.getmEndInterVal() != 500)										flag = false;
		if(!this.getmPlayerColor1().equals("#000000"))							flag = false;
		if(!this.getmPlayerColor2().equals("#FFFFFF"))							flag = false;
		if(!this.getmPlayerColor3().equals("#0000FF"))							flag = false;
		if(!this.getmPlayerColor4().equals("#FF0000"))							flag = false;
		if(!this.getmBackGroundColor().equals("#00FF00"))						flag = false;
		if(!this.getmBorderColor().equals("#000000"))							flag = false;
		assertTrue(flag);
	}

}
