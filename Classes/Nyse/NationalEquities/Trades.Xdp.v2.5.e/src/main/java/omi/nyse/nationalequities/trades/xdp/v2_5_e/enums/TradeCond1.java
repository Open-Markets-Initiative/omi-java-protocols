package omi.nyse.nationalequities.trades.xdp.v2_5_e.enums;

import java.util.Optional;

/**
 * Settlement related conditions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond1 {

    /**
     * Regular Sale Arca American National Chicago And Nyse
     */
    REGULAR_SALE_ARCA_AMERICAN_NATIONAL_CHICAGO_AND_NYSE('@', "Regular Sale Arca American National Chicago And Nyse"),

    /**
     * Cash Trf Or Chicago Only
     */
    CASH_TRF_OR_CHICAGO_ONLY('C', "Cash Trf Or Chicago Only"),

    /**
     * Next Day Trade Trf Or Chicago Only
     */
    NEXT_DAY_TRADE_TRF_OR_CHICAGO_ONLY('N', "Next Day Trade Trf Or Chicago Only"),

    /**
     * Regular Sale Trf Only
     */
    REGULAR_SALE_TRF_ONLY(' ', "Regular Sale Trf Only"),

    /**
     * Seller Trf Only
     */
    SELLER_TRF_ONLY('R', "Seller Trf Only");

    private final char wire;

    private final String description;

    TradeCond1(char wire, String description) {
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
    public static Optional<TradeCond1> fromWire(char wire) {
        return switch (wire) {
            case '@' -> Optional.of(REGULAR_SALE_ARCA_AMERICAN_NATIONAL_CHICAGO_AND_NYSE);
            case 'C' -> Optional.of(CASH_TRF_OR_CHICAGO_ONLY);
            case 'N' -> Optional.of(NEXT_DAY_TRADE_TRF_OR_CHICAGO_ONLY);
            case ' ' -> Optional.of(REGULAR_SALE_TRF_ONLY);
            case 'R' -> Optional.of(SELLER_TRF_ONLY);
            default -> Optional.empty();
        };
    }
}
