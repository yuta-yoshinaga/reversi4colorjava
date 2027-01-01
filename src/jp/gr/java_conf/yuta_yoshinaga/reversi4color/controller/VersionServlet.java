package jp.gr.java_conf.yuta_yoshinaga.reversi4color.controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** Reports the source revision of this deployment. */
@WebServlet("/version")
public class VersionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;			//!< シリアルバージョン

	/**
	 * Writes the revision that Render sets, without creating a session.
	 * @param request HTTP request
	 * @param response HTTP response
	 * @throws IOException if the response cannot be written
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		writeVersion(response, System.getenv("RENDER_GIT_COMMIT"));
	}

	/**
	 * Writes a revision as plain text.
	 * @param response HTTP response
	 * @param value revision, or null when unset
	 * @throws IOException if the response cannot be written
	 */
	public static void writeVersion(HttpServletResponse response, String value) throws IOException {
		response.setContentType("text/plain; charset=utf-8");
		response.setHeader("Cache-Control", "no-store");
		response.getWriter().append(formatVersion(value)).append('\n');
	}

	/**
	 * Replaces a missing revision.
	 * @param version revision, or null when unset
	 * @return the revision, or unknown
	 */
	public static String formatVersion(String version) {
		return version == null || version.isEmpty() ? "unknown" : version;
	}
}
