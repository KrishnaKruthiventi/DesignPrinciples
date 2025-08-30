package factoryDesign;

public class PaymentFactory {
	
	public Payment createPayment(String type) {
		return switch(type.toLowerCase()) {
			case "creditcard" -> new CreditCardPayment();
			case "paypal" -> new PayPalPayment();
			case "crypto" -> new CryptoPayment();
			default -> throw new IllegalArgumentException("Unknown payment type");
		};
	}
}
