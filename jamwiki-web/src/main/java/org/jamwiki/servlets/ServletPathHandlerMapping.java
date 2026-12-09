/**
 * Licensed under the GNU LESSER GENERAL PUBLIC LICENSE, version 2.1, dated February 1999.
 *
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the latest version of the GNU Lesser General
 * Public License as published by the Free Software Foundation;
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program (LICENSE.txt); if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place - Suite 330, Boston, MA  02111-1307, USA.
 */
package org.jamwiki.servlets;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.servlet.handler.SimpleUrlHandlerMapping;

/**
 * URL handler mapping that only applies to requests for a specific servlet
 * path (or to all requests except a specific servlet path).
 *
 * Spring 6+ matches handler patterns against the path within the servlet
 * mapping, so "/en/Special:Edit" and "/uploads/Special:Edit" both become
 * "/Special:Edit".  This mapping restores the distinction between the wiki
 * servlet mappings (/en/*) and the upload servlet mapping (/uploads/*).
 */
public class ServletPathHandlerMapping extends SimpleUrlHandlerMapping {

	private String includeServletPath;
	private String excludeServletPath;

	/**
	 * Only handle requests whose servlet path equals this value (for example "/uploads").
	 */
	public void setIncludeServletPath(String includeServletPath) {
		this.includeServletPath = includeServletPath;
	}

	/**
	 * Do not handle requests whose servlet path equals this value (for example "/uploads").
	 */
	public void setExcludeServletPath(String excludeServletPath) {
		this.excludeServletPath = excludeServletPath;
	}

	@Override
	protected Object getHandlerInternal(HttpServletRequest request) throws Exception {
		String servletPath = request.getServletPath();
		if (this.includeServletPath != null && !this.includeServletPath.equals(servletPath)) {
			return null;
		}
		if (this.excludeServletPath != null && this.excludeServletPath.equals(servletPath)) {
			return null;
		}
		return super.getHandlerInternal(request);
	}
}
