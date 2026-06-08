package br.com.restaurante.patterns.visitor;

/**
 * Elemento visitavel em operacoes de relatorio do restaurante.
 */
public interface OrderElement {

    /**
     * Recebe um visitor.
     *
     * @param visitor visitor executado sobre o elemento
     */
    void accept(OrderVisitor visitor);
}

