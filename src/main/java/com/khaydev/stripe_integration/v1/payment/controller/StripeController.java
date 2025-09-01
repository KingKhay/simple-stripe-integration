package com.khaydev.stripe_integration.v1.payment.controller;

import com.khaydev.stripe_integration.v1.payment.dto.StripeCheckoutRequest;
import com.khaydev.stripe_integration.v1.payment.dto.StripeCheckoutResponse;
import com.khaydev.stripe_integration.v1.payment.service.StripeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/v1/checkout")
@RequiredArgsConstructor
public class StripeController {

    private final StripeService stripeService;

    @PostMapping
    ResponseEntity<StripeCheckoutResponse> checkout(@RequestBody StripeCheckoutRequest stripeCheckoutRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(stripeService.checkout(stripeCheckoutRequest));
    }
}
