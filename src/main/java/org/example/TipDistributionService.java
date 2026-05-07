package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Сервис распределения чаевых.
 *
 * Правила округления: в копейках, округление вниз для платформы и ресторана,
 * остаток — курьеру (сумма долей должна равняться исходным чаевым).
 */
public class TipDistributionService {

    private static int PLATFORM_PERCENT = 5;

    private static int RESTAURANT_PERCENT = 10;

    private static int HARD_DELIVERY_BONUS_PERCENT = 15;

    /**
     * Распределить чаевые между участниками.
     *
     * @param tipAmount сумма чаевых в копейках
     * @param delivery информация о доставке
     * @return результат распределения
     */
    public DistributionResult distribute(long tipAmount, Delivery delivery) {
        if (tipAmount < 0) {
            throw new IllegalArgumentException("Чаевые не могут быть отрицательными: " + tipAmount);
        }

        if (delivery == null) {
            throw new IllegalArgumentException("Чаевые не могут быть null");
        }

        // доля платформы (5%, округление вниз)
        long platformTip = calculatePercent(tipAmount, PLATFORM_PERCENT);

        // доля ресторана (10% если участвует, иначе 0)
        long restaurantTip = 0;
        if (delivery.isRestaurantLoyaltyParticipant()) {
            restaurantTip = calculatePercent(tipAmount, RESTAURANT_PERCENT);
        }

        // доля курьера
        long courierTip = tipAmount - platformTip - restaurantTip;

        // если доставка сложная - даем бонус курьеру за счет платформы
        if (delivery.isHardDelivery()) {
            // бонус +15% от исходной суммы чаевых
            long bonus = calculatePercent(tipAmount, HARD_DELIVERY_BONUS_PERCENT);

            // проверим, что бонус не больше чем вся доля платформы
            long actualBonus = Math.min(bonus, platformTip);

            // Перераспределяем
            platformTip -= actualBonus;
            courierTip += actualBonus;
        }

        // проверим, что сумма равняется исходной
        long total = platformTip + courierTip + restaurantTip;
        if (total != tipAmount) {
            // если из за округления что-то не так, то отдаем остаток курьеру // (TODO)
            long diff = tipAmount - total;
            courierTip += diff;
        }

        return new DistributionResult(platformTip, courierTip, restaurantTip);
    }

    /**
     * Расчет процента от суммы с округлением вниз до целых копеек
     * @param amount сумма в копейках
     * @param percent процент
     * @return результат в копейках
     */
    private long calculatePercent(long amount, int percent) {
        BigDecimal result = BigDecimal.valueOf(amount)
                .multiply(BigDecimal.valueOf(percent))
                .divide(BigDecimal.valueOf(100), 0, RoundingMode.FLOOR);
        return result.longValue();
    }
}
