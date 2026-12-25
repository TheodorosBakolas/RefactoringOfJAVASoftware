package model;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

import javax.swing.JOptionPane;

public class Document {
	private String author;
	private String date;
	private String copyright;
	private String versionID = "0";
	private String contents;
	private String contentsHTML;
	
	public Document(String author, String date, String copyright, String versionID, String contents) {
		this.author = author;
		this.date = date;
		this.copyright = copyright;
		this.versionID = versionID;
		this.contents = contents;
	}
	
	
	public Document() {
		this.contents = "";
	}


	public String getContents() {
		return contents;
	}


	public void setContents(String contents) {
		this.contents = contents;
	}

	
	public void setContentsHTML(String contentsHTML) {
		this.contentsHTML = contentsHTML;
	}

	public void save(String filename) {
		try (Writer writer = new OutputStreamWriter(new FileOutputStream(filename), StandardCharsets.UTF_8)) {
			writer.write(contents);
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Could not save "+filename+": "+e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public Document clone() {
		return new Document(author, date, copyright, versionID, contents);
	}

	public void changeVersion() {
		int n = Integer.parseInt(versionID);
		versionID = (n + 1) + "";
	}


	public String getVersionID() {
		return versionID;
	}
	
}
