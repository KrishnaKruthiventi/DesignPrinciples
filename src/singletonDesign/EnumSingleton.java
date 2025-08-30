package singletonDesign;

public enum EnumSingleton {
	INSTANCE;
	
	private EnumSingleton() {
		System.out.println("EnumSingleton instance created");
	}
	
	public void showMessage() {
		System.out.println("Hello from EnumSingleton!");
	}
	
	public static void main(String[] args) {
		EnumSingleton singleton = EnumSingleton.INSTANCE;
		singleton.showMessage();
		
		EnumSingleton anotherSingleton = EnumSingleton.INSTANCE;
		singleton.showMessage();
		
		System.out.println("Same instance? " + (singleton == anotherSingleton));
	}
}
