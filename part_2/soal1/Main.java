package part_2.soal1;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        // https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html
        try (Scanner scanner = new Scanner(System.in)) {

            while (true) {

                BigInteger input = scanner.nextBigInteger();
                int isBiggerThanLong = input.compareTo(new BigInteger(String.valueOf(Long.MAX_VALUE)));

                if (isBiggerThanLong == 1) {
                    System.out.println(input + " can't be fitted anywhere");
                    continue;
                }

                long inputLong = input.longValue();
                System.out.println(inputLong + " can be fitted in:");
                if (inputLong >= Byte.MIN_VALUE && inputLong <= Byte.MAX_VALUE) {
                    System.out.println("* byte");
                }

                if (inputLong >= Short.MIN_VALUE && inputLong <= Short.MAX_VALUE) {
                    System.out.println("* short");
                }

                if (inputLong >= Integer.MIN_VALUE && inputLong <= Integer.MAX_VALUE) {
                    System.out.println("* int");
                }

                System.out.println("* long");
            }

        }
    }
}
