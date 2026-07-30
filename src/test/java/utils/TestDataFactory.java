package utils;

import model.EmployeeData;

import java.util.UUID;

public final class TestDataFactory {

    private TestDataFactory() {
        // Prevent object creation.
    }

    public static EmployeeData
    createUniqueEmployee() {

        String uniqueSuffix =
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8);

        return new EmployeeData(
                "Auto",
                "Test",
                "User-" + uniqueSuffix
        );
    }
}