package omi.athex.athexderivatives.relaxed.ids.v5_2.enums;

import java.util.Optional;

/**
 * Which system assigned the Trade ID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeIdIndicator {

    /**
     * OASIS Trade ID
     */
    OASIS_TRADE_ID('1', "OASIS Trade ID"),

    /**
     * Other Venue Trade ID
     */
    OTHER_VENUE_TRADE_ID('2', "Other Venue Trade ID");

    private final char wire;

    private final String description;

    TradeIdIndicator(char wire, String description) {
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
    public static Optional<TradeIdIndicator> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(OASIS_TRADE_ID);
            case '2' -> Optional.of(OTHER_VENUE_TRADE_ID);
            default -> Optional.empty();
        };
    }
}
