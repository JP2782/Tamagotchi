package shop;
import tamagotchi.Pet;
/**
 * Bundles pet and shop to save and restore entire game 
 * @Jacqueline Padilla
 */

public class GameState {
	private Pet pet;
	private Shop shop ;
	
	
	public GameState(Pet pet, Shop shop) {
		this.pet = pet;
		this.shop = shop;
	}


	public Pet getPet() {
		return pet;
	}


	public Shop getShop() {
		return shop;
	} 
	
	
	
	
	
	
	
	
	
	

}
