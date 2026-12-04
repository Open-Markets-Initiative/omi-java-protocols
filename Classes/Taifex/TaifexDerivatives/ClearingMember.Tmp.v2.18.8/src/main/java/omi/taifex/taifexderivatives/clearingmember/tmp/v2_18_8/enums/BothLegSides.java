package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Buy/sell code for both legs, where 0 in the first element means a single order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BothLegSides {

    /**
     * Single Order
     */
    SINGLE_ORDER((short) 0, "Single Order"),

    /**
     * Buy
     */
    BUY((short) 1, "Buy"),

    /**
     * Sell
     */
    SELL((short) 2, "Sell");

    private final short wire;

    private final String description;

    BothLegSides(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<BothLegSides> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SINGLE_ORDER);
            case 1 -> Optional.of(BUY);
            case 2 -> Optional.of(SELL);
            default -> Optional.empty();
        };
    }
}
