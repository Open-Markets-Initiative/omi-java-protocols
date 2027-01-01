package omi.bse.bseindia.eti.fbe.v1_6_14.enums;

import java.util.Optional;

/**
 * Defines the ProductComplex values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProductComplex {

    /**
     * Simple Instrument
     */
    SIMPLE_INSTRUMENT((short) 1, "Simple Instrument"),

    /**
     * Standard Option Strategy
     */
    STANDARD_OPTION_STRATEGY((short) 2, "Standard Option Strategy"),

    /**
     * Futures Spread
     */
    FUTURES_SPREAD((short) 5, "Futures Spread"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    ProductComplex(short wire, String description) {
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
    public static Optional<ProductComplex> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SIMPLE_INSTRUMENT);
            case 2 -> Optional.of(STANDARD_OPTION_STRATEGY);
            case 5 -> Optional.of(FUTURES_SPREAD);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
