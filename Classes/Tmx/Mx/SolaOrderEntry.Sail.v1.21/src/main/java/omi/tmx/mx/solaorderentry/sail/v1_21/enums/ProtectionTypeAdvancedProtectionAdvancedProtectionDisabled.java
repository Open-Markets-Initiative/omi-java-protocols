package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Type of protection requested by the Bulk Quote Participant (BQP): A = Advanced Protection N = Advanced Protection Disabled Note: If no RP: Bulk Quote Participant (BQP) Protection Subscription message is sent, MX will assume that the BQP did not request an Advanced Protection. BQP will be required to enable the Advanced Protection.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProtectionTypeAdvancedProtectionAdvancedProtectionDisabled {

    /**
     * Advanced Protection
     */
    ADVANCED_PROTECTION('A', "Advanced Protection"),

    /**
     * Advanced Protection Disabled
     */
    ADVANCED_PROTECTION_DISABLED('N', "Advanced Protection Disabled");

    private final char wire;

    private final String description;

    ProtectionTypeAdvancedProtectionAdvancedProtectionDisabled(char wire, String description) {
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
    public static Optional<ProtectionTypeAdvancedProtectionAdvancedProtectionDisabled> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ADVANCED_PROTECTION);
            case 'N' -> Optional.of(ADVANCED_PROTECTION_DISABLED);
            default -> Optional.empty();
        };
    }
}
