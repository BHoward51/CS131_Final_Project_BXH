import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		System.out.print("Hello! Welcome to 100 rooms! When asked, answer Y (for yes) or N (for no). \nPlease enter your first name: ");
		Character player = new Character(scnr.next());
		System.out.println("Name chosen: " + player.name);
		
		System.out.println();
		System.out.println("You have 20 skill points in total to give to health, strength, or intelligence");
		System.out.println("Each skill starts at 1 point");
		player.chooseHealth();
		System.out.println("Skill points left: " + player.points);
		System.out.println();
		player.chooseStrength();
		System.out.println("Skill points left: " + player.points);
		System.out.println();
		player.chooseIntelligence();
		System.out.println("Skill points you left behind: " + player.points);
		
		System.out.println();
		System.out.println("Entering the game....");
		World game = new World(player, scnr);
		game.enterGame();
	}

}
