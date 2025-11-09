package edu.pitt.cs;

public class RoomImpl implements Room {

	private String furnishing;
	private String adjective;
	private Item item;
	private String northDoor;
	private String southDoor;
	
	static final String newline = System.lineSeparator(); // Platform independent newline ("\n" or "\r\n")

	/**
	 * Constructor. The northDoor or the southDoor can be null if there no doors leading north or south.
	 * 
	 * @param furnishing Furnishing in the room
	 * @param adjective Adjective describing the room
	 * @param item Item present in the room
	 * @param northDoor Description of north door (null if there is no north door)
	 * @param southDoor Description of south door (null if there is no south door)
	 */
	public RoomImpl(String furnishing, String adjective, Item item, String northDoor, String southDoor) {
		this.furnishing = furnishing;
		this.adjective = adjective;
		this.item = item;
		this.northDoor = northDoor;
		this.southDoor = southDoor;
	}
	
	public String getFurnishing() {
		return furnishing;
	}

	public String getAdjective() {
		return adjective;
	}

	public Item getItem() {
		return item;
	}

	public String getNorthDoor() {
		return northDoor;
	}

	public String getSouthDoor() {
		return southDoor;
	}
	
	public String getDescription() {
		String newString = "";
		newString += String.format("You see a %s room.%s", adjective, newline);
		newString += String.format("It has a %s.%s", furnishing, newline);
		newString += String.format("%s", (northDoor != null ? "A " + northDoor + " door leads North." + newline: ""));
		newString += String.format("%s", (southDoor != null ? "A " + southDoor + " door leads South." + newline: ""));
		return newString;
	}
}
