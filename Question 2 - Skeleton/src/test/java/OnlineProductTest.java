import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OnlineProductTest {

    private OnlineProduct onlineProduct;

    @BeforeEach
    void setUp() {

        onlineProduct = new OnlineProduct("ONL123","Acer Laptop", 1000.00, 10.0,0);
    }

    @Test

    void getDeliveryRegion() {
        assertEquals(onlineProduct.getDeliveryRegion(),0);
    }

    @Test
    void setDeliveryRegion() {
        onlineProduct.setDeliveryRegion(2);
        assertEquals(onlineProduct.getDeliveryRegion(),2);
    }
    @Test
    void calculatePrice() {
        assertEquals(onlineProduct.calculatePrice(), 1100);
        onlineProduct.setDeliveryRegion(1);
        assertEquals(onlineProduct.calculatePrice(), 1155);
        onlineProduct.setDeliveryRegion(2);
        assertEquals(onlineProduct.calculatePrice(), 1188);
        onlineProduct.setDeliveryRegion(3);
        assertEquals(onlineProduct.calculatePrice(), 1150);
    }


}