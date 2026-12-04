package omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.enums;

import java.util.Optional;

/**
 * Request to mass cancel all complex liquidities.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplexMassCancel {

    /**
     * Mass Cancel Complex E Quotes Only
     */
    MASS_CANCEL_COMPLEX_E_QUOTES_ONLY('Y', "Mass Cancel Complex E Quotes Only"),

    /**
     * Do Not Mass Cancel Complex Liquidities
     */
    DO_NOT_MASS_CANCEL_COMPLEX_LIQUIDITIES('N', "Do Not Mass Cancel Complex Liquidities");

    private final char wire;

    private final String description;

    ComplexMassCancel(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<ComplexMassCancel> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(MASS_CANCEL_COMPLEX_E_QUOTES_ONLY);
            case 'N' -> Optional.of(DO_NOT_MASS_CANCEL_COMPLEX_LIQUIDITIES);
            default -> Optional.empty();
        };
    }
}
