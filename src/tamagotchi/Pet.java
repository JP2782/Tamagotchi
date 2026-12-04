package tamagotchi;

public class Pet {

	
	    // Instance variables
	    private String name;
	    private int age;
	    private int hunger;
	    private int happiness;
	    private int attendance;

	    // Constructor
	    public Pet(String name) {
	        this.name = name;
	        this.age = 0;
	        this.hunger = 50;
	        this.happiness = 50;
	        this.attendance = 0;
	    }

	    // Getters and Setters
	    public int getAge() {
	        return age;
	    }

	    public void setAge(int age) {
	        this.age = age;
	    }

	    public int getHunger() {
	        return hunger;
	    }

	    public void setHunger(int hunger) {
	        this.hunger = hunger;
	    }

	    public int getHappiness() {
	        return happiness;
	    }

	    public void setHappiness(int happiness) {
	        this.happiness = happiness;
	    }

	    public int getAttendance() {
	        return attendance;
	    }

	    public void setAttendance(int attendance) {
	        this.attendance = attendance;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    // Feed method
	    public void feed(Foods food) {
	        switch (food) {
	            case CAKE:
	                hunger -= 10;
	                break;

	            case PIZZA:
	                hunger -= 20;
	                break;

	            case PROTEINBAR:
	                hunger -= 30;
	                break;
	        }

	        hunger = Math.max(0, hunger);
	    }

	    // Go to school
	    public void goToSchool() {
	        attendance++;
	    }

	    // Play
	    public void play() {
	        happiness += 10;
	    }

	    // Get mail
	    public void getMail() {
	        System.out.println("You received mail!");
	    }

	    // Give medicine
	    public void giveMedicine() {
	        System.out.println(name + " received medicine.");
	    }
	}
	

