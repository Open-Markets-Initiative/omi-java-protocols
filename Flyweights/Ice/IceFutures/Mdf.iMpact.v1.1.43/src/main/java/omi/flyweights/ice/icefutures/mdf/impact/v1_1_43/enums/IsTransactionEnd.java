package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums;

/**
 * This field will always be set to ‘ ‘ for Start of a message bundle.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsTransactionEnd {

    /**
     * Transaction End
     */
    YES('Y'),

    /**
     * Not Transaction End
     */
    NO('N');

    private static final IsTransactionEnd[] BY_WIRE = new IsTransactionEnd[256];

    static {
        for (IsTransactionEnd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsTransactionEnd(char wire) {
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
    public static IsTransactionEnd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
