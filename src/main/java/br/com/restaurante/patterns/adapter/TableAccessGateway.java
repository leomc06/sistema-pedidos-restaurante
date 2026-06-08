package br.com.restaurante.patterns.adapter;

import br.com.restaurante.domain.RestaurantTable;

/**
 * Porta interna para identificar mesas por QR Code.
 */
public interface TableAccessGateway {

    /**
     * Localiza a mesa indicada pelo QR Code.
     *
     * @param qrCode codigo lido pelo cliente
     * @return mesa identificada
     */
    RestaurantTable findTableByQrCode(String qrCode);
}

