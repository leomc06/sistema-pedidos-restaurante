package br.com.restaurante.patterns.abstractfactory;

/**
 * Fabrica concreta para comunicacao com a cozinha.
 */
public class KitchenCommunicationFactory implements CommunicationFactory {

    /**
     * @return emissor para o painel da cozinha
     */
    @Override
    public MessageSender createSender() {
        return new InMemoryMessageSender("KITCHEN_PANEL");
    }

    /**
     * @return formatador de ticket da cozinha
     */
    @Override
    public OrderDocumentFormatter createFormatter() {
        return new KitchenTicketFormatter();
    }
}

