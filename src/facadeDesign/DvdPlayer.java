package facadeDesign;

public class DvdPlayer {
	
	public void on() {
		System.out.println("DVD player is on");
	}
	
	public void play(String movie) {
		System.out.println("Playing movie: " + movie);
	}
	
	public void off() {
		System.out.println("DVD player is off");
	}
}
