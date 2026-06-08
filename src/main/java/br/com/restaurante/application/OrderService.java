package br.com.restaurante.application;

import br.com.restaurante.domain.Order;
import br.com.restaurante.domain.RestaurantTable;
import br.com.restaurante.patterns.abstractfactory.CommunicationFactory;
import br.com.restaurante.patterns.abstractfactory.MessageSender;
import br.com.restaurante.patterns.abstractfactory.OrderDocumentFormatter;
import br.com.restaurante.patterns.adapter.TableAccessGateway;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

/**
 * Servico de aplicacao para abertura e confirmacao de pedidos por mesa.
 */
public class OrderService {
    private static final BigDecimal MINIMUM_ORDER_TOTAL = new BigDecimal("10.00");

    private final TableAccessGateway tableAccessGateway;
    private final CommunicationFactory communicationFactory;

    /**
     * Cria o servico de pedidos.
     *
     * @param tableAccessGateway porta de acesso por QR Code
     * @param communicationFactory fabrica de comunicacao operacional
     */
    public OrderService(TableAccessGateway tableAccessGateway, CommunicationFactory communicationFactory) {
        this.tableAccessGateway = Objects.requireNonNull(tableAccessGateway, "Gateway de mesa e obrigatorio.");
        this.communicationFactory = Objects.requireNonNull(communicationFactory, "Fabrica de comunicacao e obrigatoria.");
    }

    /**
     * Abre um pedido a partir do QR Code da mesa.
     *
     * @param qrCode codigo lido pelo cliente
     * @return novo pedido vinculado a mesa
     */
    public Order openOrder(String qrCode) {
        RestaurantTable table = tableAccessGateway.findTableByQrCode(qrCode);
        table.occupy();
        return new Order("PED-" + UUID.randomUUID(), table);
    }

    /**
     * Confirma um pedido e gera comunicacoes para cozinha e cliente.
     *
     * @param order pedido a confirmar
     * @return resultado textual da confirmacao
     */
    public OrderConfirmationResult confirmOrder(Order order) {
        Objects.requireNonNull(order, "Pedido e obrigatorio.");
        if (order.total().compareTo(MINIMUM_ORDER_TOTAL) < 0) {
            throw new IllegalStateException("Pedido minimo deve ser de R$ 10,00.");
        }

        order.confirm();

        OrderDocumentFormatter formatter = communicationFactory.createFormatter();
        MessageSender sender = communicationFactory.createSender();
        String ticket = formatter.format(order);
        sender.send("cozinha", ticket);

        return new OrderConfirmationResult(ticket, "Pedido confirmado para a mesa " + order.getTable().getNumber());
    }
}

