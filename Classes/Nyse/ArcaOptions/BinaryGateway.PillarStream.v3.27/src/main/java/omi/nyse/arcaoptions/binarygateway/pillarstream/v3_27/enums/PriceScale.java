package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

import java.util.Optional;

/**
 * Decimal scale applied to USD-based limits
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceScale {

    /**
     * Value interpreted as integer
     */
    NO_DECIMALS((short) 0, "Value interpreted as integer"),

    /**
     * Value interpreted with two decimal places
     */
    TWO_DECIMALS((short) 2, "Value interpreted with two decimal places");

    private final short wire;

    private final String description;

    PriceScale(short wire, String description) {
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
    public static Optional<PriceScale> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_DECIMALS);
            case 2 -> Optional.of(TWO_DECIMALS);
            default -> Optional.empty();
        };
    }
}
