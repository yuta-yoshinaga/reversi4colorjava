////////////////////////////////////////////////////////////////////////////////
///	@file			FuncsJsonTest.java
///	@brief			ファンクションJSONテストクラス実装ファイル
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

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.model.FuncsJson;

////////////////////////////////////////////////////////////////////////////////
///	@class		FuncsJsonTest
///	@brief		ファンクションJSONテストクラス
///
////////////////////////////////////////////////////////////////////////////////
class FuncsJsonTest extends FuncsJson {

	@Test
	void testGetFunc() {
		String tgt = this.getFunc();
		boolean flag = false;
		if(tgt.isEmpty())	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetFunc() {
		this.setFunc("test");
		String tgt = this.getFunc();
		boolean flag = false;
		if(tgt.equals("test"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetParam1() {
		String tgt = this.getParam1();
		boolean flag = false;
		if(tgt.isEmpty())	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetParam1() {
		this.setParam1("test");
		String tgt = this.getParam1();
		boolean flag = false;
		if(tgt.equals("test"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetParam2() {
		String tgt = this.getParam2();
		boolean flag = false;
		if(tgt.isEmpty())	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetParam2() {
		this.setParam2("test");
		String tgt = this.getParam2();
		boolean flag = false;
		if(tgt.equals("test"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetParam3() {
		String tgt = this.getParam3();
		boolean flag = false;
		if(tgt.isEmpty())	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetParam3() {
		this.setParam3("test");
		String tgt = this.getParam3();
		boolean flag = false;
		if(tgt.equals("test"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetParam4() {
		String tgt = this.getParam4();
		boolean flag = false;
		if(tgt.isEmpty())	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetParam4() {
		this.setParam4("test");
		String tgt = this.getParam4();
		boolean flag = false;
		if(tgt.equals("test"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testGetParam5() {
		String tgt = this.getParam5();
		boolean flag = false;
		if(tgt.isEmpty())	flag = true;
		assertTrue(flag);
	}

	@Test
	void testSetParam5() {
		this.setParam5("test");
		String tgt = this.getParam5();
		boolean flag = false;
		if(tgt.equals("test"))	flag = true;
		assertTrue(flag);
	}

	@Test
	void testFuncsJson() {
		FuncsJson tgt = new FuncsJson();
		boolean flag = false;
		if(tgt != null)	flag = true;
		assertTrue(flag);
	}

}
