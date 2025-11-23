package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int[] vect;
        int n, count = 0;

        System.out.print("How many numbers will you type? ");
        n = sc.nextInt();

        if (n <=0 ) {
            System.out.println("Error: The number provided is not valid.");
        } else {
            vect = new int[n];
            System.out.println("------------------");
            for (int i=0; i< vect.length; i++) {
                System.out.print("Enter a number: ");
                vect[i] = sc.nextInt();
            }

            System.out.println("------------------");
            System.out.println("Even numbers:");
            for (int i=0; i< vect.length; i++) {
                if (vect[i] % 2 == 0) {
                    System.out.print("  " + vect[i]);
                    count++;
                }
            }
            System.out.println();
            System.out.print("Number of pairs = " + count);
        }

        sc.close();
    }
}
