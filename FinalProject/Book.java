
public class Book extends Item{
	
	int intelligence;
	
	public Book(String itemName, int intelligence) {
		this.itemName = itemName;
		this.intelligence = intelligence;
	}
	
	@Override
	public String getName() {
		return itemName;
	}
	
	public int getIntelligence() {
		return intelligence;
	}
}
