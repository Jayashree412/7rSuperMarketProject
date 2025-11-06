package utilities;

import com.github.javafaker.Faker;

public class FakerUtility {
	public static Faker faker = new Faker();

	public static String getFirstName() {
		return faker.name().firstName();
	}

	public static String getPassword() {
		return faker.internet().password();
	}

	public static String getText() {
		return faker.harryPotter().character();
	}

	public static String getEmail() {
		return faker.internet().emailAddress();
	}

	public static String getAddress() {
		return faker.address().fullAddress();
	}
}

//faker class always return type is string since we pass via Sendkeys
//create max 5 methods