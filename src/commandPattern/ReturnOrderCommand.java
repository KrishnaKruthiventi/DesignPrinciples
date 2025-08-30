package commandPattern;

public class ReturnOrderCommand implements OrderCommand{
	
	private String orderId; 
	
	public ReturnOrderCommand(String orderId) {
		this.orderId = orderId;
	}
	
	@Override
	public void execute() {
		System.out.println("Returning order: " + orderId);
	}

}
