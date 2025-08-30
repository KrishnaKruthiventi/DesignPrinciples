package decoratorPattern;

public class TestCoffee {

	public static void main(String[] args) {
		
		Coffee coffee = new WhippedCreamDecorator(
				new SugarDecorator(
						new MilkDecorator(
								new SimpleCoffee())));
		
		System.out.println(coffee.getDescription() + " $" + coffee.getCost());

	}

}
