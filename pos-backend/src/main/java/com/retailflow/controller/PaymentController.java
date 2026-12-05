package com.retailflow.controller;

import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import com.retailflow.domain.PaymentGateway;
import com.retailflow.exception.UserException;
import com.retailflow.modal.PaymentOrder;
import com.retailflow.modal.User;
import com.retailflow.payload.response.PaymentLinkResponse;
import com.retailflow.service.PaymentService;
import com.retailflow.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final UserService userService;


//    @PostMapping("/create")
//    public ResponseEntity<PaymentLinkResponse> createPaymentLink(
//            @RequestHeader("Authorization") String jwt,
//            @RequestParam Long planId,
//            @RequestParam PaymentGateway paymentMethod) throws UserException, RazorpayException, StripeException {
//
//
//            User user = userService.getUserFromJwtToken(jwt);
//
//
//
//            PaymentLinkResponse paymentLinkResponse =
//                    paymentService.initiatePayment(user, planId, paymentMethod);
//            return ResponseEntity.ok(paymentLinkResponse);
//
//
//    }



//    @PatchMapping("/proceed")
//    public ResponseEntity<Boolean> proceedPayment(
//            @RequestParam String paymentId,
//            @RequestParam String paymentLinkId) throws Exception {
//
//            PaymentOrder paymentOrder = paymentService.
//                    getPaymentOrderByPaymentId(paymentLinkId);
//            Boolean success = paymentService.ProceedPaymentOrder(
//                    paymentOrder,
//                    paymentId, paymentLinkId);
//            return ResponseEntity.ok(success);
//
//    }


}
