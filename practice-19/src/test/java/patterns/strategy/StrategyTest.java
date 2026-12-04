package patterns.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class StrategyTest {
    private static final double EPS = 1e-9;

    @Test void standardAndExpressCosts() {
        assertEquals(50.0, new ShippingCostCalculator(new StandardShipping()).calculate(10), EPS);
        assertEquals(44.0, new ShippingCostCalculator(new ExpressShipping()).calculate(2), EPS);
    }

    @Test void pickupIsFree() {
        assertEquals(0.0, new ShippingCostCalculator(new PickupShipping()).calculate(100), EPS);
    }

    @Test void strategyCanBeSwappedAtRuntime() {
        ShippingCostCalculator calc = new ShippingCostCalculator(new StandardShipping());
        assertEquals(10.0, calc.calculate(2), EPS);
        calc.setStrategy(new ExpressShipping());
        assertEquals(44.0, calc.calculate(2), EPS);
    }
}
