package api;

import io.restassured.response.Response;
import java.io.File;

import static io.restassured.RestAssured.given;

public class EmployeeUploadAPI {

    public Response uploadEmployeeExcel(String department,
                                        String uploadedBy,
                                        File empFile,
                                        File salaryFile) {

        return given()
                .multiPart("department", department)
                .multiPart("uploadedBy", uploadedBy)
                .multiPart("employeeFile", empFile)
                .multiPart("salaryFile", salaryFile)
                .when()
                .post("/employee/upload");
    }
}
