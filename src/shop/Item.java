package shop;
/**
 * Represents an item available for purchase in the pet shop 
 * stores item has a name, price, and happiness score. 
 *  @author Jacqueline Padilla-Oliver 
 * 
 * 
 */
public class Item {
	private String name;	//name of item
	
	private int price;		//price of item
	
	private int happiness;	//happiness score it adds
	
	
	
/**
 * Constructor to initialize 3 instance variables 
 * @param name
 * @param price
 * @param happiness
 */
public Item(String name, int price, int happiness) {
		this.name = name;
		this.price = price;
		this.happiness = happiness;

	}




/**
 * 
 * @return   name of Tomagotchu
 */
	public String getName() {
		return  name;
	}
/**
 * 
 * @return price for items in shop
 */
	public int getPrice() {
		return price;
	}
/**
 * 
 * @return happiness score 
 */
	public int getHappiness() {
		return happiness;
	}



/**
 * Prints out given information for items (headphones, skate board, bow) with price and happiness 
 * check ItemApp to see how it prints
 * 
 */
@Override
public String toString() {
	return "Item: " + name +
			"\nPrice: " + price + 
			"\nHappiness: " + "+" + happiness;
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
