package br.com.restaurante.patterns.adapter;

import br.com.restaurante.domain.RestaurantTable;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class QrCodeTableAccessAdapterTest {

    @Test
    void shouldFindTableFromValidQrCodeUsingStub() {
        QrCodeTableAccessAdapter adapter = new QrCodeTableAccessAdapter(new StubQrCodeReader("TABLE:12"));

        RestaurantTable table = adapter.findTableByQrCode("qualquer");

        assertEquals(12, table.getNumber());
    }

    @Test
    void shouldRejectInvalidQrCodePayloadUsingStub() {
        QrCodeTableAccessAdapter adapter = new QrCodeTableAccessAdapter(new StubQrCodeReader("INVALID"));

        assertThrows(IllegalArgumentException.class, () -> adapter.findTableByQrCode("qualquer"));
    }

    private static class StubQrCodeReader extends LegacyQrCodeReader {
        private final String payload;

        private StubQrCodeReader(String payload) {
            this.payload = payload;
        }

        @Override
        public String decode(String rawQrCode) {
            return payload;
        }
    }
}

