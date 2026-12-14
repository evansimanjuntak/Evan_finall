package com.example.finallexam;

import com.example.finallexam.model.Product;
import com.example.finallexam.model.User;
import com.example.finallexam.model.WishlistItem;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ExampleUnitTest {

    @Test
    public void testUserModel() {
        User user = new User("john_doe", "john@example.com", "pass123", "John Doe");
        assertEquals("john_doe", user.getUsername());
        assertEquals("john@example.com", user.getEmail());
        assertEquals("pass123", user.getPassword());
        assertEquals("John Doe", user.getFullName());
    }

    @Test
    public void testProductModelAndWishlistFlag() {
        Product product = new Product(101, "Smartphone Pro", "Gadget", 8500.00, "Flagship phone", "ic_gadget");
        assertEquals(101, product.getId());
        assertEquals("Smartphone Pro", product.getName());
        assertEquals("Gadget", product.getType());
        assertEquals(8500.00, product.getPrice(), 0.001);
        assertFalse(product.isInWishlist());

        product.setInWishlist(true);
        assertTrue(product.isInWishlist());
    }

    @Test
    public void testWishlistItemModel() {
        Product product = new Product(202, "Running Shoes", "Fashion", 1800.00, "Sports shoes", "ic_fashion");
        WishlistItem wishlistItem = new WishlistItem(1, 5, 202, product, "2026-12-14 10:00:00");

        assertEquals(1, wishlistItem.getId());
        assertEquals(5, wishlistItem.getUserId());
        assertEquals(202, wishlistItem.getProductId());
        assertEquals(product, wishlistItem.getProduct());
        assertEquals("Running Shoes", wishlistItem.getProduct().getName());
    }
}
