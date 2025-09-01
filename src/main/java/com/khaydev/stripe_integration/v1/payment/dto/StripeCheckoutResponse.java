package com.khaydev.stripe_integration.v1.payment.dto;

public record StripeCheckoutResponse(
        String message,
        String status,
        String sessionId,
        String sessionUrl
) {
}
