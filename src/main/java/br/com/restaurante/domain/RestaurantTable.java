package br.com.restaurante.domain;

/**
 * Mesa identificada pelo QR Code do restaurante.
 */
public class RestaurantTable {
    private final int number;
    private TableStatus status;

    /**
     * Cria uma mesa.
     *
     * @param number numero fisico da mesa
     * @param status estado inicial da mesa
     */
    public RestaurantTable(int number, TableStatus status) {
        if (number <= 0) {
            throw new IllegalArgumentException("Numero da mesa deve ser positivo.");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status da mesa e obrigatorio.");
        }
        this.number = number;
        this.status = status;
    }

    /**
     * Bloqueia a mesa apos fechamento da conta.
     */
    public void blockAfterPayment() {
        status = TableStatus.BLOCKED;
    }

    /**
     * Libera manualmente a mesa para novos clientes.
     */
    public void release() {
        status = TableStatus.AVAILABLE;
    }

    /**
     * Marca a mesa como ocupada.
     */
    public void occupy() {
        if (status == TableStatus.BLOCKED) {
            throw new IllegalStateException("Mesa bloqueada nao pode receber novos pedidos.");
        }
        status = TableStatus.OCCUPIED;
    }

    /**
     * @return numero da mesa
     */
    public int getNumber() {
        return number;
    }

    /**
     * @return estado atual da mesa
     */
    public TableStatus getStatus() {
        return status;
    }
}

