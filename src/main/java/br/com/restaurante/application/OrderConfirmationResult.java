package br.com.restaurante.application;

/**
 * Resultado da confirmacao de um pedido.
 *
 * @param kitchenTicket ticket enviado para a cozinha
 * @param customerMessage mensagem exibida ao cliente
 */
public record OrderConfirmationResult(String kitchenTicket, String customerMessage) {
}

