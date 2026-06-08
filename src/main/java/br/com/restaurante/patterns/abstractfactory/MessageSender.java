package br.com.restaurante.patterns.abstractfactory;

/**
 * Produto abstrato responsavel pelo envio de mensagens operacionais.
 */
public interface MessageSender {

    /**
     * Envia uma mensagem para um destino operacional.
     *
     * @param destination destino da mensagem
     * @param message conteudo enviado
     */
    void send(String destination, String message);
}

