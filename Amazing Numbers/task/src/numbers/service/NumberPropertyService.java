package numbers.service;

import numbers.model.NumberProperties;

import java.util.*;
import java.util.stream.Collectors;

public class NumberPropertyService {

    private static final List<String> VALID_PROPERTIES = List.of(
            "EVEN", "ODD", "BUZZ", "DUCK", "PALINDROMIC", "GAPFUL", "SPY", "SQUARE", "SUNNY",
            "JUMPING", "HAPPY", "SAD"
    );

    public void displayProperties(long number) {
        NumberProperties properties = new NumberProperties(number);
        System.out.println(properties.toDetailedString());
    }

    public void displayNumberList(long startNumber, long count) {
        for (long i = 0; i < count; i++) {
            NumberProperties properties = new NumberProperties(startNumber + i);
            System.out.println(properties.toCompactString());
        }
    }

    public void displayNumberListWithProperties(long startNumber, long count, List<String> properties) {
        Map<String, Set<String>> props = separateProperties(properties);
        Set<String> positiveProps = props.get("positive");
        Set<String> negativeProps = props.get("negative");

        long current = startNumber;
        int found = 0;

        while (found < count){
            NumberProperties numProps = new NumberProperties(current);
            boolean matches = true;

            // Check positive properties
            for (String prop : positiveProps){
                if (!hasProperty(numProps, prop)){
                    matches = false;
                    break;
                }
            }

            // Check negative properties
            if (matches){
                for (String prop : negativeProps){
                    if (hasProperty(numProps, prop)){
                        matches = false;
                        break;
                    }
                }
            }

            if (matches){
                System.out.println(numProps.toCompactString());
                found++;
            }
            current++;
        }
    }

    private boolean hasProperty(NumberProperties properties, String property) {
        return switch (property.toUpperCase()){
            case "EVEN" -> properties.isEven();
            case "ODD" -> properties.isOdd();
            case "BUZZ" -> properties.isBuzz();
            case "DUCK" -> properties.isDuck();
            case "PALINDROMIC" -> properties.isPalindromic();
            case "GAPFUL" -> properties.isGapful();
            case "SPY" -> properties.isSpy();
            case "SQUARE" -> properties.isSquare();
            case "SUNNY" -> properties.isSunny();
            case "JUMPING" -> properties.isJumping();
            case "HAPPY" -> properties.isHappy();
            case "SAD" -> properties.isSad();
            default -> false;
        };
    }

    public boolean isValidProperty(String property) {
        // Remove minus sign for validation
        String propToCheck = property.startsWith("-") ? property.substring(1) : property;
        return VALID_PROPERTIES.contains(propToCheck.toUpperCase());
    }

    public String getValidProperties() {
        return String.join(", ", VALID_PROPERTIES);
    }

    public boolean areMutuallyExclusive(List<String> properties) {
        Map<String, Set<String>> separatedProps = separateProperties(properties);
        Set<String> positiveProps = separatedProps.get("positive");
        Set<String> negativeProps = separatedProps.get("negative");

        // Check direct opposites (property and -property)
        for (String prop : positiveProps){
            if (negativeProps.contains(prop)){
                return true;
            }
        }

        // Check mutually exclusive pairs
        return (positiveProps.contains("EVEN") && positiveProps.contains("ODD")) ||
                (positiveProps.contains("DUCK") && positiveProps.contains("SPY")) ||
                (positiveProps.contains("SUNNY") && positiveProps.contains("SQUARE")) ||
                (positiveProps.contains("HAPPY") && positiveProps.contains("SAD")) ||
                (negativeProps.contains("EVEN") && negativeProps.contains("ODD")) ||
                (negativeProps.contains("HAPPY") && negativeProps.contains("SAD"));
    }

    public String getMutuallyExclusiveProperties(List<String> properties) {
        Map<String, Set<String>> separatedProps = separateProperties(properties);
        Set<String> positiveProps = separatedProps.get("positive");
        Set<String> negativeProps = separatedProps.get("negative");

        // Check direct opposites (property and -property)
        for (String prop : positiveProps){
            if (negativeProps.contains(prop)){
                return "[" + prop + ", -" + prop + "]";
            }
        }

        // Check mutually exclusive pairs
        if (positiveProps.contains("EVEN") && positiveProps.contains("ODD")) return "[EVEN, ODD]";
        if (positiveProps.contains("DUCK") && positiveProps.contains("SPY")) return "[DUCK, SPY]";
        if (positiveProps.contains("SUNNY") && positiveProps.contains("SQUARE")) return "[SUNNY, SQUARE]";
        if (positiveProps.contains("HAPPY") && positiveProps.contains("SAD")) return "[HAPPY, SAD]";
        if (negativeProps.contains("EVEN") && negativeProps.contains("ODD")) return "[-EVEN, -ODD]";
        if (negativeProps.contains("HAPPY") && negativeProps.contains("SAD")) return "[-HAPPY, -SAD]";

        return "";
    }

    private Map<String, Set<String>> separateProperties(List<String> properties) {
        Set<String> positiveProps = new HashSet<>();
        Set<String> negativeProps = new HashSet<>();

        for (String prop : properties){
            if (prop.startsWith("-")){
                negativeProps.add(prop.substring(1).toUpperCase());
            } else {
                positiveProps.add(prop.toUpperCase());
            }
        }
        return Map.of("positive", positiveProps, "negative", negativeProps);
    }
}
