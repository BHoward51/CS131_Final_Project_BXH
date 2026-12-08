
public class Food extends Item {
	
	int health;
	
	public Food(String itemName, int health) {
		this.itemName = itemName;
		this.health = health;
	}
	
	@Override
	public String getName() {
		return itemName;
	}
	
	public int getHealth() {
		return health;
	}
}
