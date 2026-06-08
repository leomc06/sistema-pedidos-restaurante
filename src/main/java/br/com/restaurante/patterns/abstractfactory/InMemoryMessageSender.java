package br.com.restaurante.patterns.abstractfactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Emissor em memoria usado para prototipacao e testes sem infraestrutura externa.
 */
public class InMemoryMessageSender implements MessageSender {
    private final String channel;
    private final List<String> sentMessages = new ArrayList<>();

    /**
     * Cria emissor em memoria.
     *
     * @param channel canal logico usado no registro
     */
    public InMemoryMessageSender(String channel) {
        this.channel = channel;
    }

    /**
     * Registra a mensagem em memoria.
     *
     * @param destination destino da mensagem
     * @param message conteudo enviado
     */
    @Override
    public void send(String destination, String message) {
        sentMessages.add(channel + ":" + destination + ":" + message);
    }

    /**
     * @return mensagens enviadas
     */
    public List<String> getSentMessages() {
        return Collections.unmodifiableList(sentMessages);
    }
}

