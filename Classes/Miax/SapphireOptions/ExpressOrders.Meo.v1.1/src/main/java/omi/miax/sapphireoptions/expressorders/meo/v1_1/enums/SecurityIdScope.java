package omi.miax.sapphireoptions.expressorders.meo.v1_1.enums;

import java.util.Optional;

/**
 * Defines type of security specified in Security ID field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityIdScope {

    /**
     * Security Id Specifies Sapphire Option Product Id
     */
    SECURITY_ID_SPECIFIES_SAPPHIRE_OPTION_PRODUCT_ID('P', "Security Id Specifies Sapphire Option Product Id"),

    /**
     * Security Id Specifies Sapphire Complex Strategy Id
     */
    SECURITY_ID_SPECIFIES_SAPPHIRE_COMPLEX_STRATEGY_ID('S', "Security Id Specifies Sapphire Complex Strategy Id"),

    /**
     * AR or Standard; Cancel and Execution Notifications
     */
    SIMPLE_BINARY_ORDER('O', "AR or Standard; Cancel and Execution Notifications"),

    /**
     * Cancel and Execution Notifications
     */
    COMPLEX_BINARY_ORDER('X', "Cancel and Execution Notifications");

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
            case 'P' -> Optional.of(SECURITY_ID_SPECIFIES_SAPPHIRE_OPTION_PRODUCT_ID);
            case 'S' -> Optional.of(SECURITY_ID_SPECIFIES_SAPPHIRE_COMPLEX_STRATEGY_ID);
            case 'O' -> Optional.of(SIMPLE_BINARY_ORDER);
            case 'X' -> Optional.of(COMPLEX_BINARY_ORDER);
            default -> Optional.empty();
        };
    }
}
