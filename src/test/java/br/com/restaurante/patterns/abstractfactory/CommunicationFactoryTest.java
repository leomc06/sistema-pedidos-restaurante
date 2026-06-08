package br.com.restaurante.patterns.abstractfactory;

import br.com.restaurante.TestFixtures;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommunicationFactoryTest {

    @Test
    void shouldCreateKitchenCommunicationFamily() {
        CommunicationFactory factory = new KitchenCommunicationFactory();

        assertInstanceOf(InMemoryMessageSender.class, factory.createSender());
        assertInstanceOf(KitchenTicketFormatter.class, factory.createFormatter());
    }

    @Test
    void shouldFormatKitchenTicketWithTableAndItems() {
        OrderDocumentFormatter formatter = new KitchenTicketFormatter();

        String ticket = formatter.format(TestFixtures.orderWithItems());

        assertTrue(ticket.contains("Mesa 5"));
        assertTrue(ticket.contains("2x Burger"));
    }
}

