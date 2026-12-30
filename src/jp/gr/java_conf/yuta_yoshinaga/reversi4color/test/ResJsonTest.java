////////////////////////////////////////////////////////////////////////////////
///	@file			ResJsonTest.java
///	@brief			レスポンスJSONテストクラス実装ファイル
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

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.CallbacksJson;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.ResJson;

////////////////////////////////////////////////////////////////////////////////
///	@class		ResJsonTest
///	@brief		レスポンスJSONテストクラス
///
////////////////////////////////////////////////////////////////////////////////
class ResJsonTest extends ResJson {

	@Test
	void testGetAuth() {
		String tgt = this.getAuth();
		boolean flag = false;
		if(tgt.isEmpty())	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetAuth() {
		this.setAuth("test");
		String tgt = this.getAuth();
		boolean flag = false;
		if(tgt.equals("test"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetCallbacks() {
		CallbacksJson tgt = this.getCallbacks();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetCallbacks() {
		this.setCallbacks(new CallbacksJson());
		CallbacksJson tgt = this.getCallbacks();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testResJson() {
		ResJson tgt = new ResJson();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

}
