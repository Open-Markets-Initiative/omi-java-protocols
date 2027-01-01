package omi.eurex.t7.xti.fbe.v12_1.enums;

import java.util.Optional;

/**
 * Defines the LastCouponDeviationIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastCouponDeviationIndicator {

    /**
     * None
     */
    NONE((short) 0, "None"),

    /**
     * Short period
     */
    SHORT_PERIOD((short) 1, "Short period"),

    /**
     * Long period
     */
    LONG_PERIOD((short) 2, "Long period"),

    /**
     * Only one coupon
     */
    ONLY_ONE_COUPON((short) 3, "Only one coupon"),

    /**
     * Short - two interest payments due
     */
    SHORT_TWO_INTEREST_PAYMENTS_DUE((short) 4, "Short - two interest payments due"),

    /**
     * Long - two interest payments due
     */
    LONG_TWO_INTEREST_PAYMENTS_DUE((short) 5, "Long - two interest payments due"),

    /**
     * Perpetual
     */
    PERPETUAL((short) 6, "Perpetual"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    LastCouponDeviationIndicator(short wire, String description) {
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
    public static Optional<LastCouponDeviationIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 1 -> Optional.of(SHORT_PERIOD);
            case 2 -> Optional.of(LONG_PERIOD);
            case 3 -> Optional.of(ONLY_ONE_COUPON);
            case 4 -> Optional.of(SHORT_TWO_INTEREST_PAYMENTS_DUE);
            case 5 -> Optional.of(LONG_TWO_INTEREST_PAYMENTS_DUE);
            case 6 -> Optional.of(PERPETUAL);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
