package model;

import java.util.ArrayList;

import javax.swing.JOptionPane;

import controller.LatexEditorController;
import model.strategies.StableVersionsStrategy;
import model.strategies.VersionsStrategy;
import model.strategies.VolatileVersionsStrategy;

public class VersionsManager {
	private static VersionsManager VERSIONSMANAGER_INSTANCE;
	private boolean enabled;
	private VersionsStrategy strategy;
	private LatexEditorController latexEditorController;

	
	private VersionsManager() {
		latexEditorController = LatexEditorController.getInstance();
	}
	
	public static VersionsManager getInstance() {
        if (VERSIONSMANAGER_INSTANCE == null) {
            VERSIONSMANAGER_INSTANCE = new VersionsManager();
        }
        return VERSIONSMANAGER_INSTANCE;
    }
	
	public void setStrategy(VersionsStrategy versionsStrategy) {
		this.strategy = versionsStrategy;
	}
	
	public VersionsStrategy getStrategy() {
		return strategy;
	}
	
	public boolean isEnabled() {
		return enabled;
	}
	
	public void enable() {
		enabled = true;
	}

	public void disable() {
		enabled = false;
	}
	
	
	public void setCurrentVersion(Document document) {
		latexEditorController.setCurrentDocument(document);
	}
	
	
	/** Switches versions on, kept the way the user chose. */
	public void enableStrategy() {
		changeStrategy();
		enable();
	}

	/** Moves the versions to where the user wants them: in memory ("volatile") or on disk ("stable"). */
	public void changeStrategy() {
		boolean isStableChosen = latexEditorController.getStrategy().equals("stable");
		if(isStableChosen == strategy instanceof StableVersionsStrategy) {
			return;
		}
		VersionsStrategy newStrategy = isStableChosen ? new StableVersionsStrategy() : new VolatileVersionsStrategy();
		newStrategy.setEntireHistory(strategy.getEntireHistory());
		strategy = newStrategy;
	}

	/** Another document starts without versions, or a rollback could bring back this one's text. */
	public void clearHistory() {
		if(strategy != null) {
			strategy.setEntireHistory(new ArrayList<Document>());
		}
	}
	
	public void  putVersion(Document document) {
		strategy.putVersion(document);
	}

	public void rollback() {
		if(isEnabled() == false) {
			JOptionPane.showMessageDialog(null, "Strategy is not enabled", "InfoBox", JOptionPane.INFORMATION_MESSAGE);
		}
		else {
			Document doc = strategy.getVersion();
			if(doc == null) {
				JOptionPane.showMessageDialog(null, "No version available", "InfoBox", JOptionPane.INFORMATION_MESSAGE);
			}
			else {
				strategy.removeVersion();
				latexEditorController.setCurrentDocument(doc);
			}
		}
		
	}
}
