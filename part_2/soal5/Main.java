package part_2.soal5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String in1 = scanner.nextLine();
        String in2 = scanner.nextLine();

        System.out.println(in1.length() + in2.length());

        if (in1.compareTo(in2) >= 0) {
            System.out.println("yes");
        }else {
            System.out.println("no");
        }  
        
        System.out.println(
            in1.substring(0, 1).toUpperCase() + 
            in1.substring(1) +
            " " +
            in2.substring(0, 1).toUpperCase() +
            in2.substring(1) 
            );

        scanner.close();
    }
}
