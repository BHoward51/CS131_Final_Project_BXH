import java.util.Random;
import java.util.Scanner;

public class World {
	
	Character player;
	Room<?> currentRoom;
	Room<?>[] rooms = new Room[100];
	Scanner scnr;
	
	public World(Character player, Scanner scnr) {
		this.scnr = scnr;
		this.player = player;
		Random rand = new Random();
		for (int i = 0; i < 100; i++) {
			if ((i+1) % 10 == 0) {
				Weapon wep = new Weapon("sword" , rand.nextInt(10));
				Enemy enemy = new Enemy(rand.nextInt(20) + 1, rand.nextInt(20), wep);
				rooms[i] = new Room<>("Guards room" , enemy, 0);
			}
			else {
				int j = rand.nextInt(3);
				if (j == 0) {
					Weapon wep = new Weapon("sword" , rand.nextInt(10));
					rooms[i] = new Room<>("Armory", wep , rand.nextInt(10));
				}
				else if (j == 1) {
					Book book = new Book("book", rand.nextInt(10));
					rooms[i] = new Room<>("Library", book , 0);
				}
				else {
					Food food = new Food("Cereal", rand.nextInt(10));
					rooms[i] = new Room<>("Kitchen", food , rand.nextInt(10));
				}
			}
		}
		currentRoom = rooms[0];
	}
	
	public void enterGame() {
		System.out.println("You wake up in a random room, you dont know where you are.");
		gameLoop();
	}
	
	public void gameLoop() {
		for (int i = 0; i < 99; i++) {
			System.out.println("Entered room: " + i);
			System.out.print("You seem to be in some type of " + currentRoom.getName() + "\n");
			if (currentRoom.getName().equals("Guards room")) {
				System.out.println("Oh no! theres an enemy!");
				System.out.println("Are you ready to fight?");
				scnr.next();
				System.out.println("You both strike each other.");
				fighting();
			}
			else if (currentRoom.getName().equals("Kitchen")){
				System.out.println("Would you like to look around? Y or N");
				String answer = scnr.next();
				if (answer.equals("y") || answer.equals("Y")) {
					if (currentRoom.getIntelligenceNeeded() > player.intelligence) {
						System.out.println("Unfortunately you did not find anything");
					}
					else {
						System.out.println("Wow! You found a " + ((Food) currentRoom.getObjectInRoom()).getName());
						player.addHealth(((Food) currentRoom.getObjectInRoom()).getHealth());
						System.out.println(((Food) currentRoom.getObjectInRoom()).getHealth() + " health was added, you now have " + player.getHealth() + " health!");
					}
				}
			}
			else if (currentRoom.getName().equals("Armory")){
				System.out.println("Would you like to look around? Y or N");
				String answer = scnr.next();
				if (answer.equals("y") || answer.equals("Y")) {
					if (currentRoom.getIntelligenceNeeded() > player.intelligence) {
						System.out.println("Unfortunately you did not find anything");
					}
					else {
						System.out.println("Wow! You found a " + ((Weapon) currentRoom.getObjectInRoom()).getName());
						if (player.getWeapon().getDamage() < ((Weapon) currentRoom.getObjectInRoom()).getDamage()) {
							player.setWeapon((Weapon) currentRoom.getObjectInRoom());
							System.out.println("A new weapon has been obtained! Your new weapon does " + player.getWeapon().getDamage() + " damage!");
						}
						else {
							System.out.println("Sadly, the weapon is old and breaking apart");
						}
					}
				}
			}
			else if (currentRoom.getName().equals("Library")){
				System.out.println("Would you like to look around? Y or N");
				String answer = scnr.next();
				if (answer.equals("y") || answer.equals("Y")) {
					if (currentRoom.getIntelligenceNeeded() > player.intelligence) {
						System.out.println("Unfortunately you did not find anything");
					}
					else {
						System.out.println("Wow! You found a " + ((Book) currentRoom.getObjectInRoom()).getName());
						player.addIntelligence(((Book) currentRoom.getObjectInRoom()).getIntelligence());
						System.out.println(((Book) currentRoom.getObjectInRoom()).getIntelligence() + " intelligence was added, you now have " + player.getIntelligence() + " intelligence!");
					}
				}
			}
			System.out.println("Entering the next room.....");
			currentRoom = rooms[i + 1];
		}
		
		System.out.println("You are now entering the final room...");
		if (currentRoom.getName().equals("Guards room")) {
			System.out.println("Its the final boss....!");
			System.out.println("Do you think you have what it takes?");
			scnr.next();
			System.out.println("You both strike each other.");
			fighting();
			System.out.println("You've done it! You win! Congratulations!");
		}
		
	}
	
	public void fighting() {
		player.setIntelligence(player.getIntelligence() - 2);
		player.setHealth(player.getHealth() - ((Enemy) currentRoom.getObjectInRoom()).getDamage());
		if (player.getHealth() < 1) {
			System.out.println("Game Over! You lose....");
			System.exit(0);
		}
		((Enemy) currentRoom.getObjectInRoom()).setHealth(((Enemy) currentRoom.getObjectInRoom()).getHealth() - player.getDamage());
		if (((Enemy) currentRoom.getObjectInRoom()).getHealth() < 1) {
			System.out.println("You defeated the enemy!");
		}
		else {
			fighting();
		}
	}
	
	
}
