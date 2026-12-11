package uk.gov.ch.training;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GreeterTests {

	private final Greeter greeter = new Greeter();
	@Test
	public void greeterGreetsPersonByName(){
		assertEquals("Hello, Ada!", greeter.greet("Ada"));
	}

	@Test
	public void greeterThrowsIllegalExceptionForNull(){
		assertThrows(IllegalArgumentException.class, ()->greeter.greet(null));
	}

	@Test
	public void greeterThrowsIllegalExceptionForBlank(){
		assertThrows(IllegalArgumentException.class, ()->greeter.greet("   "));
	}

	@Test
	public void greeterDefaultSaysHello(){
		assertTrue(greeter.greet("Fed").startsWith("Hello"));
	}

	@Test
	public void greeterUsesConstructionParameter(){
		Greeter goodMorningGreeter = new Greeter("Good Morning");
		assertTrue(goodMorningGreeter.greet("Fed").startsWith("Good Morning"));
	}

	@Test
	public void greeterOverloadsGreetMethod(){
		assertEquals("Hello, World!", greeter.greet());
	}



}
