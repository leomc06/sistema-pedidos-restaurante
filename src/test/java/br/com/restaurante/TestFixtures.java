package br.com.restaurante;

import br.com.restaurante.domain.MenuCategory;
import br.com.restaurante.domain.MenuItem;
import br.com.restaurante.domain.Order;
import br.com.restaurante.domain.OrderItem;
import br.com.restaurante.domain.RestaurantTable;
import br.com.restaurante.domain.TableStatus;

import java.math.BigDecimal;

public final class TestFixtures {

    private TestFixtures() {
    }

    public static RestaurantTable table() {
        return new RestaurantTable(5, TableStatus.AVAILABLE);
    }

    public static MenuItem item(String id, String name, String price) {
        return new MenuItem(id, name, "Descricao", MenuCategory.MAIN_DISH, new BigDecimal(price), true);
    }

    public static Order orderWithItems() {
        Order order = new Order("PED-1", table());
        order.addItem(new OrderItem(item("I1", "Burger", "32.90"), 2));
        return order;
    }
}

