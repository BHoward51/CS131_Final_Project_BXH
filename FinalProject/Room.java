
public class Room<E> {
	
	String name;
	E objectInRoom;
	int intelligenceNeeded;
	
	public Room(String name, E objectInRoom, int intelligenceNeeded) {
		this.name = name;
		this.objectInRoom = objectInRoom;
		this.intelligenceNeeded = intelligenceNeeded;
	}
	
	public String getName() {
		return name;
	}
	
	public E getObjectInRoom() {
		return objectInRoom;
	}
	
	public int getIntelligenceNeeded() {
		return intelligenceNeeded;
	}
	
	
}
