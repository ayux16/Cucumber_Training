package StepDefinnations;
import Resources.TestDataBuild;
import Resources.UTILS;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.testng.AssertJUnit.assertEquals;

public class stepDefinations extends UTILS{
    private RequestSpecification res;
    Response response;
    TestDataBuild data=new TestDataBuild();

    @Given("Add place Payload {string} {string} {string}")
    public void add_place_payload(String name, String language, String address) throws IOException {
        // Write code here that turns the phrase above into concrete actions
        res = given().spec(requestSpecificationsMethord())
                .body(data.addPlacePayload(name,language,address));
    }



    @When("user cals {string} with post http request")
    public void user_cals_with_post_http_request(String string) {
       response= res.when().post("/maps/api/place/add/json")
                .then().assertThat().statusCode(200).extract().response();
    }

    @Then("The API call got success with status code {int}")
    public void the_api_call_got_success_with_status_code(Integer int1) {
        assertEquals(200, response.getStatusCode());
    }

    @Then("{string} in response body is {string}")
    public void n_response_body_is(String key, String value) {
        String actualValue = response.jsonPath().getString(key);
        assertEquals(value, actualValue);
    }
}
