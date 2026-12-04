package omi.lseg.fxmatching.marketdata.sbe.v1_12.enums;

import java.util.Optional;

/**
 * Buyside or Sellside
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AggressorSide {

    /**
     * No Aggressor
     */
    NONE((short) 0, "No Aggressor"),

    /**
     * Buy Side
     */
    BUYSIDE((short) 1, "Buy Side"),

    /**
     * Sell Side
     */
    SELLSIDE((short) 2, "Sell Side");

    private final short wire;

    private final String description;

    AggressorSide(short wire, String description) {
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
    public static Optional<AggressorSide> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 1 -> Optional.of(BUYSIDE);
            case 2 -> Optional.of(SELLSIDE);
            default -> Optional.empty();
        };
    }
}
