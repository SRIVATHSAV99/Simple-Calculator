package com.sriranga.calculator.exceptions;

public class InvalidOperatorException extends RuntimeException {

    public InvalidOperatorException() {
        super("Invalid operator. Use +, -, *, /");
    }
}