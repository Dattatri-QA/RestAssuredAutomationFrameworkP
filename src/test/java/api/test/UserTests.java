package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.endpoints.UserEndPoints;
import io.restassured.response.Response;

public class UserTests extends BaseTest {

	@Test(priority = 1)
	public void testCreateUser() {
		Response response = UserEndPoints.createUser(userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 2)
	public void testGetUser() {
		Response response = UserEndPoints.readUser(userPayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 3)
	public void testUpdateUser() {

		userPayload.setPhone(faker.phoneNumber().cellPhone());
		userPayload.setFirstName(faker.name().firstName());

		Response response = UserEndPoints.updateUser(
				userPayload.getUsername(),
				userPayload);

		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 4)
	public void testDeleteUser() {
		Response response = UserEndPoints.deleteUser(userPayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
