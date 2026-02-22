package hooks;

import base.BaseAPI;
import io.cucumber.java.Before;

public class Hooks {

    BaseAPI baseAPI = new BaseAPI();

    @Before("@API")
    public void setup() {
        baseAPI.setupAPI();
    }
}