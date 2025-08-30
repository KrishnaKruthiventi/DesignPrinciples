package singletonDesign;

public class SingletonDemo {

	public static void main(String[] args) {
		
		System.out.println("===Singleton Pattern Demo===");
		
		BasicSingleton basic1 = BasicSingleton.getInstance();
		BasicSingleton basic2 = BasicSingleton.getInstance();
		System.out.println("BasicSingleton same instance? " + (basic1 == basic2));
		
		ThreadSafeSingleton threadSafe1 = ThreadSafeSingleton.getInstance();
		ThreadSafeSingleton threadSafe2 = ThreadSafeSingleton.getInstance();
		System.out.println("ThreadSafeSingleton same instance? " + (threadSafe1 == threadSafe2));
		
		EagerSingleton eager1 = EagerSingleton.getInstance();
		EagerSingleton eager2 = EagerSingleton.getInstance();
		System.out.println("EagerSingleton same instance? " + (eager1 == eager2));
		
		EnumSingleton enum1 = EnumSingleton.INSTANCE;
		EnumSingleton enum2 = EnumSingleton.INSTANCE;
		System.out.println("EnumSingleton same instance? " + (enum1 == enum2));
	}

}
