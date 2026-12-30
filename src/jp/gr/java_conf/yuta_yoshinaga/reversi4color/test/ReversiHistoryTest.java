////////////////////////////////////////////////////////////////////////////////
///	@file			ReversiHistoryTest.java
///	@brief			リバーシ履歴テストクラス実装ファイル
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

package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiHistory;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPoint;

////////////////////////////////////////////////////////////////////////////////
///	@class		ReversiHistoryTest
///	@brief		リバーシ履歴テストクラス
///
////////////////////////////////////////////////////////////////////////////////
class ReversiHistoryTest extends ReversiHistory
{

	@Test
	void testGetPoint() {
		ReversiPoint tgt = this.getPoint();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetPoint() {
		this.setPoint(new ReversiPoint());
		ReversiPoint tgt = this.getPoint();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetColor() {
		int tgt = this.getColor();
		boolean flag = false;
		if(tgt == -1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetColor() {
		this.setColor(0);
		int tgt = this.getColor();
		boolean flag = false;
		if(tgt == 0)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testReversiHistory() {
		ReversiHistory tgt = new ReversiHistory();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testReset() {
		this.reset();
		ReversiPoint tgt = this.getPoint();
		boolean flag = true;
		if(tgt == null)			flag = false;
		if(tgt.getX() != -1)		flag = false;
		if(tgt.getY() != -1)		flag = false;
		if(this.getColor() != -1)	flag = false;
		assertTrue(flag);
	}

}
