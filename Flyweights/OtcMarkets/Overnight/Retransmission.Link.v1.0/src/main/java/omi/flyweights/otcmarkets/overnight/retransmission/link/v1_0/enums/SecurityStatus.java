package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * Security trading status.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatus {

    /**
     * Active.
     */
    ACTIVE('A'),

    /**
     * Quote Only.
     */
    QUOTE_ONLY('Q'),

    /**
     * Suspended.
     */
    SUSPENDED('S'),

    /**
     * Halted.
     */
    HALTED('H'),

    /**
     * Internal Halt.
     */
    INTERNAL_HALT('I'),

    /**
     * Revoked.
     */
    REVOKED('R'),

    /**
     * Deleted.
     */
    DELETED('D'),

    /**
     * Removed from IDQS.
     */
    REMOVED_FROM_IDQS('X');

    private static final SecurityStatus[] BY_WIRE = new SecurityStatus[256];

    static {
        for (SecurityStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityStatus(char wire) {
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
    public static SecurityStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
