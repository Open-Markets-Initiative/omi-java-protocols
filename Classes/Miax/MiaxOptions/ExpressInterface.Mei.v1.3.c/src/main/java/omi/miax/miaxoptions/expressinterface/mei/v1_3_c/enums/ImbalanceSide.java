package omi.miax.miaxoptions.expressinterface.mei.v1_3_c.enums;

import java.util.Optional;

/**
 * This is the side of the excess liquidity that is waiting to get matched. Usage: When Event Type is ‘O’: Imbalance Side. When Event Type is ‘R’: Side that will be routed. When Event Type is ‘L’: Side of oversized order initiating liquidity refresh. Please refer to Appendix D for details.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ImbalanceSide {

    /**
     * Bid
     */
    BID('B', "Bid"),

    /**
     * Ask
     */
    ASK('A', "Ask");

    private final char wire;

    private final String description;

    ImbalanceSide(char wire, String description) {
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
    public static Optional<ImbalanceSide> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BID);
            case 'A' -> Optional.of(ASK);
            default -> Optional.empty();
        };
    }
}
