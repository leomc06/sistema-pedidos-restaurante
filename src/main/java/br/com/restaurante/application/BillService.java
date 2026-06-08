package br.com.restaurante.application;

import br.com.restaurante.domain.Order;
import br.com.restaurante.domain.RestaurantTable;

import java.math.BigDecimal;
import java.util.List;

/**
 * Servico de conta da mesa usado pelo caixa.
 */
public class BillService {

    /**
     * Calcula o total da conta com base nos pedidos confirmados.
     *
     * @param orders pedidos da mesa
     * @return total acumulado
     */
    public BigDecimal calculateTableBill(List<Order> orders) {
        if (orders == null) {
            throw new IllegalArgumentException("Lista de pedidos e obrigatoria.");
        }
        return orders.stream().map(Order::total).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Fecha a conta e bloqueia a mesa conforme regra de dominio RD0003.
     *
     * @param table mesa paga
     */
    public void closeBill(RestaurantTable table) {
        if (table == null) {
            throw new IllegalArgumentException("Mesa e obrigatoria.");
        }
        table.blockAfterPayment();
    }
}

