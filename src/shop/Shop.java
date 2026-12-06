package shop;

import java.util.ArrayList;
import tamagotchi.Pet;//needed for happiness 

/**
 * Represents the shop where the tamogotchi can purchase items 
 * Manages inventory availability with pets money for purchases
 * @author Jacqueline Padilla-Oliver 
 */
public class Shop {
	
	/**
	 * list of available purchases in shop
	 */
	private ArrayList<Item> inventory;//shop stores item object in an array list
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
	 * add school earnings to shop 
	 * @param amount
	 */
	public void addMoney(int amount) {
		money += amount;
	}
	
	public void subtractMoney(int amount) {
		if (money >= amount) {
			money -= amount;
		}
	}
	
	
	/**
	 * Purchases are successful if there is money availability in which its deducted from total.
	 * 
	 * 
	 * @param item the item being purchased 
	 * @return true if successful and false if not enough money 
	 */
	public boolean buyItem(Item item, Pet pet) {//,Pet pet(so that pet receives happiness)
		if (inventory.contains(item) && money >= item.getPrice()) {//checks affordability & check if item belongs to shop inventory before purchase
			money -= item.getPrice();//deducts price
			pet.setHappiness(pet.getHappiness() + item.getHappiness());
			// inventory.remove(item); (Ayana), I commented this out because there should be infinite of every item so we don't need to remove it	
			
			return true;
		}
		return false;
	}



	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
