package stepDefinitions;

import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks {

    @Before("@deletePlace")
    public void beforeDeleteScenario() throws IOException {
        StepDefinitions sd = new StepDefinitions();

        if(StepDefinitions.placeId ==null) {
            sd.addPlacePayloadWithAnd("Akshat", "Hindi", "Sunny Bliss");
            sd.userCallsWithHttpRequest("addPlaceAPI", "post");
            sd.verifyPlace_idCreatedMapsToUsing("Akshat", "getPlaceAPI");
        }
    }
}
