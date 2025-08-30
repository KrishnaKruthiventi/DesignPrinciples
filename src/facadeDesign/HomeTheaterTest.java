package facadeDesign;

public class HomeTheaterTest {

	public static void main(String[] args) {
		
		DvdPlayer dvdPlayer = new DvdPlayer();
		Projector projector = new Projector();
		SoundSystem soundSystem = new SoundSystem();
		Lights lights = new Lights();
		
		HomeTheatreFacade homeTheater = new HomeTheatreFacade(dvdPlayer, projector, soundSystem, lights);
		
		homeTheater.watchMovie("The Matrix");
		System.out.println("\nMovie is over\n");
		homeTheater.endMovie();
	}

}
