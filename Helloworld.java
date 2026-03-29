import packages.calculator.AdvancedCalculator;
import packages.calculator.Calculator;

public class Helloworld {
    public static void main(String args[]) {

        int varOne = 3;
        int varTwo = 4;
        int varResult = varOne + varTwo;

        float data = 3.14f;
        double datum = 1.543;
        System.out.printf("Hello World %d %f %f\n", varResult, data, datum);

        // Rnage is from -2^(n-1) to 2^(n-1) - 1
        byte byteMin = -128;
        byte byteMax = 127;

        short shortMin = -32768;
        short shortMax = 32767;

        int intMin = -2147483648;
        int intMax = 2147483647;

        long longMin = -9223372036854775808L;
        long longMax = 9223372036854775807L;

        System.out.printf("Byte Min: %d, Byte Max: %d\n", byteMin, byteMax);
        System.out.printf("Short Min: %d, Short Max: %d\n", shortMin, shortMax);
        System.out.printf("Int Min: %d, Int Max: %d\n", intMin, intMax);
        System.out.printf("Long Min: %d, Long Max: %d\n", longMin, longMax);

        boolean trueVal = true;
        boolean falsyValue = false;

        char X = 'X';
        System.out.printf("Character: %c %b %b", X, trueVal, falsyValue);

        Calculator cal = new Calculator();
        cal.add(2, 3);

        AdvancedCalculator advCal = new AdvancedCalculator();
        advCal.pow(2, 3);

    }
}

/**
 * 
 * 
 * Variables
 * Int -> bytes, short, int,long
 * Float -> float, double
 * Char -> char
 * Boolean -> boolean
 * 
 */
