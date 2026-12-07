package shop;

import tamagotchi.TamagotchiGUI;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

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
			writer.write("Sick: " + pet.isSick());
			writer.newLine();
			writer.write("Mail: " + pet.isMail());
			writer.newLine();
			//save shop information 
			writer.newLine();
			writer.write("SHOP INFORMATION");
			writer.newLine();
			writer.write("Money: $" + shop.getMoney());//maybe add $ test first
			writer.newLine();
			
		
			
		}catch(IOException e ) {
			System.out.println("Error saving game: " + e.getMessage());
		}
	}
			
		
	/**
	 * load game 		
	 */
		public static GameState loadGame() {
			String filePath = "SaveGame.txt";
			int money = 0;
			   String name = "";
			   int age = 0;
			   int hunger = 0;
			   int happiness = 0;
			   int attendance = 0;
			   boolean sick = false;
			   boolean mail = false;
			   
			
			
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
			sick = Boolean.parseBoolean(reader.readLine().split(": ")[1]);
			mail = Boolean.parseBoolean(reader.readLine().split(": ")[1]);
			//skip blank line and shop information title 
			reader.readLine();
			reader.readLine();
			
			//read shop money
			money = Integer.parseInt(reader.readLine().split(": ")[1]);
		
			
		
			
			
	}
		catch(IOException e ) {
			return new GameState(null, 0);
		}
		
		Pet pet = new Pet(name);
		
		pet.setAge(age);
		pet.setHunger(hunger);
		pet.setHappiness(happiness);
		pet.setAttendance(attendance);
		pet.setSick(sick);
		pet.setMail(mail);

		
		return new GameState(pet, money);
		
		
		
		}	
		
	
	
}


