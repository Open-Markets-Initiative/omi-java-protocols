package omi.blueoceanats.blueequities.memo.sbe.v1_14.enums;

import java.util.Optional;

/**
 * Defines the type of peg used in a peg order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PegPriceType {

    /**
     * MidPricePeg
     */
    MID_PRICE_PEG((short) 2, "MidPricePeg"),

    /**
     * PrimaryPeg
     */
    PRIMARY_PEG((short) 5, "PrimaryPeg"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * PegPriceType
     */
    NO_VALUE((short) 255, "PegPriceType");

    private final short wire;

    private final String description;

    PegPriceType(short wire, String description) {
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
    public static Optional<PegPriceType> fromWire(short wire) {
        return switch (wire) {
            case 2 -> Optional.of(MID_PRICE_PEG);
            case 5 -> Optional.of(PRIMARY_PEG);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
