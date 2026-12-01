package omi.ice.icefutures.bgw.sbe.v7_0.enums;

import java.util.Optional;

/**
 * benchMarkPriceType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BenchMarkPriceType {

    /**
     * FixedAmount
     */
    FIXED_AMOUNT((short) 3, "FixedAmount"),

    /**
     * benchMarkPriceType
     */
    NO_VALUE((short) 255, "benchMarkPriceType");

    private final short wire;

    private final String description;

    BenchMarkPriceType(short wire, String description) {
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
    public static Optional<BenchMarkPriceType> fromWire(short wire) {
        return switch (wire) {
            case 3 -> Optional.of(FIXED_AMOUNT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
