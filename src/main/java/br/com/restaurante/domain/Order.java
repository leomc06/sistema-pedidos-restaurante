package br.com.restaurante.domain;

import br.com.restaurante.patterns.visitor.OrderElement;
import br.com.restaurante.patterns.visitor.OrderVisitor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pedido realizado por uma mesa do restaurante.
 */
public class Order implements OrderElement {
    private final String id;
    private final RestaurantTable table;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderStatus status = OrderStatus.CREATED;

    /**
     * Cria um pedido para uma mesa.
     *
     * @param id identificador do pedido
     * @param table mesa vinculada ao pedido
     */
    public Order(String id, RestaurantTable table) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Identificador do pedido e obrigatorio.");
        }
        if (table == null) {
            throw new IllegalArgumentException("Mesa e obrigatoria.");
        }
        this.id = id;
        this.table = table;
    }

    /**
     * Adiciona item enquanto o pedido ainda nao foi confirmado.
     *
     * @param item item selecionado
     */
    public void addItem(OrderItem item) {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException("Somente pedidos criados podem receber itens.");
        }
        if (item == null) {
            throw new IllegalArgumentException("Item e obrigatorio.");
        }
        items.add(item);
    }

    /**
     * Confirma o pedido e envia seu fluxo para a cozinha.
     */
    public void confirm() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Pedido sem itens nao pode ser confirmado.");
        }
        status = OrderStatus.CONFIRMED;
    }

    /**
     * Atualiza o status operacional do pedido.
     *
     * @param newStatus novo status permitido
     */
    public void updateStatus(OrderStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Novo status e obrigatorio.");
        }
        if (status == OrderStatus.CREATED && newStatus != OrderStatus.CONFIRMED) {
            throw new IllegalStateException("Pedido deve ser confirmado antes de mudar para a cozinha.");
        }
        status = newStatus;
    }

    /**
     * Calcula o total do pedido.
     *
     * @return soma dos subtotais dos itens
     */
    public BigDecimal total() {
        return items.stream().map(OrderItem::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Recebe um visitor no pedido e em seus itens.
     *
     * @param visitor visitor executado sobre o elemento
     */
    @Override
    public void accept(OrderVisitor visitor) {
        visitor.visit(this);
        items.forEach(item -> item.accept(visitor));
    }

    /**
     * @return identificador do pedido
     */
    public String getId() {
        return id;
    }

    /**
     * @return mesa do pedido
     */
    public RestaurantTable getTable() {
        return table;
    }

    /**
     * @return itens do pedido em lista imutavel
     */
    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * @return status atual do pedido
     */
    public OrderStatus getStatus() {
        return status;
    }
}

