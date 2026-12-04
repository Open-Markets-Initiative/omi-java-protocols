package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Indicates if there are any special conditions or modifiers applicable to the trade transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleCondition3 {

    /**
     * No Special Sale Condition
     */
    NO_SPECIAL_SALE_CONDITION(' ', "No Special Sale Condition"),

    /**
     * Trade Reported Late Out Of Sequence
     */
    TRADE_REPORTED_LATE_OUT_OF_SEQUENCE('Z', "Trade Reported Late Out Of Sequence"),

    /**
     * Trade Reported After Market Hours
     */
    TRADE_REPORTED_AFTER_MARKET_HOURS('T', "Trade Reported After Market Hours"),

    /**
     * Trade Reported Late After Market Hours
     */
    TRADE_REPORTED_LATE_AFTER_MARKET_HOURS('U', "Trade Reported Late After Market Hours");

    private final char wire;

    private final String description;

    SaleCondition3(char wire, String description) {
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
    public static Optional<SaleCondition3> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NO_SPECIAL_SALE_CONDITION);
            case 'Z' -> Optional.of(TRADE_REPORTED_LATE_OUT_OF_SEQUENCE);
            case 'T' -> Optional.of(TRADE_REPORTED_AFTER_MARKET_HOURS);
            case 'U' -> Optional.of(TRADE_REPORTED_LATE_AFTER_MARKET_HOURS);
            default -> Optional.empty();
        };
    }
}
