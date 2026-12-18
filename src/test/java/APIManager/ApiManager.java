package APIManager;

import ConfigManager.ConfigurationManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class ApiManager {
    public static RequestSpecification request(){
        return new RequestSpecBuilder()
            .setBaseUri(ConfigurationManager.getAPIURL())
            .setAccept(ContentType.JSON)
            .build();
    }
}
