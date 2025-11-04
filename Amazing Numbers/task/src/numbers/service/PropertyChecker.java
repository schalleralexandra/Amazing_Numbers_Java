package numbers.service;

import java.util.HashSet;
import java.util.Set;

public class PropertyChecker {
    public static boolean isEven(long number) {
        return number % 2 == 0;
    }

    public static boolean isOdd(long number) {
        return !isEven(number);
    }

    public static boolean isBuzz(long number){
        return number % 7 == 0 || number % 10 == 7;
    }

    public static boolean isDuck(long number){
        return String.valueOf(number).contains("0");
    }

    public static boolean isPalindromic(long number){
        String numStr = String.valueOf(number);
        return numStr.equals(new StringBuilder(numStr).reverse().toString());
    }

    public static boolean isGapful(long number){
        String str = String.valueOf(number);
        if (str.length() < 3) return false;

        int divisor = Integer.parseInt(str.charAt(0) + "" + str.charAt(str.length() - 1));
        return number % divisor == 0;
    }

    public static boolean isSpy(long number) {
        String numStr = String.valueOf(number);
        long sum = 0, product = 1;

        for (char c : numStr.toCharArray()){
            int digit = c -'0';
            sum += digit;
            product *= digit;
        }

        return sum == product;
    }

    public static boolean isSquare(long number){
        long sqrt = (long) Math.sqrt(number);
        return sqrt * sqrt == number;
    }

    public static boolean isSunny(long number){
        return isSquare(number + 1);
    }

    public static boolean isJumping(long number){
        if (number < 10) return true;

        String numStr = String.valueOf(number);
        for (int i = 0; i < numStr.length() - 1; i++){
            int diff = Math.abs(numStr.charAt(i) - numStr.charAt(i + 1));
            if (diff != 1) return false;
        }
        return true;
    }

    public static boolean isHappy(long number){
        Set<Long> seen = new HashSet<>();
        long current = number;

        while (current != 1 && !seen.contains(current)){
            seen.add(current);
            current = getSumOfSquares(current);
        }

        return current == 1;
    }

    public static boolean isSad(long number){
        return !isHappy(number);
    }

    private static long getSumOfSquares(long number){
        long sum = 0;
        long n = number;
        while (n > 0){
            long digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }

}
