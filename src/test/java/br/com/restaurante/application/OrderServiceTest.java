package br.com.restaurante.application;

import br.com.restaurante.TestFixtures;
import br.com.restaurante.domain.Order;
import br.com.restaurante.domain.OrderStatus;
import br.com.restaurante.domain.RestaurantTable;
import br.com.restaurante.domain.TableStatus;
import br.com.restaurante.patterns.abstractfactory.CommunicationFactory;
import br.com.restaurante.patterns.abstractfactory.MessageSender;
import br.com.restaurante.patterns.abstractfactory.OrderDocumentFormatter;
import br.com.restaurante.patterns.adapter.TableAccessGateway;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderServiceTest {

    @Test
    void shouldOpenOrderFromQrCodeAndOccupyTable() {
        RestaurantTable table = TestFixtures.table();
        TableAccessGateway gateway = qrCode -> table;
        OrderService service = new OrderService(gateway, new StubCommunicationFactory());

        Order order = service.openOrder("QR-MESA-05");

        assertEquals(5, order.getTable().getNumber());
        assertEquals(TableStatus.OCCUPIED, table.getStatus());
    }

    @Test
    void shouldConfirmOrderAndSendKitchenTicketUsingStubs() {
        Order order = TestFixtures.orderWithItems();
        StubCommunicationFactory factory = new StubCommunicationFactory();

        OrderService service = new OrderService(qrCode -> TestFixtures.table(), factory);
        OrderConfirmationResult result = service.confirmOrder(order);

        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
        assertEquals("ticket cozinha", result.kitchenTicket());
        assertEquals("cozinha", factory.sender.lastDestination);
        assertEquals("ticket cozinha", factory.sender.lastMessage);
    }

    @Test
    void shouldRejectOrderBelowMinimumValueAndNotSendToKitchen() {
        Order order = new Order("PED-2", TestFixtures.table());
        order.addItem(new br.com.restaurante.domain.OrderItem(TestFixtures.item("I1", "Cafe", "5.00"), 1));
        StubCommunicationFactory factory = new StubCommunicationFactory();
        OrderService service = new OrderService(qrCode -> TestFixtures.table(), factory);

        assertThrows(IllegalStateException.class, () -> service.confirmOrder(order));
        assertEquals(0, factory.createSenderCalls);
    }

    private static class StubCommunicationFactory implements CommunicationFactory {
        private final StubMessageSender sender = new StubMessageSender();
        private int createSenderCalls;

        @Override
        public MessageSender createSender() {
            createSenderCalls++;
            return sender;
        }

        @Override
        public OrderDocumentFormatter createFormatter() {
            return order -> "ticket cozinha";
        }
    }

    private static class StubMessageSender implements MessageSender {
        private String lastDestination;
        private String lastMessage;

        @Override
        public void send(String destination, String message) {
            lastDestination = destination;
            lastMessage = message;
        }
    }
}

