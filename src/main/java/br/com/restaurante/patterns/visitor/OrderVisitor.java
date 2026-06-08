package br.com.restaurante.patterns.visitor;

import br.com.restaurante.domain.Order;
import br.com.restaurante.domain.OrderItem;

/**
 * Contrato para operacoes comportamentais sobre pedidos e itens.
 */
public interface OrderVisitor {

    /**
     * Visita o pedido.
     *
     * @param order pedido visitado
     */
    void visit(Order order);

    /**
     * Visita um item do pedido.
     *
     * @param item item visitado
     */
    void visit(OrderItem item);
}

