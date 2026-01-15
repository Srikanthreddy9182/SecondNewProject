package utils;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;

    public class TestRailUtil {

        private static final String BASE_URL = "https://yourcompany.testrail.io";
        private static final String USER = "qa@company.com";  // Your TestRail user
        private static final String API_KEY = "YOUR_API_KEY"; // TestRail API key

        static {
            RestAssured.baseURI = BASE_URL;
            RestAssured.authentication = RestAssured.preemptive()
                    .basic(USER, API_KEY);
        }

        public static void sendResult(int runId, int caseId, int statusId) {
            RestAssured
                    .given()
                    .contentType(ContentType.JSON)
                    .body("{\"status_id\": " + statusId + ", \"comment\": \"Executed via Cucumber Selenium\"}")
                    .post("/index.php?/api/v2/add_result_for_case/" + runId + "/" + caseId)
                    .then()
                    .statusCode(200);
        }
}
