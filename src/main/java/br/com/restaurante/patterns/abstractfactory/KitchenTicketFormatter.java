package br.com.restaurante.patterns.abstractfactory;

import br.com.restaurante.domain.Order;

import java.util.stream.Collectors;

/**
 * Formatador detalhado para o painel da cozinha.
 */
public class KitchenTicketFormatter implements OrderDocumentFormatter {

    /**
     * Gera ticket com mesa e itens.
     *
     * @param order pedido formatado
     * @return ticket da cozinha
     */
    @Override
    public String format(Order order) {
        String items = order.getItems().stream()
                .map(item -> item.getQuantity() + "x " + item.getMenuItem().getName())
                .collect(Collectors.joining(", "));
        return "Mesa " + order.getTable().getNumber() + " | Pedido " + order.getId() + " | " + items;
    }
}

