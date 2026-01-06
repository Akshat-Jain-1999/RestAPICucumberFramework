package Utilities;

import POJOClasses.serialize.AddPlace;
import POJOClasses.serialize.Coordinates;

import java.util.Arrays;

public class TestDataBuild {

    public static AddPlace addPlacePayload(String name, String lang, String address) {
        AddPlace place = new AddPlace();

        place.setAccuracy(50);
        place.setAddress(address);
        place.setLanguage(lang);
        place.setTypes(Arrays.asList("shoe park", "shop"));
        place.setWebsite("http://google.com");
        place.setName(name);
        place.setPhone_number("(+91) 983 893 3937");

        Coordinates coordinates = new Coordinates(); //POJO class for sub-json
        coordinates.setLat(-38.383494);
        coordinates.setLng(33.427362);

        place.setLocation(coordinates);

        return place;
    }

    public static String deletePlacePayload(String placeId){
        return "{\n" +
                "    \"place_id\":\"" + placeId + "\"\n" +
                "}";
    }
}
