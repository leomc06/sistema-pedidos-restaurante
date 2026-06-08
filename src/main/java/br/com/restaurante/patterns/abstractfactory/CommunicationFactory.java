package br.com.restaurante.patterns.abstractfactory;

/**
 * Abstract Factory para familias de comunicacao do restaurante.
 */
public interface CommunicationFactory {

    /**
     * Cria o emissor da familia.
     *
     * @return emissor concreto
     */
    MessageSender createSender();

    /**
     * Cria o formatador da familia.
     *
     * @return formatador concreto
     */
    OrderDocumentFormatter createFormatter();
}

