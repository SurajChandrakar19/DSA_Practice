package main.java.com.dsa.basic;

import java.util.Scanner;

//Find prime number of n
// prime number example :- 2, 3, 5, 7, 11, 13..........
public class FindPrimeNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter integer to find is prime number or not:- ");
        int n = scan.nextInt();
        boolean res = isPrime(n);
        boolean res1 = batterIsPrime(n);
        System.out.println("Then number of " + n + " is prime:- " + res);
        System.out.println("Then number of " + n + " is prime in a batter way result :- " + res1);

    }

    public static boolean isPrime(int n){
        for(int i = 2; i <= n/2; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }

    public static boolean batterIsPrime(int n){
        if(n <= 1){
            return false;
        }

        if( n == 2 || n == 3 || n == 5){
            return true;
        }

        if( n % 2 == 0 || n % 3 == 0){
            return false;
        }

        for(int i = 5; i <= (n/i); i = i+6 ){

            if(n % i == 0 || n % (i+2) == 0){
                return false;
            }
        }
        return true;
    }
}
