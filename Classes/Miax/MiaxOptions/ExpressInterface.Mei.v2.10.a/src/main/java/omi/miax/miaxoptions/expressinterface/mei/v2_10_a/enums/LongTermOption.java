package omi.miax.miaxoptions.expressinterface.mei.v2_10_a.enums;

import java.util.Optional;

/**
 * Long Term Option
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LongTermOption {

    /**
     * Far Month Expiration As Defined By Miax Rules
     */
    FAR_MONTH_EXPIRATION_AS_DEFINED_BY_MIAX_RULES('Y', "Far Month Expiration As Defined By Miax Rules"),

    /**
     * Near Month Expiration As Defined By Miax Rules
     */
    NEAR_MONTH_EXPIRATION_AS_DEFINED_BY_MIAX_RULES('N', "Near Month Expiration As Defined By Miax Rules");

    private final char wire;

    private final String description;

    LongTermOption(char wire, String description) {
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
    public static Optional<LongTermOption> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(FAR_MONTH_EXPIRATION_AS_DEFINED_BY_MIAX_RULES);
            case 'N' -> Optional.of(NEAR_MONTH_EXPIRATION_AS_DEFINED_BY_MIAX_RULES);
            default -> Optional.empty();
        };
    }
}
