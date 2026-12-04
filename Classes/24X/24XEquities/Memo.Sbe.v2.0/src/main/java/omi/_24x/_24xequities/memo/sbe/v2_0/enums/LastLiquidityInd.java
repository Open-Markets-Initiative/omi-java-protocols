package omi._24x._24xequities.memo.sbe.v2_0.enums;

import java.util.Optional;

/**
 * LastLiquidityInd
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastLiquidityInd {

    /**
     * Add
     */
    ADD((short) 1, "Add"),

    /**
     * Removed
     */
    REMOVED((short) 2, "Removed"),

    /**
     * Routed
     */
    ROUTED((short) 3, "Routed"),

    /**
     * Auction
     */
    AUCTION((short) 4, "Auction"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    LastLiquidityInd(short wire, String description) {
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
    public static Optional<LastLiquidityInd> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ADD);
            case 2 -> Optional.of(REMOVED);
            case 3 -> Optional.of(ROUTED);
            case 4 -> Optional.of(AUCTION);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
