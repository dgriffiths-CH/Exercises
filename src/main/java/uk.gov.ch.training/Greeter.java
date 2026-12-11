package uk.gov.ch.training;

public class Greeter {


	private final String greeting;

	public Greeter(String greeting){
		this.greeting = greeting;
	}

	public Greeter(){
		this.greeting = "Hello";
	}

	public String greet(String name) {
		if (name == null) {
			throw new IllegalArgumentException("Name cannot be null");
		}
		if (name.isBlank()) {
			throw new IllegalArgumentException("Name cannot be blank");
		}
		return greeting+", " + name + "!";
	}

	public String greet(){
		return this.greet("World");
	}
}
