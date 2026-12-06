package tamagotchi;

import java.util.Random;

public class Pet {

	
	    // Instance variables
	    private String name;
	    private int age;
	    private int hunger;
	    private int happiness;
	    private int attendance;
	    // (Ayana) I added this to keep track of when the pet will get sick in my GUI
	    private boolean sick;
	    private boolean mail;

	    // Constructor
	    public Pet(String name) {
	        this.name = name;
	        this.age = 0;
	        this.hunger = 50;
	    // (Ayana) I lowered the happiness amount to make the gifts more effective
	        this.happiness = 10;
	        this.attendance = 0;
	        this.sick = false;
	        this.mail = false;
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

	            case BREAD:
	                hunger -= 30;
	                break;
	        }

	        hunger = Math.max(0, hunger);
	    }

	    // Go to school
	    public int goToSchool() {
	        attendance++;
	        if (attendance >= 3) {
	        	age += 1;
	        	attendance = 0;
	        }
	        // (Ayana) made it so that the hunger increases and happiness decreases when the pet goes to school
	        hunger += 10;
	        happiness -= 2;
	        happiness = Math.max(0, happiness);
	        Random schoolMoney = new Random();
	        return schoolMoney.nextInt(100);
	    }

	    // Play
	    public void play() {
	        happiness += 2;
	    }

	    // Get mail
	    
	    
	    public void setMail(boolean mail) {
			this.mail = mail;
		}

	    public boolean isMail() {
			return mail;
		}

		// Give medicine
	    public void giveMedicine() {
	        sick = false;
	    }

		public boolean isSick() {
			return sick;
		}

		public void setSick(boolean sick) {
			this.sick = sick;
		}
	}
	

