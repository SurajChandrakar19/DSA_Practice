package main.java.com.dsa.basic;

import java.util.Scanner;

public class FactorialOfN {

//    Iapproach
    public static long getFactorial(int n){
        long ans = 1;

        while(n > 0){
            ans = n * ans;
            n--;
        }

        return ans;
    }

//    Recursion Approach
    public static long getFactorialRec(long n ){
        if(n == 1){
            return n;
        }
        return getFactorialRec(n - 1) * n;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter any integer number to get factorial :- ");

        int n = scan.nextInt();

        long ans = getFactorial(n);
        long ans1 = getFactorialRec(n);

        System.out.println("The factorial of " + n + " is :- " + ans);
        System.out.println("The factorial of " + n + " using recursion is :- " + ans1);
    }
}
