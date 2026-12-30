package jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.SessionCookieConfig;
import jakarta.servlet.annotation.WebListener;

////////////////////////////////////////////////////////////////////////////////
/// @brief セッション Cookie の属性を設定するリスナー
////////////////////////////////////////////////////////////////////////////////
@WebListener
public class SessionCookieListener implements ServletContextListener {
	////////////////////////////////////////////////////////////////////////////////
	/// @brief セッション Cookie の保護属性を設定する
	/// @param[in] event	サーブレットコンテキストイベント
	@Override
	public void contextInitialized(ServletContextEvent event) {
		SessionCookieConfig config = event.getServletContext().getSessionCookieConfig();
		config.setHttpOnly(true);
		config.setAttribute("SameSite", "Lax");
	}
}
