package main.java.com.dsa.basic;

import java.util.Scanner;

// Given two numbers Calculate The
// Greatest Common Divisor(GCD)
// or the
// Highest Common Factor(HCF)
// for example a = 20 and b = 15
// a = 20 => 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20
// b = 15 => 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15
// Step 1 perfectly divisible or factor
// a is => 1,2,4,5,10,20
// b is => 1,3,5,15
// Step 2 get both common remain remove it
//a => 1,5
//b => 1,5
//Step 3 find GCD and HCF
// 5
public class GCD_HCF {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter two number to get GCD space separate :- ");
        int a = scan.nextInt();
        int b = scan.nextInt();

        int min = Math.min(a,b);
        int res = getGCD(min, a, b);
        int resBatter = getGCDByEucAl(a, b);
        int resMoreBatter = getGCDGabAl(a, b);

        System.out.println("GCD of " + a + " ans " + b + " is :- " + res);
        System.out.println("GCD of " + a + " ans " + b + " is batter way :- " + resBatter);
        System.out.println("GCD of " + a + " ans " + b + " is more batter way :- " + resMoreBatter);
    }
// bruteforce approach
    public static int getGCD(int min, int a, int b){
        for(int i = min; i >= 1; i--){
            if(a % i == 0 && b % i == 0){
                return i;
            }
        }
        return 0;
    }

//    batter from bruteforce
    public static int getGCDByEucAl(int a, int b){

        while (a != b){
            if(a >= b){
                a = a - b;
            }else{
                b = b - a;
            }
        }
        return a;
    }

//    in a more batter way
    public static int getGCDGabAl(int a, int b){

        while (a != 0 && b != 0){
            if(a >= b){
                a = a % b;
            }else {
                b = b % a;
            }
        }
        return a != 0 ? a : b;
    }
}
