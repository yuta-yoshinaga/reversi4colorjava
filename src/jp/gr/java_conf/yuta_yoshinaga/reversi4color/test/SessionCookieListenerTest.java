package jp.gr.java_conf.yuta_yoshinaga.reversi4color.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.SessionCookieConfig;

import org.junit.jupiter.api.Test;

import jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller.SessionCookieListener;

class SessionCookieListenerTest {
	@Test
	void configuresSessionCookie() {
		Map<String, Object> values = new HashMap<>();
		SessionCookieConfig config = (SessionCookieConfig) Proxy.newProxyInstance(getClass().getClassLoader(),
				new Class<?>[] { SessionCookieConfig.class }, (proxy, method, args) -> {
					if (method.getName().equals("setHttpOnly")) values.put("HttpOnly", args[0]);
					if (method.getName().equals("setAttribute")) values.put((String) args[0], args[1]);
					return null;
				});
		ServletContext context = (ServletContext) Proxy.newProxyInstance(getClass().getClassLoader(),
				new Class<?>[] { ServletContext.class }, (proxy, method, args) ->
						method.getName().equals("getSessionCookieConfig") ? config : null);
		new SessionCookieListener().contextInitialized(new ServletContextEvent(context));
		assertEquals(true, values.get("HttpOnly"));
		assertEquals("Lax", values.get("SameSite"));
	}
}
