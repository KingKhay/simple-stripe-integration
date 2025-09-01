package com.khaydev.stripe_integration.v1.payment.dto;

import java.math.BigDecimal;

public record StripeCheckoutProduct(
        String productName,
        Long quantity,
        BigDecimal amount
) {
}
