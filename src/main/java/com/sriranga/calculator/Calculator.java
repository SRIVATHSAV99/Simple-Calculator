package com.sriranga.calculator;

import com.sriranga.calculator.exceptions.DivideByZeroException;
import com.sriranga.calculator.exceptions.InvalidOperatorException;

public class Calculator {
    public double calculate(double a, double b, String operator){
        if(operator==null || operator.trim().isEmpty()){
            throw new InvalidOperatorException();
        }
        else if(operator.equals("+")){
            return a+b;
        }
        else if(operator.equals("-")){
            return a-b;
        }
        else if(operator.equals("*")){
            return a*b;
        }
        else if(operator.equals("/")){
            if(b==0){
                throw new DivideByZeroException();
            }
            return a/b;
        }
        else{
            return 0;
        }
        
        
    }
}
