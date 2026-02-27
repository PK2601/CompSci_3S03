package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class GeneratedAiAdditionalTest {

    private static final double EPS = 1e-9;

    // =========================================================
    // Baseline tests (from Q5(a) original file)
    // =========================================================

    @Test
    void applyDiscount_student10_gives10PercentOff() {
        DiscountService ds = new DiscountService();
        assertEquals(90.0, ds.applyDiscount(100.0, "STUDENT10"), EPS);
    }

    @Test
    void applyDiscount_blankCode_returnsSubtotal() {
        DiscountService ds = new DiscountService();
        assertEquals(50.0, ds.applyDiscount(50.0, "   "), EPS);
    }

    @Test
    void paymentValidator_card_isValid() {
        PaymentValidator pv = new PaymentValidator();
        assertTrue(pv.isPaymentMethodValid("card"));
    }

    @Test
    void paymentValidator_null_isInvalid() {
        PaymentValidator pv = new PaymentValidator();
        assertFalse(pv.isPaymentMethodValid(null));
    }

    @Test
    void pricingService_subtotal_sumsItemTotals() {
        Order order = new Order();
        order.addItem(new OrderItem("A", 2, 5.0));   // 10
        order.addItem(new OrderItem("B", 1, 7.5));   // 7.5

        PricingService ps = new PricingService();
        assertEquals(17.5, ps.calculateSubtotal(order), EPS);
    }

    @Test
    void pricingService_tax_is20PercentForPositiveSubtotal() {
        PricingService ps = new PricingService();
        assertEquals(20.0, ps.calculateTax(100.0), EPS);
    }

    @Test
    void orderService_validPayment_setsPaid_andReturnsDiscountPlusTax() {
        Order order = new Order();
        order.addItem(new OrderItem("Item", 1, 100.0));

        OrderService os = new OrderService();
        double total = os.processOrder(order, "STUDENT10", "card");

        // subtotal=100; STUDENT10 => 90; tax=18; total=108
        assertEquals(108.0, total, EPS);
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    void orderService_invalidPayment_setsCancelled_andReturnsZero() {
        Order order = new Order();
        order.addItem(new OrderItem("Item", 1, 100.0));

        OrderService os = new OrderService();
        double total = os.processOrder(order, null, "crypto"); // invalid => false

        assertEquals(0.0, total, EPS);
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    // =========================================================
    // Added tests (to cover YOUR missed branches prompt)
    // =========================================================

    // ---------------- OrderItem missed branches ----------------

    @Test
    void orderItem_quantityZero_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("X", 0, 1.0));
    }

    @Test
    void orderItem_quantityNegative_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("X", -1, 1.0));
    }

    @Test
    void orderItem_negativeUnitPrice_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("X", 1, -0.01));
    }

    @Test
    void orderItem_getQuantity_runsAndReturnsQuantity() {
        OrderItem item = new OrderItem("X", 3, 2.0);
        assertEquals(3, item.getQuantity());
    }

    // ---------------- DiscountService.applyDiscount missed branches ----------------

    @Test
    void discount_nullCode_returnsSubtotal() {
        DiscountService ds = new DiscountService();
        assertEquals(42.0, ds.applyDiscount(42.0, null), EPS);
    }

    @Test
    void discount_blankCode_returnsSubtotal() {
        DiscountService ds = new DiscountService();
        assertEquals(42.0, ds.applyDiscount(42.0, "   "), EPS);
    }

    @Test
    void discount_blackFriday_appliesThirtyPercentOff() {
        DiscountService ds = new DiscountService();
        assertEquals(70.0, ds.applyDiscount(100.0, "BLACKFRIDAY"), EPS);
    }

    @Test
    void discount_invalid_throwsIllegalArgumentException() {
        DiscountService ds = new DiscountService();
        assertThrows(IllegalArgumentException.class, () -> ds.applyDiscount(100.0, "INVALID"));
    }

    @Test
    void discount_unknownCode_defaultsToSubtotal() {
        DiscountService ds = new DiscountService();
        assertEquals(100.0, ds.applyDiscount(100.0, "WELCOME5"), EPS);
    }

    // ---------------- PricingService.calculateTax missed branches ----------------

    @Test
    void tax_negativeSubtotal_throwsIllegalArgumentException() {
        PricingService ps = new PricingService();
        assertThrows(IllegalArgumentException.class, () -> ps.calculateTax(-0.01));
    }

    @Test
    void tax_zeroSubtotal_returnsZero() {
        PricingService ps = new PricingService();
        assertEquals(0.0, ps.calculateTax(0.0), EPS);
    }

    // ---------------- Order.addItem missed branch ----------------

    @Test
    void order_addItem_whenStatusNotCreated_throwsIllegalStateException() {
        Order order = new Order();
        order.addItem(new OrderItem("A", 1, 10.0));

        // Move order out of CREATED using real processing (status becomes PAID)
        OrderService os = new OrderService();
        os.processOrder(order, null, "card");
        assertEquals(OrderStatus.PAID, order.getStatus());

        // Now addItem must throw because status != CREATED
        assertThrows(IllegalStateException.class,
                () -> order.addItem(new OrderItem("B", 1, 1.0)));
    }

    // ---------------- PaymentValidator.isPaymentMethodValid missed branch ----------------

    @Test
    void paymentValidator_unknownMethod_throwsUnsupportedOperationException() {
        PaymentValidator pv = new PaymentValidator();
        assertThrows(UnsupportedOperationException.class, () -> pv.isPaymentMethodValid("cash"));
    }
}