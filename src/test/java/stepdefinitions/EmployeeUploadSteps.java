package stepdefinitions;

import api.EmployeeUploadAPI;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.testng.Assert;
import utils.FileUtils;

public class EmployeeUploadSteps {

    EmployeeUploadAPI api = new EmployeeUploadAPI();
    Response response;

    @Given("User prepares upload request with {string} and {string}")
    public void prepare_request(String department, String uploadedBy) {

        response = api.uploadEmployeeExcel(
                department,
                uploadedBy,
                FileUtils.getEmployeeFile(),
                FileUtils.getSalaryFile()
        );
    }

    @When("User sends bulk upload request")
    public void send_request() {
        // Already executed in Given
    }

    @Then("Response status should be {int}")
    public void validate_status(int expectedCode) {

        response.then().log().all();

        Assert.assertEquals(
                response.getStatusCode(),
                expectedCode
        );
    }
}