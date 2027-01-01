package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * LastLiquidityInd
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LastLiquidityInd {

    /**
     * Add liguidity
     */
    ADD((byte) 1, "Add liguidity"),

    /**
     * Removed liguidity
     */
    REMOVED((byte) 2, "Removed liguidity"),

    /**
     * LastLiquidityInd
     */
    NO_VALUE((byte) -128, "LastLiquidityInd");

    private final byte wire;

    private final String description;

    LastLiquidityInd(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<LastLiquidityInd> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(ADD);
            case 2 -> Optional.of(REMOVED);
            case -128 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
