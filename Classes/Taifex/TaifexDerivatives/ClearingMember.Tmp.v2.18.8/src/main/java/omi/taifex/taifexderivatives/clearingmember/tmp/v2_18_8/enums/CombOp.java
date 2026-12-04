package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * ID of multi-leg order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CombOp {

    /**
     * Single Order
     */
    SINGLE_ORDER((short) 0, "Single Order"),

    /**
     * Price Spread
     */
    PRICE_SPREAD((short) 1, "Price Spread"),

    /**
     * Time Spread
     */
    TIME_SPREAD((short) 2, "Time Spread"),

    /**
     * Straddle
     */
    STRADDLE((short) 3, "Straddle"),

    /**
     * Strangle
     */
    STRANGLE((short) 4, "Strangle"),

    /**
     * Conversion And Reversals
     */
    CONVERSION_AND_REVERSALS((short) 5, "Conversion And Reversals");

    private final short wire;

    private final String description;

    CombOp(short wire, String description) {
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
    public static Optional<CombOp> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SINGLE_ORDER);
            case 1 -> Optional.of(PRICE_SPREAD);
            case 2 -> Optional.of(TIME_SPREAD);
            case 3 -> Optional.of(STRADDLE);
            case 4 -> Optional.of(STRANGLE);
            case 5 -> Optional.of(CONVERSION_AND_REVERSALS);
            default -> Optional.empty();
        };
    }
}
