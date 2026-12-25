package model.strategies;

import java.util.ArrayList;
import java.util.List;
import input.ResourcesLoader;
import model.Document;

public class StableVersionsStrategy implements VersionsStrategy{
	
	private String versionID = "";
	private ResourcesLoader resourcesLoader = ResourcesLoader.getInstance();
	
	@Override
	public void putVersion(Document document) {
		String filename = document.getVersionID() + ".tex";
		document.save(filename);
		versionID = document.getVersionID();
		
	}

	@Override
	public Document getVersion() {
		if(versionID.equals(""))
			return null;
		
		String fileContents = resourcesLoader.getFileInString(versionID + ".tex");
		
		return new Document(null, null, null, versionID, fileContents);
	}

	@Override
	public void setEntireHistory(List<Document> documents) {
		for(int i = 0; i < documents.size(); i++) {
			Document doc = documents.get(i);
			doc.save(doc.getVersionID() +".tex");
		}
		if(documents.size() > 0)
			versionID = documents.get(documents.size()-1).getVersionID();
		else
			versionID = "";
	}

	@Override
	public List<Document> getEntireHistory() {
		List<Document> documents = new ArrayList<Document>();
		if(versionID.equals(""))
			return documents;
		int n = Integer.parseInt(versionID);
		for(int i = 0; i <= n; i++) {

			String fileContents = resourcesLoader.getFileInString(i + ".tex");	

			documents.add(new Document(null, null, null, i + "", fileContents));
		}
		return documents;
	}

	@Override
	public void removeVersion() {
		int n = Integer.parseInt(versionID);
		if(n == 0)
			versionID = "";
		else
			versionID = (n-1) + "";
		
	}
}
