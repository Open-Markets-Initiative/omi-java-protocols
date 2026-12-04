package omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums;

import java.util.Optional;

/**
 * Defines type of security specified in “Security ID” field.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityIdScope {

    /**
     * Security Id Specifies Option Product Id
     */
    SECURITY_ID_SPECIFIES_OPTION_PRODUCT_ID('P', "Security Id Specifies Option Product Id"),

    /**
     * Security Id Specifies Complex Strategy Id
     */
    SECURITY_ID_SPECIFIES_COMPLEX_STRATEGY_ID('S', "Security Id Specifies Complex Strategy Id");

    private final char wire;

    private final String description;

    SecurityIdScope(char wire, String description) {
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
    public static Optional<SecurityIdScope> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(SECURITY_ID_SPECIFIES_OPTION_PRODUCT_ID);
            case 'S' -> Optional.of(SECURITY_ID_SPECIFIES_COMPLEX_STRATEGY_ID);
            default -> Optional.empty();
        };
    }
}
