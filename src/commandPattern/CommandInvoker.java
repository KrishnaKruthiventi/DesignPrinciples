package commandPattern;

public class CommandInvoker {
	
	public void executeCommand(OrderCommand command) {
		command.execute();
	}
}
