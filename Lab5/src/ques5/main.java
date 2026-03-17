package ques5;

import java.util.Scanner;

public class main {
    static float calcTax(float grossPay){
        return 0.15f*grossPay;
    }
    static int calcNetPay(int n){
        return n*12;
    }
    public static void main(String[]args){
        System.out.println("Enter your gross pay: ");
        Scanner sc = new Scanner(System.in);
        float grossPay = sc.nextFloat();
        float tax = calcTax(grossPay);
        System.out.println("Tax on gross pay: "+tax);
        System.out.println("---------------------");
        System.out.println("Enter number of hours worked: ");
        int n = sc.nextInt();
        int NetPay = calcNetPay(n);
        System.out.println("Net pay : "+NetPay);
    }
}
