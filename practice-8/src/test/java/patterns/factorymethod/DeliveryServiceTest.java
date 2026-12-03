package patterns.factorymethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeliveryServiceTest {
    @Test void courierServiceCreatesCourierDelivery() {
        assertEquals("Доставщик доставляє A1", new CourierDeliveryService().deliver("A1"));
    }

    @Test void lockerServiceCreatesLockerDelivery() {
        assertEquals("Шкаф містить B2", new LockerDeliveryService().deliver("B2"));
    }

    @Test void newTypeAddedWithoutTouchingExistingClasses() {
        DeliveryService drone = new DeliveryService() {
            @Override protected Delivery createDelivery() { return id -> "Дрон доставляє " + id; }
        };
        assertEquals("Дрон доставляє C3", drone.deliver("C3"));
    }
}
