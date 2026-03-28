package api.endpoints;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import api.payload.User;

public class UserEndPoints {

    public static Response createUser(User payload) {
        return given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
        .when()
                .post(Routes.CREATE_USER);
    }

    public static Response readUser(String username) {
        return given()
                .pathParam("username", username)
        .when()
                .get(Routes.GET_USER);
    }

    public static Response updateUser(String username, User payload) {
        return given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username", username)
                .body(payload)
        .when()
                .put(Routes.UPDATE_USER);
    }

    public static Response deleteUser(String username) {
        return given()
                .pathParam("username", username)
        .when()
                .delete(Routes.DELETE_USER);
    }
}
