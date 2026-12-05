package shop;
import shop.GameState;

import java.util.ArrayList;
import shop.TamagotchiFileIO;
import tamagotchi.Pet;

/**
 * TEST Item and Shop classes by creating items (Headphones, Skate board, Bow)
 * Displays shop inventory and testing purchases 
 * NO LONGER NEEDED SINCE GUI IS COMPLETE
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
		System.out.println("Starting money:" + " $"+ shop.getMoney());
		System.out.println();
		
		for (Item item : shop.getInventory()) {
			System.out.println(item);//printing inventory 
			System.out.println();
		}
		
		
		/**
		 * testing money availability
		 */
		 Pet pet = new Pet("Max");
		 System.out.println("**PURCHASE TEST**");
		 System.out.println("Starting money: $" + shop.getMoney());
		 System.out.println();
		 
		 
		 //test with no money
		System.out.println("**FAILED PURCHASE**");
		Item purchase = items.get(0);
		boolean purchased = shop.buyItem(purchase, pet);
		System.out.println("Purchase attempted: " + purchased);
		System.out.println("Money remaining: $" + shop.getMoney());
		System.out.println();
		
		// add money from school
		System.out.println("**SCHOOL EARNINGS**");
		shop.addMoney(500);
		System.out.println("Money earned after school: $" + shop.getMoney());
		System.out.println("Current money : $" + shop.getMoney());
		System.out.println();
	
		
		//test headphones purchase
		System.out.println("**HEADPHONE PURCHASE**");
		boolean hpBuy = shop.buyItem(hp, pet);
		
		System.out.println("Purchased: " + hpBuy);
		System.out.println("Remaining money: $" + shop.getMoney());
		System.out.println("Pet happiness: +" + pet.getHappiness());
		
		System.out.println();
	
		//show remaining inventory
		System.out.println("**SHOW REMAINING INVENTORY**");
		for (Item item : shop.getInventory()) {
			System.out.println(item);//printing inventory 
			System.out.println();
		}
		

	

		
		
		
		
		
		//test skateboard purchase
		System.out.println("**SKATEBOARD PURCHASE");
		shop.addMoney(600);
		boolean skateboardBuy = shop.buyItem(sb, pet);
		
		System.out.println("Purchased: " + skateboardBuy);
		System.out.println("Remaining money: $" + shop.getMoney());
		System.out.println("Pet hapiness: +" + pet.getHappiness());
		System.out.println();
		//TEST PURCHASE LOAD
		
		/**
		 * test File IO 
		 */
		System.out.println("SAVE GAME");
		//TamagotchiFileIO.saveGame(shop, pet);         								 uncomment to work 

		System.out.println("LOAD GAME");
		GameState loadedGame = TamagotchiFileIO.loadGame();
		Pet loadedPet = loadedGame.getPet();
		loadedPet = loadedGame.getPet();
		
		 System.out.println("Loaded pet: " + loadedPet.getName());
		 System.out.println("Loaded age: " + loadedPet.getAge());
		 System.out.println("Loaded hunger: " + loadedPet.getHunger());
		 System.out.println("Loaded Happiness: " + loadedPet.getHappiness());
		 System.out.println("Loaded attendance: " + loadedPet.getAttendance());
		 System.out.println("Loaded sick: " + loadedPet.isSick());
		 System.out.println("Loaded mail: " + loadedPet.isMail());
	System.out.println("Loaded money: $" + loadedGame.getMoney());
		//System.out.println("Loaded inventory:");
			
		//for (Item item : loadedShop.getInventory()) {
			//System.out.println(item);


		}
		 //System.out.println();
	
		 //System.out.println();
		
		
		
		
		//test bow purchase 
		//shop.addMoney(400);
		//System.out.println("**BOW PURCHASE**");
		//boolean bowBuy = shop.buyItem(bow, pet);
		
		//System.out.println("Purchased : " + bowBuy);
		//System.out.println("Remaining money: $" + shop.getMoney());
		//System.out.println("Hapiness total: +" + pet.getHappiness());
		//System.out.println();
		
		
		
	
		
		
	//}

}

