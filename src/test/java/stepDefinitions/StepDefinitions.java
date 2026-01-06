package stepDefinitions;

import POJOClasses.serialize.AddPlace;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import Utilities.APIResources;
import Utilities.TestDataBuild;
import Utilities.Utils;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class StepDefinitions extends Utils {

//adding comment to enable push webhook
    RequestSpecification reqSpec;
    Response response;
    static String placeId;

    @Given("Add Place Payload with {string}, {string} and {string}")
    public void addPlacePayloadWithAnd(String name, String lang, String address) throws IOException {

        AddPlace place = TestDataBuild.addPlacePayload(name,lang,address); //serialization
        reqSpec =  given().spec(requestSpecification()).body(place);

    }

    @When("user calls {string} with {string} http Request")
    public void userCallsWithHttpRequest(String resource, String method) {

       //ENUM Class constructor will be called with the value of resource passed in the argument
       String resourceAPI =  APIResources.valueOf(resource).getResource();

       if(method.equalsIgnoreCase("post"))
        response = reqSpec.when().post(resourceAPI);
       else if(method.equalsIgnoreCase("get"))
        response = reqSpec.when().get(resourceAPI);
       else
           response = reqSpec.when().delete(resourceAPI);
    }

    @Then("The API call is success with status code {int}")
    public void theAPICallIsSuccessWithStatusCode(int statusCode) {
        assertEquals(statusCode, response.getStatusCode());
    }

    @And("{string} in response body is {string}")
    public void inResponseBodyIs(String key, String value) {

        assertEquals(getJSONPath(response,key),value);
    }

    @And("Verify place_id created maps to {string} using {string}")
    public void verifyPlace_idCreatedMapsToUsing(String name, String resource) throws IOException {

        placeId = getJSONPath(response,"place_id");

        reqSpec = given().spec(requestSpecification()).queryParam("place_id",placeId);
        userCallsWithHttpRequest(resource,"get");
        inResponseBodyIs("name",name);
    }

    @Given("Delete the place Payload")
    public void deleteThePlacePayload() throws IOException {

        //deleting the place to start fresh
        reqSpec = given().spec(requestSpecification()).body(TestDataBuild.deletePlacePayload(placeId));
    }
}
