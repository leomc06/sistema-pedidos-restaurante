package br.com.restaurante.domain;

import java.math.BigDecimal;

/**
 * Item exibido no cardapio digital do restaurante.
 */
public class MenuItem {
    private final String id;
    private final String name;
    private final String description;
    private final MenuCategory category;
    private final BigDecimal price;
    private final boolean available;

    /**
     * Cria um item de cardapio.
     *
     * @param id identificador do item
     * @param name nome do item
     * @param description descricao apresentada ao cliente
     * @param category categoria do cardapio
     * @param price preco de venda
     * @param available disponibilidade para pedido
     */
    public MenuItem(String id, String name, String description, MenuCategory category, BigDecimal price, boolean available) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Identificador do item e obrigatorio.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome do item e obrigatorio.");
        }
        if (price == null || price.signum() <= 0) {
            throw new IllegalArgumentException("Preco do item deve ser positivo.");
        }
        if (category == null) {
            throw new IllegalArgumentException("Categoria do item e obrigatoria.");
        }
        this.id = id;
        this.name = name;
        this.description = description == null ? "" : description;
        this.category = category;
        this.price = price;
        this.available = available;
    }

    /**
     * @return identificador do item
     */
    public String getId() {
        return id;
    }

    /**
     * @return nome do item
     */
    public String getName() {
        return name;
    }

    /**
     * @return descricao do item
     */
    public String getDescription() {
        return description;
    }

    /**
     * @return categoria do item
     */
    public MenuCategory getCategory() {
        return category;
    }

    /**
     * @return preco do item
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * @return verdadeiro quando o item pode ser pedido
     */
    public boolean isAvailable() {
        return available;
    }
}

