package br.com.restaurante.domain;

/**
 * Estados permitidos para o ciclo de vida de um pedido.
 */
public enum OrderStatus {
    /**
     * Pedido aberto, ainda editavel pelo cliente.
     */
    CREATED,

    /**
     * Pedido confirmado e enviado para a cozinha.
     */
    CONFIRMED,

    /**
     * Pedido em preparo.
     */
    IN_PREPARATION,

    /**
     * Pedido pronto para entrega.
     */
    READY,

    /**
     * Pedido entregue ao cliente.
     */
    DELIVERED
}

