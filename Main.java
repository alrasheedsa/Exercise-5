package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);


//--------------------------------------------------------------------------------------------------------------------------------
        // Q1 take 3 numbers from user then assign values in x,y,z then call smallestNumber to check which is smaller by 'IF ELSE'
        System.out.println("Enter the first number: ");
        double x=sc.nextInt();

        System.out.println("Enter the second number: ");
        double y= sc.nextInt();

        System.out.println("Enter the third number: ");
        double z= sc.nextInt();
        smallestNumber(x,y,z);
//------------------------------------------------------------------------------------------
        //Q2 take number from user then save it into 'number' then call checkNumber to check
        System.out.println("Enter number to check if positive or negative:");
        int number = sc.nextInt();
        checkNumber(number);
//-------------------------------------------------------------------------------------------
        //Q3 take password from user by some cnditions, then save it into password
        // then check if is valid or not by calling class validPassword which return True or false
        // then back to main to print result

        System.out.println("Please enter your password:");
        String password = sc.next();

        if (validPassword(password)){
            System.out.println("Valid password");
        } else System.out.println("Invalid password");
    }

    public static void smallestNumber(double x, double y, double z) {


        if (x < y && x<z) {
            System.out.println("the smallest: "+ x);
        } else if (y<x && y<z) {
            System.out.println("the smallest: "+ y);
        } else  System.out.println("the smallest: "+ y);


    }
    public static void checkNumber(int number){
        if (number<0) {
            System.out.println("The number entred is Negative");
        } else if (number==0){
            System.out.println("The number entred is Zero");
        } else System.out.println("The number entred is Positive");
    }
    public static boolean validPassword (String password){
        boolean flag = false;
        int countDigits = 0;
        if(password.length()<8){
            System.out.println("The password must contain 8 Digits");
            return false;
        }

        for (int i =0 ; i<password.length(); i++)
        {
        char p= password.charAt(i);

        if (p>='a' && p<= 'z') {
            flag=true;
        } else if (p>='0' && p<='9'){
            flag=true;
            countDigits++;
        } else {
            System.out.println("ERROR on your password may contain character not Allowed");
            return false;
        }

        }

        if(countDigits<2){
            System.out.println("ERROR your password doesn't have at least two digits");
            return false;
        }
        return flag;


    }
}
