package com.eventPlatform.payment_service.strategy;

import com.eventPlatform.payment_service.enums.PaymentMode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentStrategyFactory {
    private final CardPaymentStrategy cardPaymentStrategy;
    private final UPIPaymentStrategy upiPaymentStrategy;
    private final NBPaymentStrategy nbPaymentStrategy;

    public PaymentStrategy getStrategy(PaymentMode mode){
        return switch (mode){
            case UPI -> upiPaymentStrategy;
            case CARD -> cardPaymentStrategy;
            case NET_BANKING -> nbPaymentStrategy;
        };
    }
}
