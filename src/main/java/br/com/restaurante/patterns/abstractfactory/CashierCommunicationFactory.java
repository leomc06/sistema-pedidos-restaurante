package br.com.restaurante.patterns.abstractfactory;

/**
 * Fabrica concreta para comunicacao com o caixa.
 */
public class CashierCommunicationFactory implements CommunicationFactory {

    /**
     * @return emissor para o caixa
     */
    @Override
    public MessageSender createSender() {
        return new InMemoryMessageSender("CASHIER_PANEL");
    }

    /**
     * @return formatador de recibo do caixa
     */
    @Override
    public OrderDocumentFormatter createFormatter() {
        return new CashierReceiptFormatter();
    }
}

