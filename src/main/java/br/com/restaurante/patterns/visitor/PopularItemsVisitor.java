package br.com.restaurante.patterns.visitor;

import br.com.restaurante.domain.Order;
import br.com.restaurante.domain.OrderItem;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Visitor que contabiliza os itens mais pedidos.
 */
public class PopularItemsVisitor implements OrderVisitor {
    private final Map<String, Integer> quantitiesByItem = new HashMap<>();

    /**
     * Nao executa acao no pedido.
     *
     * @param order pedido visitado
     */
    @Override
    public void visit(Order order) {
        // A contagem acontece nos itens.
    }

    /**
     * Acumula a quantidade pedida por item do cardapio.
     *
     * @param item item visitado
     */
    @Override
    public void visit(OrderItem item) {
        quantitiesByItem.merge(item.getMenuItem().getName(), item.getQuantity(), Integer::sum);
    }

    /**
     * @return mapa imutavel de quantidades por item
     */
    public Map<String, Integer> getQuantitiesByItem() {
        return Collections.unmodifiableMap(quantitiesByItem);
    }
}

