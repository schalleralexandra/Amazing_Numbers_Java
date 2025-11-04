package numbers;


import numbers.service.NumberPropertyService;
import numbers.util.InputValidator;
import numbers.util.ValidationResult;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String INSTRUCTIONS = """
            Supported requests:
            - enter a natural number to know its properties;
            - enter two natural numbers to obtain the properties of the list:
              * the first parameter represents a starting number;
              * the second parameter shows how many consecutive numbers are to be printed;
            - two natural numbers and properties to search for;
            - a property preceded by minus must not be present in numbers;
            - separate the parameters with one space;
            - enter 0 to exit.\n""";


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberPropertyService propertyService = new NumberPropertyService();

        System.out.println("Welcome to Amazing Numbers!\n");
        System.out.println(INSTRUCTIONS);

        while (true){
            System.out.print("Enter a request: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()){
                System.out.println();
                System.out.println(INSTRUCTIONS);
                continue;
            }

            if (input.equals("0")){
                System.out.println("\nGoodbye!");
                break;
            }

            processInput(input, propertyService);
        }

        scanner.close();
    }


    private static void processInput(String input, NumberPropertyService propertyService) {
        String[] parts = input.split("\\s+");
        ValidationResult result = InputValidator.validateInput(parts);

        if (!result.isValid()) {
            System.out.println("\n" + result.getMessage());
            System.out.println();
            return;
        }

        switch (result.getType()) {
            case "single":
                long number = Long.parseLong(parts[0]);
                propertyService.displayProperties(number);
                break;
            case "range":
                long start = Long.parseLong(parts[0]);
                long count = Long.parseLong(parts[1]);
                propertyService.displayNumberList(start, count);
                break;
            case "rangeWithProperties":
                start = Long.parseLong(parts[0]);
                count = Long.parseLong(parts[1]);
                List<String> properties = Arrays.asList(parts).subList(2, parts.length);
                propertyService.displayNumberListWithProperties(start, count, properties);
                break;

        }
        System.out.println();
    }
}