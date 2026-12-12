package APIManager;

import ConfigManager.ConfigurationManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.Filter;
import io.restassured.http.*;
import io.restassured.mapper.ObjectMapper;
import io.restassured.mapper.ObjectMapperType;
import io.restassured.specification.*;

import java.io.File;
import java.io.InputStream;
import java.security.KeyStore;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class ApiManager {
    public static RequestSpecification request(){
        return new RequestSpecBuilder().
            setBaseUri(ConfigurationManager.getAPIURL())
            .setAccept(ContentType.JSON)
            .build();


    }
}
