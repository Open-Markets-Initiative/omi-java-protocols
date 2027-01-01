package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * MaxPriceLevels
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MaxPriceLevels {

    /**
     * Price split allowed
     */
    SPLIT((byte) 0, "Price split allowed"),

    /**
     * One price only
     */
    ONE((byte) 1, "One price only");

    private final byte wire;

    private final String description;

    MaxPriceLevels(byte wire, String description) {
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
    public static Optional<MaxPriceLevels> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(SPLIT);
            case 1 -> Optional.of(ONE);
            default -> Optional.empty();
        };
    }
}
