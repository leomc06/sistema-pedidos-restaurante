package br.com.restaurante.patterns.visitor;

import br.com.restaurante.domain.Order;
import br.com.restaurante.domain.OrderItem;

import java.math.BigDecimal;

/**
 * Visitor que calcula faturamento total dos pedidos.
 */
public class RevenueReportVisitor implements OrderVisitor {
    private BigDecimal revenue = BigDecimal.ZERO;

    /**
     * Soma o total do pedido.
     *
     * @param order pedido visitado
     */
    @Override
    public void visit(Order order) {
        revenue = revenue.add(order.total());
    }

    /**
     * Nao soma itens individualmente para evitar duplicidade com o total do pedido.
     *
     * @param item item visitado
     */
    @Override
    public void visit(OrderItem item) {
        // O faturamento e agregado por pedido.
    }

    /**
     * @return faturamento acumulado
     */
    public BigDecimal getRevenue() {
        return revenue;
    }
}

