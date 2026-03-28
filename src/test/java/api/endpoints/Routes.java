package api.endpoints;

public class Routes {

    public static String BASE_URI = "https://petstore.swagger.io/v2";

    public static String CREATE_USER = BASE_URI + "/user";
    public static String GET_USER = BASE_URI + "/user/{username}";
    public static String UPDATE_USER = BASE_URI + "/user/{username}";
    public static String DELETE_USER = BASE_URI + "/user/{username}";
}
