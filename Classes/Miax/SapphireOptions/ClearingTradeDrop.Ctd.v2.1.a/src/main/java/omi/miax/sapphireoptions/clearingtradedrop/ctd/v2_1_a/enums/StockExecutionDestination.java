package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Stock leg: Stock trading/reporting venue that will report and clear the stock leg trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockExecutionDestination {

    /**
     * Stock leg: NASDAQ TRF
     */
    NASDAQ_TRF('1', "Stock leg: NASDAQ TRF"),

    /**
     * Option leg: ‘ ‘ (space) – Not Applicable
     */
    NOT_APPLICABLE(' ', "Option leg: \u2018 \u2018 (space) \u2013 Not Applicable");

    private final char wire;

    private final String description;

    StockExecutionDestination(char wire, String description) {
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
    public static Optional<StockExecutionDestination> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NASDAQ_TRF);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
