import java.util.Scanner;

public class Character {
	
	int points;
	int health;
	int strength;
	int intelligence;
	Weapon weaponInHand;
	String name;
	Scanner scnr = new Scanner(System.in);
		
	public Character(String name) {
		points = 20;
		health = 1;
		strength = 1;
		intelligence = 1;
		this.name = name;
		weaponInHand = new Weapon("hand", 0);
	}
	
	public void addHealth(int added) {
		health = health + added;
	}
	
	public void addStrength(int added) {
		strength = strength + added;
	}
	
	public void addIntelligence(int added) {
		intelligence = intelligence + added;
	}
	
	public int getHealth() {
		return health;
	}
	
	public int getStrength() {
		return strength;
	}
	
	public int getIntelligence() {
		return intelligence;
	}
	
	public Weapon getWeapon() {
		return weaponInHand;
	}
	
	public void setWeapon(Weapon wep) {
		this.weaponInHand = wep;
	}
	
	public void setHealth(int health) {
		this.health = health;
	}
	
	public void setIntelligence(int intelligence) {
		this.intelligence = intelligence;
	}
	
	public int getDamage() {
		return strength + weaponInHand.getDamage();
	}
	
	public void chooseHealth() {
		System.out.println("How much do you want to add to health?");
		System.out.print("Health: ");
		int healthchosen = scnr.nextInt();
		if (healthchosen > points || healthchosen < 0) {
			System.out.println("You don't have enough points for that, try again!");
			System.out.println();
			chooseHealth();
		}
		else {
			health = health + healthchosen;
			points = points - healthchosen;
			System.out.println("Health chosen: " + health);
		}
	}
	
	public void chooseStrength() {
		System.out.println("How much do you want to add to strength?");
		System.out.print("Strength: ");
		int strengthchosen = scnr.nextInt();
		if (strengthchosen > points || strengthchosen < 0) {
			System.out.println("You don't have enough points for that, try again!");
			System.out.println();
			chooseStrength();
		}
		else {
			strength = strength + strengthchosen;
			points = points - strengthchosen;
			System.out.println("Strength chosen: " + strength);
		}
	}
	
	public void chooseIntelligence() {
		System.out.println("How much do you want to add to intelligence?");
		System.out.print("Intelligence: ");
		int intelligencechosen = scnr.nextInt();
		if (intelligencechosen > points || intelligencechosen < 0) {
			System.out.println("You don't have enough points for that, try again!");
			System.out.println();
			chooseIntelligence();
		}
		else {
			intelligence = intelligence + intelligencechosen;
			points = points - intelligencechosen;
			System.out.println("Intelligence chosen: " + intelligence);
		}
	}
	
}
