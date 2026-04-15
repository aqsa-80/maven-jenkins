package org.example;
import java.util.Scanner;
public class palindrome {
        public static void main(String[] args) {
            int num, reversed = 0, remainder, original;

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            num = sc.nextInt();

            original = num;

            while (num != 0) {
                remainder = num % 10;
                reversed = reversed * 10 + remainder;
                num = num / 10;
            }

            if (original == reversed) {
                System.out.println("Palindrome number");
            } else {
                System.out.println("Not a palindrome");
            }
        }
    }
