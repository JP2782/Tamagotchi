package shop;


import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

import tamagotchi.Pet;
/**
 * save and load game
 * @Jacqueline Padilla 
 */
public class TamagotchiFileIO {
	
	public static void saveGame(Shop shop, Pet pet) {
	
		
		String filePath = "SaveGame.txt";
		//System.out.println("Saving file to: " + new java.io.File(filePath).getAbsolutePath());
		
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))){
			
			//title 
			writer.write("TAMAGOTCHI SAVE GAME");
			writer.newLine();
			writer.newLine();
			
			
			//save pet information
			
			writer.write("PET INFORMATION");
			writer.newLine();
			
			writer.write("Name: " + pet.getName());
			writer.newLine();
			writer.write("Age: " + pet.getAge());
			writer.newLine();
			writer.write("Hunger: " + pet.getHunger());
			writer.newLine();
			writer.write("Hapiness: " + pet.getHappiness());
			writer.newLine();
			writer.write("School Attendance: " + pet.getAttendance());
			writer.newLine();
			
			//save shop information 
			writer.newLine();
			writer.write("SHOP INFORMATION");
			writer.newLine();
			writer.write("Money: " + shop.getMoney());//maybe add $ test first
			writer.newLine();
			
			//save remaining inventory
			writer.newLine();
			writer.write("REMAINING SHOP INVENTORY");
			writer.newLine();
			
			
			for(Item item : shop.getInventory()) {
				writer.write(item.getName() + "," +
						item.getPrice() + "," +
						item.getHappiness());
				writer.newLine();
			}
			System.out.println("GAME SAVED SUCCESSFULLY");
			
		}catch(IOException e ) {
			System.out.println("Error saving game: " + e.getMessage());
		}
	}
			
		
	/**
	 * load game 		
	 */
		public static GameState loadGame() {
			String filePath = "SaveGame.txt";
			ArrayList<Item> items = new ArrayList<>();
			int money = 0;
			   String name = "";
			   int age = 0;
			   int hunger = 0;
			   int happiness = 0;
			   int attendance = 0;
			
			try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
			String line;
			//skip save game title
			reader.readLine();
			//skip the space after save game title
			reader.readLine();
			//skip information heading 
			reader.readLine();
			
			name = reader.readLine().split(": ")[1];//mad
			age = Integer.parseInt(reader.readLine().split(": ")[1]);//21
			hunger = Integer.parseInt(reader.readLine().split(": ")[1]);
			happiness = Integer.parseInt(reader.readLine().split(": ")[1]);
			attendance = Integer.parseInt(reader.readLine().split(": ")[1]);
			//skip blank line and shop information
			reader.readLine();
			reader.readLine();
			
			//read shop money
			money = Integer.parseInt(reader.readLine().split(": ")[1]);
			//skip blank and inventory title 
			reader.readLine();
			reader.readLine();
			
			while ((line = reader.readLine()) != null) {
				String[] data = line.split(",");
				
				
				String itemName = data[0];
				int price = Integer.parseInt(data[1]);
				int itemHappiness = Integer.parseInt(data[2]);
				
				Item item = new Item(itemName, price, itemHappiness);
				items.add(item);
			}
			
			
	}
		catch(IOException e ) {
			
			System.out.println("File could not be located.");
		}
		
		Pet pet = new Pet(name);
		
		pet.setAge(age);
		pet.setHunger(hunger);
		pet.setHappiness(happiness);
		pet.setAttendance(attendance);
		
		
		Shop shop = new Shop(items, money);
		return new GameState(pet, shop);
		
		
		
		}	
		
	
	
}


