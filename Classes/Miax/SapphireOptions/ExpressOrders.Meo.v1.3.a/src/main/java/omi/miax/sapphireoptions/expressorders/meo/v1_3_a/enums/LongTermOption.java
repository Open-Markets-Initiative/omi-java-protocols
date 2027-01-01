package omi.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

import java.util.Optional;

/**
 * Long term option
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LongTermOption {

    /**
     * Far Month Expiration As Defined By Sapphire Rules
     */
    FAR_MONTH_EXPIRATION_AS_DEFINED_BY_SAPPHIRE_RULES('Y', "Far Month Expiration As Defined By Sapphire Rules"),

    /**
     * Near Month Expiration As Defined By Sapphire Rules
     */
    NEAR_MONTH_EXPIRATION_AS_DEFINED_BY_SAPPHIRE_RULES('N', "Near Month Expiration As Defined By Sapphire Rules");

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
            case 'Y' -> Optional.of(FAR_MONTH_EXPIRATION_AS_DEFINED_BY_SAPPHIRE_RULES);
            case 'N' -> Optional.of(NEAR_MONTH_EXPIRATION_AS_DEFINED_BY_SAPPHIRE_RULES);
            default -> Optional.empty();
        };
    }
}
