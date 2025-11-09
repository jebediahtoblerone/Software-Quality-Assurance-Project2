package edu.pitt.cs;

import java.util.ArrayList;

public class CoffeeMakerQuestImpl implements CoffeeMakerQuest {

	static final String newline = System.lineSeparator(); // Platform independent newline ("\n" or "\r\n")

	private Room currentRoom;
	private Player player;
	private ArrayList<Room> rooms;

	private boolean gameOver;

	/**
	 * Constructor. Rooms are laid out from south to north, such that the
	 * first room in rooms becomes the southernmost room and the last room becomes
	 * the northernmost room. Initially, the player is at the southernmost room.
	 * 
	 * @param player Player for this game
	 * @param rooms  List of rooms in this game
	 */
	CoffeeMakerQuestImpl(Player player, ArrayList<Room> rooms) {
		this.player = player;
		this.rooms = rooms;
		currentRoom = rooms.get(0);
	}

	/**
	 * Whether the game is over. The game ends when the player drinks the coffee.
	 * 
	 * @return true if the game is over, false otherwise
	 */
	public boolean isGameOver() {
		// TODO: Fill in
		return gameOver;

	}

	/**
	 * The method returns success if and only if: 1) Th southernmost room has a
	 * north door only, 2) The northernmost room has a south door only, and 3) The
	 * rooms in the middle have both north and south doors. If there is only one
	 * room, there should be no doors.
	 * 
	 * @return true if check successful, false otherwise
	 */
	public boolean areDoorsPlacedCorrectly() {
		if (rooms.size() == 1 && (rooms.get(0).getNorthDoor() != null || rooms.get(0).getSouthDoor() != null)) {
			return false;
		}

		if (rooms.get(0).getSouthDoor() == null &&
				rooms.get(0).getNorthDoor() != null &&
				rooms.get(rooms.size() - 1).getNorthDoor() == null &&
				rooms.get(rooms.size() - 1).getSouthDoor() != null) {
			for (int i = 1; i < rooms.size() - 2; i++) {
				if (rooms.get(i).getSouthDoor() == null || rooms.get(i).getNorthDoor() == null) {
					return false;
				}
			}

			return true;
		}

		return false;
	}

	/**
	 * Checks whether each room has a unique adjective and furnishing.
	 * 
	 * @return true if check successful, false otherwise
	 */

	public boolean areRoomsUnique() {
		for (Room room : rooms) {
			String adj = room.getAdjective();
			String furnishing = room.getFurnishing();

			for (Room otherRoom : rooms) {
				if (otherRoom.equals(room))
					continue;
				if (adj.equals(otherRoom.getAdjective()) || furnishing.equals(otherRoom.getFurnishing())) {
					return false;
				}
			}
		}

		return true;
	}

	/**
	 * Returns the room the player is currently in. If location of player has not
	 * yet been initialized with setCurrentRoom, returns null.
	 * 
	 * @return room player is in, or null if not yet initialized
	 */
	public Room getCurrentRoom() {
		return currentRoom;
	}

	/**
	 * Set the current location of the player. If room does not exist in the game,
	 * then the location of the player does not change and false is returned.
	 * 
	 * @param room the room to set as the player location
	 * @return true if successful, false otherwise
	 */
	public boolean setCurrentRoom(Room room) {
		if (!rooms.contains(room)) {
			return false;
		}

		currentRoom = room;
		return true;
	}

	/**
	 * Get the instructions string command prompt. It returns the following prompt:
	 * " INSTRUCTIONS (N,S,L,I,D,H) > ".
	 * 
	 * @return comamnd prompt string
	 */
	public String getInstructionsString() {
		// TODO: Fill in
		return " INSTRUCTIONS (N,S,L,I,D,H) > ";
	}

	/**
	 * A helper method for the "H" command. It returns the following help string:
	 * "N - Go north" + newline + "S - Go south" + newline + "L - Look and collect
	 * any items in the room" + newline +
	 * "I - Show inventory of items collected" + newline + "D - Drink coffee made
	 * from items in inventory" + newline.
	 * 
	 * @return help string
	 */
	private String getHelpString() {
		return "N - Go north" + newline + "S - Go south"
				+ newline + "L - Look and collect any items in the room"
				+ newline + "I - Show inventory of items collected" +
				newline + "D - Drink coffee made from items in inventory" + newline;
	}

	/**
	 * Processes the user command given in String cmd and returns the response
	 * string. For the list of commands, please try giving the "H" command in the
	 * solution jar. Make sure you use Player.getInventoryString() whenever you need
	 * to display the inventory.
	 * 
	 * @param cmd the user command
	 * @return response string for the command
	 */
	public String processCommand(String cmd) {
		// TODO: Fill in

		cmd = cmd.trim().toUpperCase();

		switch (cmd) {
			case "N":
				if (currentRoom.getNorthDoor() != null) {
					int index = rooms.indexOf(currentRoom);
					if (index < rooms.size() - 1) {
						currentRoom = rooms.get(index + 1);
						return "";
					}
				}
				return "A door in that direction does not exist." + newline;

			case "S":
				if (currentRoom.getSouthDoor() != null) {
					int index = rooms.indexOf(currentRoom);
					if (index > 0) {
						currentRoom = rooms.get(index - 1);
						return "You moved south into " + currentRoom.getAdjective() + " room."+newline;
					}
				}
				return "A door in that direction does not exist." + newline;

			case "L":
				if (currentRoom.getItem() != Item.NONE) {

					player.addItem(currentRoom.getItem());
					Item item = currentRoom.getItem();
					String itemDescription = "";
					if (item == Item.CREAM) {
						itemDescription = "creamy";
					} else if (item == Item.COFFEE) {
						itemDescription = "caffeinated";
					} else if (item == Item.SUGAR) {
						itemDescription = "sweet";
					}

					return "There might be something here..." + newline + "You found some " + itemDescription + " "
							+ currentRoom.getItem().toString().toLowerCase() + "!" + newline;
				}
				return "You don't see anything out of the ordinary."+ newline;

			case "I":
				return player.getInventoryString();

			case "D":

				if (player.hasItem(Item.COFFEE) && player.hasItem(Item.CREAM) && player.hasItem(Item.SUGAR)) {// has all
					gameOver = true;
					return player.getInventoryString() + newline + "You drink the beverage and are ready to study!"
							+ newline + //
							"You win!" + newline + //
							"";
				} else if (!player.hasItem(Item.COFFEE) && !player.hasItem(Item.CREAM) && !player.hasItem(Item.SUGAR)) { // does
																															// not
																															// have
																															// anything
					gameOver = true;
					return player.getInventoryString() + newline
							+ "You drink thin air and can only dream of coffee. You cannot study." + newline
							+ "You lose!" + newline; // THIS SHIT IS WRONG

				} else {// has other
					gameOver = true;
					return player.getInventoryString() + newline
							+ "You refuse to drink this half-made sludge. You cannot study." + newline + "You lose!"
							+ newline;

				}

			case "H":
				return getHelpString();

			default:
				return "What?"+newline;
		}
	}

}
