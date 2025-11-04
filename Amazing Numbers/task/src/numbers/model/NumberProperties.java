package numbers.model;

import numbers.service.PropertyChecker;

import java.text.NumberFormat;
import java.util.*;
import java.util.stream.Collectors;

public class NumberProperties {
    private final long number;
    private final boolean even;
    private final boolean odd;
    private final boolean buzz;
    private final boolean duck;
    private final boolean palindromic;
    private final boolean gapful;
    private final boolean spy;
    private final boolean square;
    private final boolean sunny;
    private final boolean jumping;
    private final boolean happy;
    private final boolean sad;
    private static final NumberFormat NUMBER_FORMAT = NumberFormat.getInstance(Locale.US);

    public NumberProperties(long number) {
        this.number = number;
        this.even = PropertyChecker.isEven(number);
        this.odd = PropertyChecker.isOdd(number);
        this.buzz = PropertyChecker.isBuzz(number);
        this.duck = PropertyChecker.isDuck(number);
        this.palindromic = PropertyChecker.isPalindromic(number);
        this.gapful = PropertyChecker.isGapful(number);
        this.spy = PropertyChecker.isSpy(number);
        this.square = PropertyChecker.isSquare(number);
        this.sunny = PropertyChecker.isSunny(number);
        this.jumping = PropertyChecker.isJumping(number);
        this.happy = PropertyChecker.isHappy(number);
        this.sad = PropertyChecker.isSad(number);
    }

    public String toDetailedString() {
        return String.format(
                "Properties of %s%n" +
                "        even: %b%n" +
                "         odd: %b%n" +
                "        buzz: %b%n" +
                "        duck: %b%n" +
                " palindromic: %b%n" +
                "      gapful: %b%n" +
                "         spy: %b%n" +
                "      square: %b%n" +
                "       sunny: %b%n" +
                "     jumping: %b%n" +
                "       happy: %b%n" +
                "         sad: %b%n" ,
                formatNumber(number), even,
                odd, buzz, duck, palindromic, gapful, spy, square, sunny,
                jumping, happy, sad
        );
    }

    public String toCompactString() {
        List<String> props = Arrays.asList(
                isEven() ? "even" : null,
                isOdd() ? "odd" : null,
                isBuzz() ? "buzz" : null,
                isDuck() ? "duck" : null,
                isPalindromic() ? "palindromic" : null,
                isGapful() ? "gapful" : null,
                isSpy() ? "spy" : null,
                isSquare() ? "square" : null,
                isSunny() ? "sunny" : null,
                isJumping() ? "jumping" : null,
                isHappy() ? "happy" : null,
                isSad() ? "sad" : null

        );

        String properties = props.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.joining(", "));

        return  String.format("%15s is %s", formatNumber(number), properties);
    }

    private String formatNumber(long number){
        return NUMBER_FORMAT.format(number);
    }

    // Getters
    public long getNumber() {return number;}
    public boolean isEven() {return even;}
    public boolean isOdd() {return odd;}
    public boolean isBuzz() {return buzz;}
    public boolean isDuck() {return duck;}
    public boolean isPalindromic() {return palindromic;}
    public boolean isGapful() {return gapful;}
    public boolean isSpy() {return spy;}
    public boolean isSquare() {return square;}
    public boolean isSunny() {return sunny;}
    public boolean isJumping() {return jumping;}
    public boolean isHappy() {return happy;}
    public boolean isSad() {return sad;}

}
