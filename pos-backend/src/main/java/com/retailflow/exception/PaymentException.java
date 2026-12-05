package com.retailflow.exception;

/**
 * Custom exception for payment-related operations
 */
public class PaymentException extends Exception {

    public PaymentException(String message) {
        super(message);
    }


}
