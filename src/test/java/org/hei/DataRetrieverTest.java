package org.hei;

import org.junit.Test;
import static org.junit.Assert.*;

public class DataRetrieverTest {

    @Test
    public void testCategory() {
        Category cat = new Category(1, "Informatique");
        assertEquals(1, cat.id);
        assertEquals("Informatique", cat.name);
    }

    @Test
    public void testProduct() {
        Category cat = new Category(1, "Informatique");
        Product prod = new Product(1, "Laptop", java.time.Instant.now(), cat);
        assertEquals("Informatique", prod.getCategoryName());
    }
}