package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Trading Method Type Code 0: N/A 1: Treasury Stocks in General 2: Treasury Stocks including Bank of Korea 3.Treasury Stocks including Government *2,3: The trade is only available with block trading in .
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TrearsuryStockTradingMethodTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0', "N/A"),

    /**
     * Treasury Stocks In General
     */
    TREASURY_STOCKS_IN_GENERAL('1', "Treasury Stocks In General"),

    /**
     * Treasury Stocks Including Bank Of Korea
     */
    TREASURY_STOCKS_INCLUDING_BANK_OF_KOREA('2', "Treasury Stocks Including Bank Of Korea"),

    /**
     * Treasury Stocks Including Government
     */
    TREASURY_STOCKS_INCLUDING_GOVERNMENT('3', "Treasury Stocks Including Government");

    private final char wire;

    private final String description;

    TrearsuryStockTradingMethodTypeCode(char wire, String description) {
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
    public static Optional<TrearsuryStockTradingMethodTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(TREASURY_STOCKS_IN_GENERAL);
            case '2' -> Optional.of(TREASURY_STOCKS_INCLUDING_BANK_OF_KOREA);
            case '3' -> Optional.of(TREASURY_STOCKS_INCLUDING_GOVERNMENT);
            default -> Optional.empty();
        };
    }
}
