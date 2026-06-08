package br.com.restaurante.domain;

/**
 * Estado operacional de uma mesa do restaurante.
 */
public enum TableStatus {
    /**
     * Mesa disponivel para uso.
     */
    AVAILABLE,

    /**
     * Mesa em atendimento.
     */
    OCCUPIED,

    /**
     * Mesa bloqueada apos fechamento da conta.
     */
    BLOCKED
}

