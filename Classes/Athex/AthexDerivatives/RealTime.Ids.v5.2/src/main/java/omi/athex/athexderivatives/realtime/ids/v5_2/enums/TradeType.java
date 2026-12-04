package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * Whether the trade is new or an edit of one already reported
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * NEW, on a Category A Trade Message
     */
    NEW('N', "NEW, on a Category A Trade Message"),

    /**
     * EDIT, on a Category A Trade Message
     */
    EDIT('E', "EDIT, on a Category A Trade Message"),

    /**
     * CANCEL, the only value a Category I Cancelled Trade Message carries
     */
    CANCEL('C', "CANCEL, the only value a Category I Cancelled Trade Message carries");

    private final char wire;

    private final String description;

    TradeType(char wire, String description) {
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
    public static Optional<TradeType> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NEW);
            case 'E' -> Optional.of(EDIT);
            case 'C' -> Optional.of(CANCEL);
            default -> Optional.empty();
        };
    }
}
