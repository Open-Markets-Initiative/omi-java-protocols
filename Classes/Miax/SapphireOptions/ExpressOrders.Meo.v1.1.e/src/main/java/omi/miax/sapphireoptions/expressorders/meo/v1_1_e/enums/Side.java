package omi.miax.sapphireoptions.expressorders.meo.v1_1_e.enums;

import java.util.Optional;

/**
 * Side of complex binary order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy, Bid or Bought
     */
    BUY('B', "Buy, Bid or Bought"),

    /**
     * Sell, Ask or Sold
     */
    SELL('S', "Sell, Ask or Sold"),

    /**
     * When Security ID is zero
     */
    NOT_APPLICABLE('N', "When Security ID is zero");

    private final char wire;

    private final String description;

    Side(char wire, String description) {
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
    public static Optional<Side> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BUY);
            case 'S' -> Optional.of(SELL);
            case 'N' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
