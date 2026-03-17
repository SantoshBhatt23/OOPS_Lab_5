package ques2;

import java.util.Scanner;


public class HexaCheck {
    public static void main(String args[]) {
        System.out.println("Enter the number: ");
        Scanner input = new Scanner(System.in);
        String num = input.nextLine();

        //check the number if it is hexadecimal:
        try{
            for(int i = 0 ; i<num.length() ; i++){
                char ch = num.charAt(i);
                if((ch>='A'&&ch<='F')||(ch>='0'&&ch<='9')) ;
                else throw new HexaDecimalNumberInvalidException("The number entered is not HDC ");
            }
            System.out.println("The number entered is a hexadecimal number!");
        }
        catch(HexaDecimalNumberInvalidException ex){
            ex.printStackTrace();
        }
        System.out.println("Input Number: "+num);
        input.close();
    }
}
