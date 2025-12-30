package com.sriranga.calculator;

import com.sriranga.calculator.exceptions.DivideByZeroException;
import com.sriranga.calculator.exceptions.InvalidOperatorException;
import java.util.Scanner;


public class Main{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double a=sc.nextDouble();
        String operator=sc.next();
        double b=sc.nextDouble();

        Calculator calculator=new Calculator();
         try {
             double result= calculator.calculate(a, b, operator);
             System.out.println("Result"+ result);
         } 
         catch (DivideByZeroException  e) {
            System.out.println(e.getMessage());
         }
         catch(InvalidOperatorException e){
            System.out.println(e.getMessage());
         }
         sc.close();
    }
}