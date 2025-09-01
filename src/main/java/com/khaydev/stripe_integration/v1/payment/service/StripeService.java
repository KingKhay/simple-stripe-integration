package com.khaydev.stripe_integration.v1.payment.service;

import com.khaydev.stripe_integration.v1.payment.dto.StripeCheckoutProduct;
import com.khaydev.stripe_integration.v1.payment.dto.StripeCheckoutRequest;
import com.khaydev.stripe_integration.v1.payment.dto.StripeCheckoutResponse;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

/**
 * Service to handle Stripe payment processing.
 */
@Service
public class StripeService {

    @Value("${stripe.secret.key}")
    private String stripeSecretKey;

    private final Logger logger = Logger.getLogger(StripeService.class.getName());

    /**
     * Initializes the Stripe API with the secret key.
     */
    public StripeCheckoutResponse checkout(StripeCheckoutRequest stripeCheckoutRequest) {

        Stripe.apiKey = stripeSecretKey;
        SessionCreateParams.Builder paramsBuilder = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("https://google.com")
                .setCancelUrl("https://docs.stripe.com");

        for(StripeCheckoutProduct product : stripeCheckoutRequest.products()){
            SessionCreateParams.LineItem.PriceData.ProductData productData = SessionCreateParams.LineItem.PriceData.ProductData.builder()
                    .setName(product.productName())
                    .build();

            SessionCreateParams.LineItem.PriceData priceData = SessionCreateParams.LineItem.PriceData.builder()
                    .setCurrency(stripeCheckoutRequest.currency() == null ? "USD" : stripeCheckoutRequest.currency())
                    .setUnitAmount(product.amount().longValue() * 100)
                    .setProductData(productData)
                    .build();

            SessionCreateParams.LineItem lineItem = SessionCreateParams.LineItem.builder()
                    .setQuantity(product.quantity())
                    .setPriceData(priceData)
                    .build();

            paramsBuilder.addLineItem(lineItem);
        }
        try {
            Session session = Session.create(paramsBuilder.build());
            return new StripeCheckoutResponse(
                    "Checkout Creation Successful",
                    "OK",
                    session.getId(),
                    session.getUrl()
            );
        } catch(StripeException exception){
            logger.warning("exception occurred while creating checkout");
            logger.warning("Details: " + exception.getMessage());
            throw new IllegalStateException(exception.getMessage());
        }
    }
}
