package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Stock Short Sell indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockShortSellIndicator {

    /**
     * Not A Short Sale
     */
    NOT_A_SHORT_SALE('N', "Not A Short Sale"),

    /**
     * Short Sale
     */
    SHORT_SALE('Y', "Short Sale"),

    /**
     * Short Sale Exempt
     */
    SHORT_SALE_EXEMPT('E', "Short Sale Exempt"),

    /**
     * ‘ ‘ (space) = Not applicable (e.g. when this is an option leg or a buy stock leg)
     */
    NOT_APPLICABLE(' ', "\u2018 \u2018 (space) = Not applicable (e.g. when this is an option leg or a buy stock leg)");

    private final char wire;

    private final String description;

    StockShortSellIndicator(char wire, String description) {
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
    public static Optional<StockShortSellIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NOT_A_SHORT_SALE);
            case 'Y' -> Optional.of(SHORT_SALE);
            case 'E' -> Optional.of(SHORT_SALE_EXEMPT);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
