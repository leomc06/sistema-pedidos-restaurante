package br.com.restaurante;

import br.com.restaurante.application.OrderService;
import br.com.restaurante.domain.MenuCategory;
import br.com.restaurante.domain.MenuItem;
import br.com.restaurante.domain.Order;
import br.com.restaurante.domain.OrderItem;
import br.com.restaurante.patterns.abstractfactory.KitchenCommunicationFactory;
import br.com.restaurante.patterns.adapter.LegacyQrCodeReader;
import br.com.restaurante.patterns.adapter.QrCodeTableAccessAdapter;

import java.math.BigDecimal;

/**
 * Classe de entrada da aplicacao demonstrativa do restaurante.
 */
public final class Main {

    private Main() {
    }

    /**
     * Executa um fluxo simples de pedido via QR Code.
     *
     * @param args argumentos nao utilizados
     */
    public static void main(String[] args) {
        OrderService service = new OrderService(
                new QrCodeTableAccessAdapter(new LegacyQrCodeReader()),
                new KitchenCommunicationFactory()
        );

        Order order = service.openOrder("QR-MESA-05");
        MenuItem burger = new MenuItem("ITEM-1", "Burger artesanal", "Pao, carne e queijo", MenuCategory.MAIN_DISH,
                new BigDecimal("32.90"), true);
        order.addItem(new OrderItem(burger, 2));

        service.confirmOrder(order);
        System.out.println("Pedido confirmado para a mesa " + order.getTable().getNumber());
    }
}

