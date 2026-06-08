package br.com.restaurante.patterns.adapter;

import br.com.restaurante.domain.RestaurantTable;
import br.com.restaurante.domain.TableStatus;

import java.util.Objects;

/**
 * Adapter que converte o leitor legado de QR Code para a porta de acesso a mesa.
 */
public class QrCodeTableAccessAdapter implements TableAccessGateway {
    private final LegacyQrCodeReader legacyReader;

    /**
     * Cria o adapter.
     *
     * @param legacyReader leitor legado
     */
    public QrCodeTableAccessAdapter(LegacyQrCodeReader legacyReader) {
        this.legacyReader = Objects.requireNonNull(legacyReader, "Leitor legado e obrigatorio.");
    }

    /**
     * Decodifica e valida a mesa a partir do QR Code.
     *
     * @param qrCode codigo lido pelo cliente
     * @return mesa disponivel para abertura do pedido
     */
    @Override
    public RestaurantTable findTableByQrCode(String qrCode) {
        String payload = legacyReader.decode(qrCode);
        if (!payload.startsWith("TABLE:")) {
            throw new IllegalArgumentException("QR Code invalido para mesa.");
        }
        int number = Integer.parseInt(payload.substring("TABLE:".length()));
        return new RestaurantTable(number, TableStatus.AVAILABLE);
    }
}

