package AbstractionConcepts;

public class AbstractMain {

	public static void main(String[] args) {
		
		Animal a1= new Dog();
		a1.sleep();
		a1.sound();
		
		Animal a2= new Cat();
		a2.sleep();
		a2.sound();
	}

}
