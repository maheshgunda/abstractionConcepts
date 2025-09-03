package AbstractionConcepts;

public abstract class Animal {
	
	 // Abstract method (no body, must be implemented in child class) ends with ;
	abstract void sound();
	
	// Normal method
    void sleep() {
        System.out.println("Sleeping...");
    }
	
	
}
