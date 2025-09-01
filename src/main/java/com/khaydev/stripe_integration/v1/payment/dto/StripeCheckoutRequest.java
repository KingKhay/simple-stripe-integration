package com.khaydev.stripe_integration.v1.payment.dto;

import java.util.List;

public record StripeCheckoutRequest(
        List<StripeCheckoutProduct> products,
        String currency
) {
}
