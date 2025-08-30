package commandPattern;

public class PlaceOrderCommand implements OrderCommand{
	private String orderId;
	private String productId;
	private int quantity;
	private boolean giftWrap;
	
	private PlaceOrderCommand(Builder builder) {
		this.orderId = builder.orderId;
		this.productId = builder.productId;
		this.quantity = builder.quantity;
		this.giftWrap = builder.giftWrap;
	}
	
	@Override
	public void execute() {
		System.out.println("Placing order for product with OrderId: " + orderId + " and productId " + productId + " with quantity: " + quantity + " and giftWrap: " + giftWrap);
	}
	
	public static class Builder{
		private String orderId;
		private String productId;
		private int quantity;
		private boolean giftWrap;
		
		public Builder(String orderId, String productId) {
			this.orderId = orderId;
			this.productId = productId;
		}
		
		public Builder quantity(int quantity) {
			this.quantity = quantity;
			return this;
		}
		
		public Builder giftWrap(boolean giftWrap) {
			this.giftWrap = giftWrap;
			return this;
		}
		
		public PlaceOrderCommand build() {
			PlaceOrderCommand placeOrder = new PlaceOrderCommand(this);
			return placeOrder;
		}
		
	}

}
