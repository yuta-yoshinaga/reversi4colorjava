////////////////////////////////////////////////////////////////////////////////
///	@file			ReversiPointTest.java
///	@brief			リバーシポイントテストクラス実装ファイル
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

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ReversiPoint;

////////////////////////////////////////////////////////////////////////////////
///	@class		ReversiPointTest
///	@brief		リバーシポイントテストクラス
///
////////////////////////////////////////////////////////////////////////////////
class ReversiPointTest extends ReversiPoint
{

	@Test
	void testGetX() {
		int x = this.getX();
		boolean flag = false;
		if(x == 0)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetX() {
		this.setX(1);
		int x = this.getX();
		boolean flag = false;
		if(x == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetY() {
		int y = this.getY();
		boolean flag = false;
		if(y == 0)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetY() {
		this.setY(1);
		int y = this.getY();
		boolean flag = false;
		if(y == 1)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testReversiPoint() {
		ReversiPoint tgt = new ReversiPoint();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

}
