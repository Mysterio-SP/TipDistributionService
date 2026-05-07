package org.example;

/**
 * DTO для информации о доставке
 */
public class Delivery {

    private Long orderId;

    private Long courierId;

    private Long restaurantId;

    private boolean isHardDelivery;

    private boolean isRestaurantLoyaltyParticipant;

    public Delivery(
            Long orderId,
            Long courierId,
            Long restaurantId,
            boolean isHardDelivery,
            boolean isRestaurantLoyaltyParticipant
    ) {
        this.orderId = orderId;
        this.courierId = courierId;
        this.restaurantId = restaurantId;
        this.isHardDelivery = isHardDelivery;
        this.isRestaurantLoyaltyParticipant = isRestaurantLoyaltyParticipant;
    }

    public boolean isHardDelivery() {
        return isHardDelivery;
    }

    public boolean isRestaurantLoyaltyParticipant() {
        return isRestaurantLoyaltyParticipant;
    }
}