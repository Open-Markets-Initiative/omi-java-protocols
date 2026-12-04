package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * Type of protection requested by the Market Maker A: Advanced Protection C: Functionally equivalent to N N: Standard Protection Note: If no Market Maker Protection Subscription message is sent, BOX will assume the Participant requested standard protection (N). BOX will reset the selected protection to standard every morning before the pre-opening phase. A new Market Maker Protection Subscription message will be required to activate advanced protection.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProtectionTypeAdvancedNormal {

    /**
     * Advanced Protection
     */
    ADVANCED_PROTECTION('A'),

    /**
     * Functionally Equivalent To N
     */
    FUNCTIONALLY_EQUIVALENT_TO_N('C'),

    /**
     * Standard Protection
     */
    STANDARD_PROTECTION('N');

    private static final ProtectionTypeAdvancedNormal[] BY_WIRE = new ProtectionTypeAdvancedNormal[256];

    static {
        for (ProtectionTypeAdvancedNormal value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ProtectionTypeAdvancedNormal(char wire) {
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
    public static ProtectionTypeAdvancedNormal get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
