package shop;

import java.util.ArrayList;

/**
 * Represents the shop where the tamogotchi can purchase items 
 * Manages inventory availability with pets money for purchases
 * @author Jacqueline Padilla-Oliver 
 */
public class Shop {
	
	/**
	 * list of available purchases in shop
	 */
	private ArrayList<Item> inventory;
	private int money;//money currently available 
	
	/**
	 * creates shop with inventory of items and starting money 
	 * @param inventory list of items available
	 * @param money the starting amount 
	 */
	public Shop(ArrayList<Item> inventory, int money) {
		this.inventory = inventory;
		this.money = money;
	}
	
	/**
	 * return current money availability 
	 * @return  available money 
	 */
	public int getMoney() {
		return money;
	}
	/**
	 * The list of items available in shop
	 * @return shops inventory 
	 */
	public ArrayList<Item> getInventory(){
		return inventory;
	}
	/**
	 * Purchases are successful if there is money availability in which its deducted from total.
	 * 
	 * 
	 * @param item the item being purchased 
	 * @return true if successful and false if not enough money 
	 */
	public boolean buyItem(Item item) {
		if (money >= item.getPrice()) {
			money -= item.getPrice();
			return true;
		}
		return false;
	}


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
