package br.com.restaurante.patterns.abstractfactory;

import br.com.restaurante.domain.Order;

/**
 * Formatador compacto para recibos do caixa.
 */
public class CashierReceiptFormatter implements OrderDocumentFormatter {

    /**
     * Gera recibo com mesa e total.
     *
     * @param order pedido formatado
     * @return recibo compacto
     */
    @Override
    public String format(Order order) {
        return "Mesa " + order.getTable().getNumber() + " - Total: R$ " + order.total();
    }
}

