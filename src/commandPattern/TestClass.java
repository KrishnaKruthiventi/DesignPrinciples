package commandPattern;


public class TestClass {

	public static void main(String[] args) {
		
		PlaceOrderCommand order1 = new PlaceOrderCommand.Builder("Ord1", "Pro1")
				.build();
		
		PlaceOrderCommand order2 = new PlaceOrderCommand.Builder("Ord2", "Pro2")
				.quantity(2)
				.build();
		
		PlaceOrderCommand order3 = new PlaceOrderCommand.Builder("Ord3", "Pro3")
				.quantity(5)
				.giftWrap(true)
				.build();
		
		CommandInvoker command = new CommandInvoker();
		command.executeCommand(order1);
		command.executeCommand(order2);
		command.executeCommand(order3);
		
		CancelOrderCommand cancelOrder1 = new CancelOrderCommand("Ord1");
		command.executeCommand(cancelOrder1);
		
		order1 = new PlaceOrderCommand.Builder("Ord1", "Pro1")
				.quantity(3)
				.giftWrap(true)
				.build();
		
		ReturnOrderCommand returnOrder1 = new ReturnOrderCommand("Ord2");
		command.executeCommand(returnOrder1);

	}

}
