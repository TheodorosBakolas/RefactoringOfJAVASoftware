package controller.commands;

public class CommandFactory {
	
	/** The types are the values in resources/properties/commands.properties. */
	public Command createCommand(String type) {
		switch (type) {
			case "addLatex": return new AddLatexCommand();
			case "changeVersionsStrategy": return new ChangeVersionsStrategyCommand();
			case "create": return new CreateCommand();
			case "disableVersionsManagement": return new DisableVersionsManagementCommand();
			case "edit": return new EditCommand();
			case "enableVersionsManagement": return new EnableVersionsManagementCommand();
			case "load": return new LoadCommand();
			case "rollbackToPreviousVersion": return new RollbackToPreviousVersionCommand();
			case "save": return new SaveCommand();
			default: throw new IllegalArgumentException("There is no command "+type);
		}
	}
}
