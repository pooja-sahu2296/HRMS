package utils;

import java.io.File;

public class FileUtils {

    public static File getEmployeeFile() {
        return new File("src/main/resources/testdata/employees.xlsx");
    }

    public static File getSalaryFile() {
        return new File("src/main/resources/testdata/salary.xlsx");
    }
}