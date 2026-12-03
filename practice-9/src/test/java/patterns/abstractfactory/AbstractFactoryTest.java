package patterns.abstractfactory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

class AbstractFactoryTest {
    @Test void emailFamilyFormatsAndSendsAsEmail() {
        List<String> log = new ArrayList<>();
        new NotificationClient(new EmailFactory(log)).notify("Привіт");
        assertEquals(List.of("EMAIL> Тема: Сповіщення | Привіт"), log);
    }

    @Test void smsFamilyFormatsAndSendsAsSms() {
        List<String> log = new ArrayList<>();
        new NotificationClient(new SmsFactory(log)).notify("Це повідомлення точно довше двадцяти символів");
        assertEquals(List.of("SMS> Це повідомлення точн..."), log);
    }

    @Test void factoryProducesMatchingFamily() {
        MessagingFactory f = new SmsFactory(new ArrayList<>());
        assertInstanceOf(SmsFormatter.class, f.createFormatter());
        assertInstanceOf(SmsSender.class, f.createSender());
    }
}
