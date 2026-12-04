package omi.asx.asxderivatives.t24.itch.v1_14.enums;

import java.util.Optional;

/**
 * Position of the decimal point in the price.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StrikePriceDecimalPosition {

    /**
     * Zero Decimals
     */
    ZERO_DECIMALS((short) 0, "Zero Decimals"),

    /**
     * One Decimals
     */
    ONE_DECIMALS((short) 1, "One Decimals"),

    /**
     * Two Decimals
     */
    TWO_DECIMALS((short) 2, "Two Decimals"),

    /**
     * Three Decimals
     */
    THREE_DECIMALS((short) 3, "Three Decimals"),

    /**
     * Four Decimals
     */
    FOUR_DECIMALS((short) 4, "Four Decimals"),

    /**
     * Five Decimals
     */
    FIVE_DECIMALS((short) 5, "Five Decimals"),

    /**
     * Six Decimals
     */
    SIX_DECIMALS((short) 6, "Six Decimals"),

    /**
     * Seven Decimals
     */
    SEVEN_DECIMALS((short) 7, "Seven Decimals");

    private final short wire;

    private final String description;

    StrikePriceDecimalPosition(short wire, String description) {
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
    public static Optional<StrikePriceDecimalPosition> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(ZERO_DECIMALS);
            case 1 -> Optional.of(ONE_DECIMALS);
            case 2 -> Optional.of(TWO_DECIMALS);
            case 3 -> Optional.of(THREE_DECIMALS);
            case 4 -> Optional.of(FOUR_DECIMALS);
            case 5 -> Optional.of(FIVE_DECIMALS);
            case 6 -> Optional.of(SIX_DECIMALS);
            case 7 -> Optional.of(SEVEN_DECIMALS);
            default -> Optional.empty();
        };
    }
}
