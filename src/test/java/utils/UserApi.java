package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;

public class UserApi {
    private static final String BASE_URI = "https://stellarburgers.nomoreparties.site";
    private static final String REGISTER_ENDPOINT = "/api/auth/register";
    private static final String USER_ENDPOINT = "/api/auth/user";

    public String register(String email, String password, String name) {
        try {
            JSONObject body = new JSONObject()
                    .put("email", email)
                    .put("password", password)
                    .put("name", name);

            Response response = RestAssured.given()
                    .header("Content-type", "application/json")
                    .baseUri(BASE_URI)
                    .body(body.toString())
                    .post(REGISTER_ENDPOINT);

            if (response.statusCode() != 200) {
                throw new RuntimeException("Failed to register user: " + response.getBody().asString());
            }

            return response.then().extract().path("accessToken");
        } catch (Exception e) {
            throw new RuntimeException("Registration error", e);
        }
    }

    public void delete(String accessToken) {
        try {
            if (accessToken != null && !accessToken.isEmpty()) {
                RestAssured.given()
                        .header("Authorization", accessToken)
                        .baseUri(BASE_URI)
                        .delete(USER_ENDPOINT)
                        .then()
                        .statusCode(202);
            }
        } catch (Exception e) {
            System.err.println("Error deleting user: " + e.getMessage());
        }
    }
}