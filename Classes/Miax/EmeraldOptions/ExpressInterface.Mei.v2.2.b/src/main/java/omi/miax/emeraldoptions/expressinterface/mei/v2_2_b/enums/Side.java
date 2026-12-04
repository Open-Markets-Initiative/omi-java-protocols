package omi.miax.emeraldoptions.expressinterface.mei.v2_2_b.enums;

import java.util.Optional;

/**
 * Side of this eQuote
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Bid (Buy); “B” = Bought in the execution notifications
     */
    BID('B', "Bid (Buy); \u201CB\u201D = Bought in the execution notifications"),

    /**
     * Ask (Sell)
     */
    ASK('A', "Ask (Sell)"),

    /**
     * Not Applicable (Single Side Liquidity Protection Reset Request when Security ID is 0)
     */
    NOT_APPLICABLE('N', "Not Applicable (Single Side Liquidity Protection Reset Request when Security ID is 0)"),

    /**
     * Sold (execution notifications)
     */
    SOLD('S', "Sold (execution notifications)");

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
            case 'B' -> Optional.of(BID);
            case 'A' -> Optional.of(ASK);
            case 'N' -> Optional.of(NOT_APPLICABLE);
            case 'S' -> Optional.of(SOLD);
            default -> Optional.empty();
        };
    }
}
