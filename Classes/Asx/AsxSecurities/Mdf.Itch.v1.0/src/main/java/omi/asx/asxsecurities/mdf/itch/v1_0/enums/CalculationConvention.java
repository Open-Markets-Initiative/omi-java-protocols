package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Calculation Convention
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CalculationConvention {

    /**
     * Blank
     */
    BLANK((short) 0, "Blank"),

    /**
     * Compound
     */
    COMPOUND((short) 1, "Compound"),

    /**
     * Compound Simple
     */
    COMPOUND_SIMPLE((short) 2, "Compound Simple"),

    /**
     * Simple MM
     */
    SIMPLE_MM((short) 3, "Simple MM"),

    /**
     * Discount
     */
    DISCOUNT((short) 4, "Discount"),

    /**
     * US Treasury
     */
    US_TREASURY((short) 5, "US Treasury"),

    /**
     * Proceed
     */
    PROCEED((short) 6, "Proceed");

    private final short wire;

    private final String description;

    CalculationConvention(short wire, String description) {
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
    public static Optional<CalculationConvention> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(BLANK);
            case 1 -> Optional.of(COMPOUND);
            case 2 -> Optional.of(COMPOUND_SIMPLE);
            case 3 -> Optional.of(SIMPLE_MM);
            case 4 -> Optional.of(DISCOUNT);
            case 5 -> Optional.of(US_TREASURY);
            case 6 -> Optional.of(PROCEED);
            default -> Optional.empty();
        };
    }
}
