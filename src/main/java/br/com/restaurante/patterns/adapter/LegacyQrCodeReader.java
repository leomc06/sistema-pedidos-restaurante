package br.com.restaurante.patterns.adapter;

/**
 * Leitor legado simulado de QR Code, com retorno textual pouco adequado ao dominio.
 */
public class LegacyQrCodeReader {

    /**
     * Decodifica um QR Code no formato legado.
     *
     * @param rawQrCode texto bruto do QR Code
     * @return payload textual da mesa
     */
    public String decode(String rawQrCode) {
        if (rawQrCode == null || !rawQrCode.startsWith("QR-MESA-")) {
            return "INVALID";
        }
        return "TABLE:" + rawQrCode.substring("QR-MESA-".length());
    }
}

