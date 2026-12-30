package main.java.com.dsa.basic;

import java.util.Scanner;

public class PrintAllPrimeNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter integer number to get all prime number till n:- ");
        int n = scan.nextInt();
        System.out.println("All prime number till n is:- ");
        printAllPrimeNumbers(n);
        printAllPrimeNumbersBatter(n);
        printAllPrimeNumbersMoreBatter(n);
        printAllPrimeNumbersExtraBatter(n);
    }

    public static void printAllPrimeNumbers(int n){
        for(int i = 2; i <= n; i++){
            if(FindPrimeNumber.batterIsPrime(i)){
                System.out.println(i);
            }
        }
    }

    public static void printAllPrimeNumbersBatter(int n){
        boolean[] prime = new boolean[n+1];
        for(int i = 2; i <= n; i++){
            if(prime[i] == false){
                for(int j = i * 2; j <= n; j = (j + i)){
                    prime[j] = true;
                }
            }
        }
        for (int i = 2; i <= n; i++){
            if(prime[i] == false){
                System.out.println(i);
            }
        }
    }

    public static void printAllPrimeNumbersMoreBatter(int n){
        boolean[] prime = new boolean[n+1];

        for(int i = 2; i <= n; i++){
            if(prime[i] == false){
                for(int j = (i * i); j <= n; j = (j + i)){
                    prime[j] = true;
                }
            }
        }

        for(int i = 2; i <= n; i++){
            if(prime[i] == false){
                System.out.println(i);
            }
        }
    }

    public static void printAllPrimeNumbersExtraBatter(int n){
        boolean[] prime = new boolean[n+1];

        for(int i = 2; i <= n/i; i++){
            if(prime[i] == false){
                for(int j = (i * i); j <= n; j = (j + i)){
                    prime[j] = true;
                }
            }
        }

        for(int i = 2; i <= n; i++){
            if(prime[i] == false){
                System.out.println(i);
            }
        }
    }
}
