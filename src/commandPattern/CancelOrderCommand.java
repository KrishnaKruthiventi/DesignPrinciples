package commandPattern;

public class CancelOrderCommand implements OrderCommand{
	
	private String orderId;
	
	public CancelOrderCommand(String orderId) {
		this.orderId = orderId;
	}
	
	@Override
	public void execute() {
		System.out.println("Cancelling order: " + orderId);
	}
}
