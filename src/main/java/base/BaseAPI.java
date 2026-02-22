package base;

import io.restassured.RestAssured;
import config.ConfigReader;

public class BaseAPI {

    public void setupAPI() {
        RestAssured.baseURI = ConfigReader.getProperty("base.url");
    }
}