package main.java.com.dsa.basic;

import java.util.Scanner;

public class SumOfFirstNNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give input for sum of first n numbers");
        int n = scanner.nextInt();
        while( n <= 0){
            System.out.println("input is <0 please enter again");
            n = scanner.nextInt();
        }

//        long result = getWorstCaseResult(n);
        long result1 = batterWayResult(n);

//        System.out.println(result);
        System.out.println(result1);

    }

    public static long getWorstCaseResult(int n){
        long sume = 0;
        for(long i = 0; i <= n; i ++){
//            System.out.println(i);
            sume += i;
        }
        return sume;
    }

    public static long batterWayResult(long n){
        return (( n *(n+1)) / 2);

    }
}
