package edu.pitt.cs;

import java.util.HashMap;

class PlayerImpl implements Player {

	// TODO: Add more member variables and methods as needed.
	HashMap<Item, Boolean> map = new HashMap<>();
	
	static final String newline = System.lineSeparator(); // Platform independent newline ("\n" or "\r\n")

	public PlayerImpl() {
		map.put(Item.COFFEE, false);
		map.put(Item.CREAM, false);
		map.put(Item.SUGAR, false);
		map.put(Item.NONE, true);
	}
	
	public void addItem(Item item) {
		map.put(item, true);
		map.put(Item.NONE, false);
	}

	public boolean hasItem(Item item) {
		return map.get(item);
	}
	
	public String getInventoryString() {
		if(map.get(Item.NONE)){
			return "YOU HAVE NO COFFEE!" + newline + "YOU HAVE NO CREAM!" + newline + "YOU HAVE NO SUGAR!" + newline;
		} else{
			return String.format("%s%s%s", 
				(map.get(Item.COFFEE) ? "You have a cup of delicious coffee." : "YOU HAVE NO COFFEE!") + newline,
				(map.get(Item.CREAM) ? "You have some fresh cream." : "YOU HAVE NO CREAM!") + newline, 
				(map.get(Item.SUGAR) ? "You have some tasty sugar." : "YOU HAVE NO SUGAR!") + newline
			);
		}
	}
}