package jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

////////////////////////////////////////////////////////////////////////////////
/// @brief 別サイトからのリクエストを拒否するフィルター
////////////////////////////////////////////////////////////////////////////////
@WebFilter("/FrontController")
public class CrossSiteFilter implements Filter {
	////////////////////////////////////////////////////////////////////////////////
	/// @brief フィルターを初期化する
	/// @param[in] config フィルター設定
	@Override
	public void init(FilterConfig config) throws ServletException {
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief フィルターを破棄する
	@Override
	public void destroy() {
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief 同一サイトのリクエストだけを通す
	/// @param[in] request サーブレットリクエスト
	/// @param[in] response サーブレットレスポンス
	/// @param[in] chain 次のフィルター処理
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		HttpServletResponse httpResponse = (HttpServletResponse) response;
		String fetchSite = httpRequest.getHeader("Sec-Fetch-Site");
		if (fetchSite != null && !fetchSite.isEmpty()) {
			if ("same-origin".equals(fetchSite) || "none".equals(fetchSite)) {
				chain.doFilter(request, response);
			} else {
				httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
			}
			return;
		}
		String origin = httpRequest.getHeader("Origin");
		String host = httpRequest.getHeader("Host");
		if (origin == null) {
			chain.doFilter(request, response);
			return;
		}
		if (sameHost(origin, host)) {
			chain.doFilter(request, response);
		} else {
			httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
		}
	}

	////////////////////////////////////////////////////////////////////////////////
	/// @brief Origin のホストと Host ヘッダーを比較する
	/// @param[in] origin Origin ヘッダー
	/// @param[in] host Host ヘッダー
	/// @return ホストが一致する場合は true
	private boolean sameHost(String origin, String host) {
		if (host == null || origin.equalsIgnoreCase("null")) return false;
		try {
			URI uri = new URI(origin);
			String authority = uri.getRawAuthority();
			return uri.isAbsolute() && uri.getHost() != null && authority != null
					&& authority.equalsIgnoreCase(host);
		} catch (URISyntaxException exception) {
			return false;
		}
	}
}
