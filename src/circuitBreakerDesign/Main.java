package circuitBreakerDesign;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		CircuitBreaker breaker = new CircuitBreaker(3, 5000);
		
		for(int i = 1; i <= 10; i++) {
			Thread.sleep(1000);
			System.out.println("Attempt no: " + i);
			if(!breaker.allowRequest()) {
				System.out.println("Request blocked (Circuit OPEN)");
				continue;
			}
			
			try {
				boolean success = callExternalService();
				if(success) {
					breaker.recordSuccess();
					System.out.println("Request succedded");
				} else {
					breaker.recordFailure();
					System.out.println("Request failed");
				}
			} catch(Exception e) {
				breaker.recordFailure();
				System.out.println("Request failed with exception");
			}
		}
	}

	private static boolean callExternalService() {
		return Math.random() > 0.4; 
	}

}
