package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

import java.util.Optional;

/**
 * Side of the acknowledged quote
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteSide {

    /**
     * Buy side (bid)
     */
    BID('B', "Buy side (bid)"),

    /**
     * Sell side (offer)
     */
    OFFER('S', "Sell side (offer)");

    private final char wire;

    private final String description;

    QuoteSide(char wire, String description) {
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
    public static Optional<QuoteSide> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BID);
            case 'S' -> Optional.of(OFFER);
            default -> Optional.empty();
        };
    }
}
