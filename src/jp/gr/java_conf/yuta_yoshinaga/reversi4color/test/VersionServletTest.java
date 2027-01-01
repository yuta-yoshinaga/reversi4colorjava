package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller.VersionServlet;

class VersionServletTest {
	@Test
	void returnsCommitWhenConfigured() {
		assertEquals("0123456789abcdef0123456789abcdef01234567",
				VersionServlet.formatVersion("0123456789abcdef0123456789abcdef01234567"));
		assertResponse("0123456789abcdef0123456789abcdef01234567", "0123456789abcdef0123456789abcdef01234567\n");
	}

	@Test
	void returnsUnknownWhenCommitIsMissingOrEmpty() {
		assertEquals("unknown", VersionServlet.formatVersion(null));
		assertEquals("unknown", VersionServlet.formatVersion(""));
		assertResponse(null, "unknown\n");
		assertResponse("", "unknown\n");
	}

	private static void assertResponse(String value, String expected) {
		Map<String, String> headers = new HashMap<>();
		StringWriter body = new StringWriter();
		HttpServletResponse response = (HttpServletResponse) Proxy.newProxyInstance(VersionServletTest.class.getClassLoader(),
				new Class<?>[] { HttpServletResponse.class }, (proxy, method, args) -> {
					if (method.getName().equals("setContentType")) headers.put("Content-Type", (String) args[0]);
					if (method.getName().equals("setHeader")) headers.put((String) args[0], (String) args[1]);
					if (method.getName().equals("getWriter")) return new PrintWriter(body);
					return null;
				});
		try {
			VersionServlet.writeVersion(response, value);
		} catch (Exception ex) {
			throw new AssertionError(ex);
		}
		assertEquals(expected, body.toString());
		assertEquals("text/plain; charset=utf-8", headers.get("Content-Type"));
		assertEquals("no-store", headers.get("Cache-Control"));
		assertFalse(headers.keySet().stream().anyMatch(key -> key.equalsIgnoreCase("Set-Cookie")));
	}
}
