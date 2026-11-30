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
		Item hp = new Item("Heaphones", 500, 5);//100 is a placeholder for now 
		Item sb = new Item("Skateboard", 600, 6);
		Item bow = new Item("Bow", 400, 4);
		
		items.add(hp);
		items.add(sb);
		items.add(bow);
		
		
		Shop shop = new Shop(items, 0);//start at zero
		System.out.println("Welcome to the shop!");//just to test the GUI will be more visual 
		System.out.println();
		System.out.println("Starting money: "+ "$"+ shop.getMoney());
		System.out.println();
		
		for (Item item : shop.getInventory()) {
			System.out.println(item);//printing inventory 
			System.out.println();
		}
		
		/**
		 * testing money availability & if item is in list of options to buy
		 */
		Item purchase = items.get(0);
		boolean purchased = shop.buyItem(purchase);
		if (purchased) {
			
			System.out.println("\nPurchased: " + purchase.getName());
			
		}else {
			System.out.println("\nTESTING not enough money :( or item is unavailable" );//no money 
			System.out.println();
			
		}
		System.out.println("Remaining money: " + shop.getMoney());
		
		
		/**
		 * testing school increase & whether item can be bought
		 * prints remaining money
		 */
		shop.addMoney(500);
		System.out.println("Money after school: " + shop.getMoney());
		System.out.println();
		
		//test headphones purchase
		
		boolean hpBuy = shop.buyItem(hp);
		System.out.println("Purchased Headphones: " + hpBuy);
		System.out.println("Remaining money: " + shop.getMoney());
		System.out.println("Remaining Inventory: ");
		System.out.println(shop.getInventory());
		System.out.println();
		
		//test skateboard purchase
		shop.addMoney(600);
		boolean skateboardBuy = shop.buyItem(sb);
		System.out.println("Purchased Skateboard: " + skateboardBuy);
		System.out.println("Remaining money: " + shop.getMoney());
		System.out.println();
		
		//test bow purchase 
		shop.addMoney(400);
		boolean bowBuy = shop.buyItem(bow);
		System.out.println("Purchased Bow: " + bowBuy);
		System.out.println("Remaining money: " + shop.getMoney());
		System.out.println();
		
		
		
		
		
		
	}

}
