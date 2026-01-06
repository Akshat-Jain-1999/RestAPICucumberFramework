package Utilities;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.util.Properties;

public class Utils {

    public static RequestSpecification req;
    public ResponseSpecification res;
    public static PrintStream fos;

    public RequestSpecification requestSpecification() throws IOException {

        if(req == null){

            fos = new PrintStream(new FileOutputStream("all_tests_logs.txt")); // append flag= true --> same file will be used for all requests

            req = new RequestSpecBuilder()
                    .setBaseUri(getGlobalValues("baseURL"))
                    .addQueryParam("key", "qaclick123")
                    .setContentType(ContentType.JSON)
                    .addFilter(RequestLoggingFilter.logRequestTo(fos))  // Logs request to file
                    .addFilter(ResponseLoggingFilter.logResponseTo(fos)) // Logs response to file
                    .build();
        }
        return req;
    }

    public ResponseSpecification responseSpecification(){
        res = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();

        return res;
    }

    public String getGlobalValues(String key) throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\global.properties");

        prop.load(fis);

        return prop.getProperty(key);
    }

    public String getJSONPath(Response response, String key){
        String resp = response.asString();
        JsonPath jsonPath = new JsonPath(resp);
        return jsonPath.get(key).toString();
    }
}
