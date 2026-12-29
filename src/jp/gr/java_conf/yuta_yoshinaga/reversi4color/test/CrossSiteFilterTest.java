package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller.CrossSiteFilter;

class CrossSiteFilterTest {
	private record Result(int status, int chainCalls) {}

	private Result run(String fetchSite, String origin, String host) throws Exception {
		Map<String, String> headers = new HashMap<>();
		if (fetchSite != null) headers.put("Sec-Fetch-Site", fetchSite);
		if (origin != null) headers.put("Origin", origin);
		if (host != null) headers.put("Host", host);
		HttpServletRequest request = (HttpServletRequest) Proxy.newProxyInstance(getClass().getClassLoader(),
				new Class<?>[] { HttpServletRequest.class }, (proxy, method, args) ->
						method.getName().equals("getHeader") ? headers.get(args[0]) : null);
		int[] status = { 200 };
		HttpServletResponse response = (HttpServletResponse) Proxy.newProxyInstance(getClass().getClassLoader(),
				new Class<?>[] { HttpServletResponse.class }, (proxy, method, args) -> {
					if (method.getName().equals("setStatus")) status[0] = (Integer) args[0];
					return null;
				});
		int[] calls = { 0 };
		FilterChain chain = (req, res) -> calls[0]++;
		new CrossSiteFilter().doFilter(request, response, chain);
		return new Result(status[0], calls[0]);
	}

	private void assertResult(int expectedStatus, int expectedCalls, Result result) {
		assertEquals(expectedStatus, result.status());
		assertEquals(expectedCalls, result.chainCalls());
	}

	@Test
	void checksFetchSiteValues() throws Exception {
		assertResult(200, 1, run("same-origin", "https://other.example", "example.com"));
		assertResult(200, 1, run("none", null, "example.com"));
		assertResult(403, 0, run("same-site", null, "example.com"));
		assertResult(403, 0, run("cross-site", null, "example.com"));
	}

	@Test
	void checksOriginWhenFetchSiteIsMissing() throws Exception {
		assertResult(200, 1, run(null, null, "example.com"));
		assertResult(200, 1, run(null, "http://example.com", "example.com"));
		assertResult(403, 0, run(null, "http://example.com:8080", "example.com"));
		assertResult(403, 0, run(null, "http://other.example", "example.com"));
		assertResult(403, 0, run(null, "null", "example.com"));
		assertResult(403, 0, run(null, "not a uri", "example.com"));
		assertResult(403, 0, run(null, "file:///path", "example.com"));
		assertResult(200, 1, run(null, "HTTP://EXAMPLE.COM", "example.com"));
		assertResult(200, 1, run(null, "https://example.com", "EXAMPLE.COM"));
		assertResult(200, 1, run(null, "https://example.com:8443", "EXAMPLE.COM:8443"));
	}
}
