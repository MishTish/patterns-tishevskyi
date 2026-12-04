package patterns.revisit;

import java.util.*;

// --- Simple Factory ---
class PricingStrategyFactory {
    private final Map<String, PricingStrategy> strategies =
            Map.of("vip", new VipPricing(), "regular", new RegularPricing());
    private final PricingStrategy fallback = new RegularPricing(); // legacy behavior: unknown type = full price

    PricingStrategy forType(String type) {
        return strategies.getOrDefault(type, fallback);
    }
}
