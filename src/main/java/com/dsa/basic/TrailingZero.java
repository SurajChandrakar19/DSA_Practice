package main.java.com.dsa.basic;

import java.util.Scanner;

public class TrailingZero {

    public static int getTrailingZeroOf(int n){
        int res = 0;
        int pow5 = 5;

        while(n >= pow5){
            res = res + (n/pow5);
            pow5 = pow5 * 5;
        }
        return res;
    }

    public static int getTrailingZeroRec(int n, int pow5, int res){
        if(pow5 >= n){
            return res + (n/pow5);
        }
        return getTrailingZeroRec(n, (pow5*5), res + (n/pow5));
    }


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter integer number to get trailing zero of n:- ");
        int n = scan.nextInt();

        int res = getTrailingZeroOf(n);
        int res1 = getTrailingZeroRec(n,5,0);

        System.out.println("Trailing zero of " + n + " is:- " + res);
        System.out.println("Trailing zero of " + n + " using recursion is:- " + res1);
    }
}
