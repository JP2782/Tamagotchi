package shop;

import java.util.ArrayList;

/**
 * Test Item and Shop classes by creating items (Headphones, Skate board, Bow)
 * Displays shop inventory and testing purchases 
 *  @author Jacqueline Padilla-Oliver 
 */
public class ItemApp {

	public static void main(String[] args) {
	
		ArrayList<Item> items = new ArrayList();//making the items 
		Item hp = new Item("Heaphones", 75, 100);
		Item sb = new Item("Skateboard", 50, 100);
		Item bow = new Item("Bow", 25, 100);
		
		items.add(hp);
		items.add(sb);
		items.add(bow);
		
		
		Shop shop = new Shop(items, 100);
		System.out.println("Welcome to the shop!");//just to test the GUI will be more visual 
		System.out.println();
		System.out.println("Your money: "+ "$"+ shop.getMoney());
		System.out.println();
		
		for (Item item : shop.getInventory()) {
			System.out.println(item);//printing inventory 
			System.out.println();
		}
		
		/**
		 * testing money availability 
		 */
		Item purchase = items.get(0);
		
		if (shop.buyItem(purchase)) {
			System.out.println("\nPurchased: " + purchase.getName());
			
		}else {
			System.out.println("\nNot enough money :(");
			
		}
		System.out.println("Remaining money: " + shop.getMoney());
		
		
		
		
		
		
		
		

	}

}
