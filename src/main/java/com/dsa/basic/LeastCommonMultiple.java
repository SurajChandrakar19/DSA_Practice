package main.java.com.dsa.basic;

import java.util.Scanner;

//Least common multiple of two number suppose a = 2 b =5
//LCM is => 10
public class LeastCommonMultiple {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter two number to find least multiple of two number :- ");
        int a = scan.nextInt();
        int b = scan.nextInt();

        int res = findLCM(a,b);
        int res1 = findOptLCM(a, b);

        System.out.println("The least common multiple of " + a + "," + b + " is => " + res);
        System.out.println("The least common multiple of " + a + "," + b + " batter way is => " + res1);
    }

    public static int findLCM(int a, int b){
        int max = Math.max(a,b);

        while(true){
            if(max % a == 0 && max % b == 0){
                break;
            }
            max++;
        }
        return max;
    }

    public static int findOptLCM(int a, int b){
        return (a * b) / GCD_HCF.getGCD(a, b);
    }
}
