package br.com.restaurante.patterns.visitor;

import br.com.restaurante.TestFixtures;
import br.com.restaurante.domain.Order;
import br.com.restaurante.domain.OrderItem;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReportVisitorTest {

    @Test
    void shouldCalculateRevenueReport() {
        Order order = TestFixtures.orderWithItems();
        RevenueReportVisitor visitor = new RevenueReportVisitor();

        order.accept(visitor);

        assertEquals(new BigDecimal("65.80"), visitor.getRevenue());
    }

    @Test
    void shouldCountPopularItems() {
        Order order = TestFixtures.orderWithItems();
        order.addItem(new OrderItem(TestFixtures.item("I2", "Suco", "8.00"), 3));
        PopularItemsVisitor visitor = new PopularItemsVisitor();

        order.accept(visitor);

        assertEquals(2, visitor.getQuantitiesByItem().get("Burger"));
        assertEquals(3, visitor.getQuantitiesByItem().get("Suco"));
    }
}

