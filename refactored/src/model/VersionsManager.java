package model;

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
	
	
	public void enableStrategy() {
		// TODO Auto-generated method stub
		String strategyType = latexEditorController.getStrategy();
		if(strategyType.equals("volatile") && strategy instanceof VolatileVersionsStrategy) {
			enable();
		}
		else if(strategyType.equals("stable") && strategy instanceof VolatileVersionsStrategy) {
			//allagh apo to ena sto allo
			VersionsStrategy newStrategy = new StableVersionsStrategy();
			newStrategy.setEntireHistory(strategy.getEntireHistory());
			strategy = newStrategy;
			enable();
		}
		else if(strategyType.equals("volatile") && strategy instanceof StableVersionsStrategy) {
			VersionsStrategy newStrategy = new VolatileVersionsStrategy();
			newStrategy.setEntireHistory(strategy.getEntireHistory());
			strategy = newStrategy;
			enable();
		}
		else if(strategyType.equals("stable") && strategy instanceof StableVersionsStrategy) {
			enable();
		}
	}

	public void changeStrategy() {
		// TODO Auto-generated method stub
		String strategyType = latexEditorController.getStrategy();
		if(strategyType.equals("stable") && strategy instanceof VolatileVersionsStrategy) {
			VersionsStrategy newStrategy = new StableVersionsStrategy();
			newStrategy.setEntireHistory(strategy.getEntireHistory());
			strategy = newStrategy;
			enable();
		}
		else if(strategyType.equals("volatile") && strategy instanceof StableVersionsStrategy) {
			VersionsStrategy newStrategy = new VolatileVersionsStrategy();
			newStrategy.setEntireHistory(strategy.getEntireHistory());
			strategy = newStrategy;
			enable();
		}
	}

	public void  putVersion(Document document) {
		// TODO Auto-generated method stub
		strategy.putVersion(document);
	}

	public void rollback() {
		// TODO Auto-generated method stub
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
