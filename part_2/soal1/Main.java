package part_2.soal1;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BigInteger input = scanner.nextBigInteger();
        int isBiggerThanLong = input.compareTo(new BigInteger(String.valueOf(Long.MAX_VALUE))) ;
        
        if(isBiggerThanLong == 1) {
            System.out.println("N can't be fitted anywhere");
            scanner.close();
            return;
        }

        long inputLong = input.longValue();

        if(inputLong < Byte.MAX_VALUE) {
            System.out.println("* byte");
        }


        if(inputLong < Short.MAX_VALUE) {
            System.out.println("* short");
        }


        if(inputLong < Integer.MAX_VALUE) {
            System.out.println("* int");
        }

        System.out.println("* long");
        
        scanner.close();
    }
}
