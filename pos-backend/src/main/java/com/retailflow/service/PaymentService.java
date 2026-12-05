package com.retailflow.service;

import com.retailflow.exception.PaymentException;
import com.retailflow.exception.UserException;
import com.retailflow.payload.dto.PaymentDTO;
import com.retailflow.payload.request.PaymentInitiateRequest;
import com.retailflow.payload.request.PaymentVerifyRequest;
import com.retailflow.payload.response.PaymentInitiateResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentService {
    /**
     * Initiate a new payment (creates order with payment gateway)
     */
    PaymentInitiateResponse initiatePayment(PaymentInitiateRequest request) throws PaymentException;

    /**
     * Verify payment after gateway callback
     */
    PaymentDTO verifyPayment(PaymentVerifyRequest request) throws PaymentException;


    /**
     * Get all payments (admin)
     */
    Page<PaymentDTO> getAllPayments(Pageable pageable) throws UserException;




}
