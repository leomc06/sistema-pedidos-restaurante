package br.com.restaurante.domain;

import br.com.restaurante.TestFixtures;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RestaurantDomainTest {

    @Test
    void shouldCalculateOrderTotal() {
        Order order = new Order("PED-10", TestFixtures.table());
        order.addItem(new OrderItem(TestFixtures.item("I1", "Burger", "30.00"), 2));
        order.addItem(new OrderItem(TestFixtures.item("I2", "Suco", "8.00"), 1));

        assertEquals(new BigDecimal("68.00"), order.total());
    }

    @Test
    void shouldRejectMenuItemWithoutName() {
        assertThrows(IllegalArgumentException.class,
                () -> new MenuItem("I1", " ", "Descricao", MenuCategory.MAIN_DISH, new BigDecimal("20.00"), true));
    }

    @Test
    void shouldRejectUnavailableMenuItemInOrder() {
        MenuItem unavailable = new MenuItem("I1", "Prato", "Descricao", MenuCategory.MAIN_DISH,
                new BigDecimal("20.00"), false);

        assertThrows(IllegalArgumentException.class, () -> new OrderItem(unavailable, 1));
    }

    @Test
    void shouldRejectInvalidQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderItem(TestFixtures.item("I1", "Burger", "30.00"), 0));
    }

    @Test
    void shouldBlockTableAfterPaymentAndPreventNewOccupation() {
        RestaurantTable table = TestFixtures.table();
        table.blockAfterPayment();

        assertEquals(TableStatus.BLOCKED, table.getStatus());
        assertThrows(IllegalStateException.class, table::occupy);
    }

    @Test
    void shouldNotAllowAddingItemsAfterOrderConfirmation() {
        Order order = TestFixtures.orderWithItems();
        order.confirm();

        assertThrows(IllegalStateException.class,
                () -> order.addItem(new OrderItem(TestFixtures.item("I2", "Suco", "8.00"), 1)));
    }
}

