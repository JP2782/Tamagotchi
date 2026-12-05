package shop;
import tamagotchi.Pet;
/**
 * Bundles pet and shop to save and restore entire game 
 * @Jacqueline Padilla
 */

public class GameState {
	private Pet pet;
	private int money ;//used to be money 
	

 
	public GameState(Pet pet, int money) {
		this.pet = pet;
		this.money = money;
	}


	public Pet getPet() {
		return pet;
	}


	public int getMoney() {
		return money;
	} 
	
	
	
	
	
	
	
	
	
	

}
