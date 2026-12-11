import java.util.Arrays;

public class ArrayPlusOneLeetcode {

    public static void main(String[] args) {


        System.out.println("Testing");
    }

    public int[] plusOne(int[] digits) {

        for (int i = digits.length - 1; i >= 0; i--) {

            digits[i] += 1;

            if (digits[i] < 10) {

                return digits;

            }

            digits[i] = 0;

        }
        if (digits[digits.length + 1] > 10) {

            digits[0] = 1;

        }

    }