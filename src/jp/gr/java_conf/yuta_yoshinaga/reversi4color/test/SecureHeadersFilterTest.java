package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import jakarta.servlet.FilterChain;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller.SecureHeadersFilter;

class SecureHeadersFilterTest {
	private static final Map<String, String> EXPECTED = Map.of(
			"X-Content-Type-Options", "nosniff",
			"Referrer-Policy", "same-origin");

	@Test
	void setsHeadersBeforeTheReplyIsWritten() throws Exception {
		Map<String, String> headers = new HashMap<>();
		HttpServletResponse response = (HttpServletResponse) Proxy.newProxyInstance(getClass().getClassLoader(),
				new Class<?>[] { HttpServletResponse.class }, (proxy, method, args) -> {
					if (method.getName().equals("setHeader")) headers.put((String) args[0], (String) args[1]);
					return null;
				});
		List<Map<String, String>> seenByChain = new ArrayList<>();
		FilterChain chain = (req, res) -> seenByChain.add(Map.copyOf(headers));

		new SecureHeadersFilter().doFilter(null, response, chain);

		assertEquals(List.of(EXPECTED), seenByChain);
	}

	@Test
	void coversEveryPath() {
		assertArrayEquals(new String[] { "/*" }, SecureHeadersFilter.class.getAnnotation(WebFilter.class).value());
	}
}
