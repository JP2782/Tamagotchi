package tamagotchi;

public class PetApp {
	

	    public static void main(String[] args) {

	        Pet pet = new Pet("Max");

	        pet.setAge(2);
	        pet.feed(Foods.PIZZA);
	        pet.play();
	        pet.goToSchool();

	        System.out.println("Name: " + pet.getName());
	        System.out.println("Age: " + pet.getAge());
	        System.out.println("Hunger: " + pet.getHunger());
	        System.out.println("Happiness: " + pet.getHappiness());
	        System.out.println("Attendance: " + pet.getAttendance());
	    }
	}

