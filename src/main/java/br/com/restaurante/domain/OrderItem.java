package br.com.restaurante.domain;

import br.com.restaurante.patterns.visitor.OrderElement;
import br.com.restaurante.patterns.visitor.OrderVisitor;

import java.math.BigDecimal;

/**
 * Item selecionado pelo cliente antes de confirmar o pedido.
 */
public class OrderItem implements OrderElement {
    private final MenuItem menuItem;
    private final int quantity;

    /**
     * Cria um item de pedido.
     *
     * @param menuItem item do cardapio
     * @param quantity quantidade solicitada
     */
    public OrderItem(MenuItem menuItem, int quantity) {
        if (menuItem == null) {
            throw new IllegalArgumentException("Item do cardapio e obrigatorio.");
        }
        if (!menuItem.isAvailable()) {
            throw new IllegalArgumentException("Item indisponivel nao pode ser pedido.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva.");
        }
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    /**
     * Calcula o subtotal do item.
     *
     * @return preco multiplicado pela quantidade
     */
    public BigDecimal subtotal() {
        return menuItem.getPrice().multiply(BigDecimal.valueOf(quantity));
    }

    /**
     * @return item do cardapio
     */
    public MenuItem getMenuItem() {
        return menuItem;
    }

    /**
     * @return quantidade solicitada
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Encaminha o item ao visitor.
     *
     * @param visitor visitor executado sobre o elemento
     */
    @Override
    public void accept(OrderVisitor visitor) {
        visitor.visit(this);
    }
}

