import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product("AABB123","Acer Laptop", 1000.00, 10.0);
    }

    @org.junit.jupiter.api.Test
    void getId() {
        assertEquals(product.getId(),"AABB123");
    }

    @org.junit.jupiter.api.Test
    void setId() {
        product.setId("TEST123");
        assertEquals(product.getId(),"TEST123");
    }


    @Test
    void calculatePrice() {
        assertEquals(product.calculatePrice(),1100.00);
    }

    @Test
    void setName() {
        product.setId("Test Laptop");
        assertEquals(product.getId(),"Test Laptop");
    }

    @Test
    void setPrice() {
        product.setPrice(999);
        assertEquals(product.getPrice(),999);
    }

    @Test
    void setProfit() {
        product.setProfit(15);
        assertEquals(product.getProfit(),15);
    }

    @Test
    void getName() {
        assertEquals(product.getName(),"Acer Laptop");
    }

    @Test
    void getPrice() {
        assertEquals(product.getPrice(),1000.00);
    }

    @Test
    void getProfit() {
        assertEquals(product.getProfit(),10.0);
    }
}