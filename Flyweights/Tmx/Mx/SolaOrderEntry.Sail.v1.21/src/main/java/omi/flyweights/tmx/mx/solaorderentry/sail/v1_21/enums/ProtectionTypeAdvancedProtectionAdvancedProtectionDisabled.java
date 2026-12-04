package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Type of protection requested by the Bulk Quote Participant (BQP): A = Advanced Protection N = Advanced Protection Disabled Note: If no RP: Bulk Quote Participant (BQP) Protection Subscription message is sent, MX will assume that the BQP did not request an Advanced Protection. BQP will be required to enable the Advanced Protection.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProtectionTypeAdvancedProtectionAdvancedProtectionDisabled {

    /**
     * Advanced Protection
     */
    ADVANCED_PROTECTION('A'),

    /**
     * Advanced Protection Disabled
     */
    ADVANCED_PROTECTION_DISABLED('N');

    private static final ProtectionTypeAdvancedProtectionAdvancedProtectionDisabled[] BY_WIRE = new ProtectionTypeAdvancedProtectionAdvancedProtectionDisabled[256];

    static {
        for (ProtectionTypeAdvancedProtectionAdvancedProtectionDisabled value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ProtectionTypeAdvancedProtectionAdvancedProtectionDisabled(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ProtectionTypeAdvancedProtectionAdvancedProtectionDisabled get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
