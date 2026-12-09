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

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import jakarta.servlet.http.Part;

/**
 * Thin wrapper around a Servlet API multipart {@link Part}, offering the subset
 * of the former Commons FileUpload <code>FileItem</code> API that JAMWiki uses.
 */
public class UploadedItem {

	private final Part part;

	UploadedItem(Part part) {
		this.part = part;
	}

	/** Return <code>true</code> if this item is a simple form field rather than a file. */
	public boolean isFormField() {
		return (this.part.getSubmittedFileName() == null);
	}

	/** Return the name of the form field. */
	public String getFieldName() {
		return this.part.getName();
	}

	/** Return the file name provided by the client, or <code>null</code> for form fields. */
	public String getName() {
		return this.part.getSubmittedFileName();
	}

	/** Return the size of the item in bytes. */
	public long getSize() {
		return this.part.getSize();
	}

	/** Return the content type provided by the client. */
	public String getContentType() {
		return this.part.getContentType();
	}

	/** Return the item contents as a string using the specified encoding. */
	public String getString(String encoding) throws IOException {
		return new String(this.get(), Charset.forName(encoding));
	}

	/** Return the item contents as a byte array. */
	public byte[] get() throws IOException {
		try (InputStream in = this.part.getInputStream(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			in.transferTo(out);
			return out.toByteArray();
		}
	}

	/** Write the item contents to the specified file. */
	public void write(File file) throws IOException {
		try (InputStream in = this.part.getInputStream()) {
			Files.copy(in, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
		}
	}
}
