package org.example;

import java.math.BigDecimal;

public class DistributionResult {

    // доля платформы
    private final long platformTipAmount;

    //доля курьера
    private final long courierTipAmount;

    // доля ресторана
    private final long restaurantTipAmount;

    public DistributionResult(long platformTipAmount, long courierTipAmount, long restaurantTipAmount) {
        this.platformTipAmount = platformTipAmount;
        this.courierTipAmount = courierTipAmount;
        this.restaurantTipAmount = restaurantTipAmount;
    }

    public long getPlatformTipAmount() {
        return platformTipAmount;
    }

    public long getCourierTipAmount() {
        return courierTipAmount;
    }

    public long getRestaurantTipAmount() {
        return restaurantTipAmount;
    }
}