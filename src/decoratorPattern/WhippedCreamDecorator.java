package decoratorPattern;

public class WhippedCreamDecorator extends CoffeeDecorator{

	public WhippedCreamDecorator(Coffee coffee) {
		super(coffee);
	}
	
	public String getDescription() {
		return decoratedCoffee.getDescription() + ", Whipped Cream";
	}
	
	public double getCost() {
		return decoratedCoffee.getCost() + 0.7;
	}

}
