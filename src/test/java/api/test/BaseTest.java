package api.test;

import org.testng.annotations.BeforeClass;

import com.github.javafaker.Faker;

import api.payload.User;

public class BaseTest {

	    protected Faker faker;
	    protected User userPayload;

	    @BeforeClass
	    public void setupData() {

	        faker = new Faker();
	        userPayload = new User();

	        userPayload.setId(faker.number().numberBetween(1, 1000));
	        userPayload.setUsername(faker.name().username());
	        userPayload.setFirstName(faker.name().firstName());
	        userPayload.setLastName(faker.name().lastName());
	        userPayload.setEmail(faker.internet().safeEmailAddress());
	        userPayload.setPassword(faker.internet().password(5, 10));
	        userPayload.setPhone(faker.phoneNumber().cellPhone());
	        userPayload.setUserStatus(0);
	    }
	}
