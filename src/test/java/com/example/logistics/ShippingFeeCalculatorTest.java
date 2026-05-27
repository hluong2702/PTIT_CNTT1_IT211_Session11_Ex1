package com.example.logistics;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void shouldCalculateFeeWhenWeightLessThanOrEqualOneAndDistanceLessThanTen() {
        double fee = calculator.calculateFee(1.0, 8.0);

        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void shouldCalculateFeeWhenWeightGreaterThanOneIntegerAndDistanceBetweenTenAndFifty() {
        double fee = calculator.calculateFee(3.0, 20.0);

        assertThat(fee).isEqualTo(170000);
    }

    @Test
    void shouldRoundUpFractionalWeightAndApplyDistanceFeeWhenDistanceAtLeastFifty() {
        double feeForOnePointFiveKg = calculator.calculateFee(1.5, 60.0);
        double feeForTwoPointThreeKg = calculator.calculateFee(2.3, 55.0);

        assertThat(feeForOnePointFiveKg).isEqualTo(300000);
        assertThat(feeForTwoPointThreeKg).isEqualTo(290000);
    }

    @Test
    void shouldApplyCorrectRulesAtDistanceBoundariesTenAndFifty() {
        double feeAtTenKm = calculator.calculateFee(1.0, 10.0);
        double feeAtFiftyKm = calculator.calculateFee(1.0, 50.0);

        assertThat(feeAtTenKm).isEqualTo(100000);
        assertThat(feeAtFiftyKm).isEqualTo(250000);
    }

    @Test
    void shouldThrowExceptionForInvalidInput() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");

        assertThatThrownBy(() -> calculator.calculateFee(1, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}
