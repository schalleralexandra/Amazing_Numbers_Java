package numbers.util;

import numbers.service.NumberPropertyService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InputValidator {
    private static final NumberPropertyService propertyService = new NumberPropertyService();
    
    public static ValidationResult validateInput(String[] parts){
        // Validate first parameter
        String firstParamError = "The first parameter should be a natural number or zero.";
        if (!isValidNumber(parts[0])) return new ValidationResult(false, firstParamError, "");
        long firstNum = Long.parseLong(parts[0]);
        if (firstNum == 0) return new ValidationResult(true, "", "exit");
        if (firstNum < 0) return new ValidationResult(false, firstParamError, "");

        // Single number
        if (parts.length == 1) return new ValidationResult(true, "", "single");

        // Validate second parameter
        String secondParamError = "The second parameter should be a natural number.";
        if (!isValidNumber(parts[1])) return new ValidationResult(false, secondParamError, "");
        long secondNum = Long.parseLong(parts[1]);
        if (secondNum <= 0)return new ValidationResult(false, secondParamError, "");

        // Two numbers only
        if (parts.length == 2) return new ValidationResult(true, "", "range");

        // With properties
        List<String> properties = Arrays.asList(parts).subList(2, parts.length);

        // Check for invalid properties
        List<String> invalidProps = new ArrayList<>();
        for (String prop : properties) {
            if (!propertyService.isValidProperty(prop)) {
                invalidProps.add(prop.toUpperCase());
            }
        }

        if (!invalidProps.isEmpty()) {
            String propsStr = String.join(", ", invalidProps);
            String message = invalidProps.size() == 1 ?
                    String.format("The property [%s] is wrong.\nAvailable properties: [%s]",
                            propsStr, propertyService.getValidProperties()) :
                    String.format("The properties [%s] are wrong.\nAvailable properties: [%s]",
                            propsStr, propertyService.getValidProperties());
            return new ValidationResult(false, message, "");
        }

        // Check for mutually exclusive properties
        if (propertyService.areMutuallyExclusive(properties)) {
            String exclusiveProps = propertyService.getMutuallyExclusiveProperties(properties);
            return new ValidationResult(false,
                    String.format("The request contains mutually exclusive properties: %s\nThere " +
                                    "are no numbers with these properties.",
                            exclusiveProps), "");
        }
        return new ValidationResult(true, "", "rangeWithProperties");

    }

    public static boolean isValidNumber(String input) {
        try {
            Long.parseLong(input);
            return true;
        } catch (NumberFormatException e){
            return false;
        }
    }
}
