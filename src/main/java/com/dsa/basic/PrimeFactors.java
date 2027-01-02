package main.java.com.dsa.basic;

//Find prime factor of n=40
//2*2*2*5
//all composite number will always factor of prime number only

import java.util.Scanner;

public class PrimeFactors {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter any integer value to get prime factors ");
        int n = scan.nextInt();

        System.out.println("This is the prime factor of n " + n);
        printPrimeFactors(n);
        System.out.println("This is also prime factors of n in a batter way " + n);
        printPrimeFactorsBatterWay(n);
    }

    public static void printPrimeFactors(int n){
        int i = 2;
        while(n > 1){
            while ((n%i) == 0){
                System.out.println(i);
                n = n / i;
            }
            i++;
        }
    }

    public static void printPrimeFactorsBatterWay(int n){
        int i = 2;
        while(i <= (n/i)){
            while ((n%i) == 0){
                System.out.println(i);
                n = n / i;
            }
            i++;
        }
        if(n > 1){
            System.out.println(n);
        }
    }
}
