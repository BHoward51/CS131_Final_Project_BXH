
public class Enemy {
	
	int health;
	int strength;
	Weapon wep;
	
	public Enemy(int health, int strength, Weapon wep) {
		this.health = health;
		this.strength = strength;
		this.wep = wep;
	}
	
	public int getDamage() {
		return strength + wep.getDamage();
	}
	
	public int getHealth() {
		return health;
	}
	
	public void setHealth(int health) {
		this.health = health;
	}
}
