import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private DigitalProduct product = new DigitalProduct("DIGI123","Windows 13 license", 800.00, 10.0);
    @Test
    void calculatePrice() {
        assertEquals(product.calculatePrice(),800.00);
    }
}