package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * ETP Product Type Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EtpProductTypeCode {

    /**
     * Etf Investment Company Type
     */
    ETF_INVESTMENT_COMPANY_TYPE('1', "Etf Investment Company Type"),

    /**
     * Etf Beneficiary Fund Type
     */
    ETF_BENEFICIARY_FUND_TYPE('2', "Etf Beneficiary Fund Type"),

    /**
     * Etn
     */
    ETN('3', "Etn"),

    /**
     * Loss Protection Etn
     */
    LOSS_PROTECTION_ETN('4', "Loss Protection Etn"),

    /**
     * Pof Listed Class
     */
    POF_LISTED_CLASS('5', "Pof Listed Class"),

    /**
     * Single Stock Etf
     */
    SINGLE_STOCK_ETF('8', "Single Stock Etf"),

    /**
     * Single Stock Etn
     */
    SINGLE_STOCK_ETN('9', "Single Stock Etn");

    private final char wire;

    private final String description;

    EtpProductTypeCode(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<EtpProductTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(ETF_INVESTMENT_COMPANY_TYPE);
            case '2' -> Optional.of(ETF_BENEFICIARY_FUND_TYPE);
            case '3' -> Optional.of(ETN);
            case '4' -> Optional.of(LOSS_PROTECTION_ETN);
            case '5' -> Optional.of(POF_LISTED_CLASS);
            case '8' -> Optional.of(SINGLE_STOCK_ETF);
            case '9' -> Optional.of(SINGLE_STOCK_ETN);
            default -> Optional.empty();
        };
    }
}
