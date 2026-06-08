package br.com.restaurante.patterns.abstractfactory;

import br.com.restaurante.domain.Order;

/**
 * Produto abstrato para formatacao de documentos de pedido.
 */
public interface OrderDocumentFormatter {

    /**
     * Formata um pedido para um canal especifico.
     *
     * @param order pedido formatado
     * @return documento textual
     */
    String format(Order order);
}

