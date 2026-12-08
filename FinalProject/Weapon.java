
public class Weapon extends Item{
	
	int damage;
	
	public Weapon(String itemName, int damage) {
		this.itemName = itemName;
		this.damage = damage;
	}
	
	@Override
	public String getName() {
		return itemName;
	}
	
	public int getDamage() {
		return damage;
	}
}