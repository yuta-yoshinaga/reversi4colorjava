////////////////////////////////////////////////////////////////////////////////
///	@file			CallbacksJsonTest.java
///	@brief			コールバックJSONテストクラス実装ファイル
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

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.CallbacksJson;
import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.FuncsJson;

////////////////////////////////////////////////////////////////////////////////
///	@class		CallbacksJsonTest
///	@brief		コールバックJSONテストクラス
///
////////////////////////////////////////////////////////////////////////////////
class CallbacksJsonTest extends CallbacksJson {

	@Test
	void testGetFuncs() {
		ArrayList<FuncsJson> tgt = this.getFuncs();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetFuncs() {
		this.setFuncs(new ArrayList<FuncsJson>());
		ArrayList<FuncsJson> tgt = this.getFuncs();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

	@Test
	void testCallbacksJson() {
		CallbacksJson tgt = new CallbacksJson();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

}
