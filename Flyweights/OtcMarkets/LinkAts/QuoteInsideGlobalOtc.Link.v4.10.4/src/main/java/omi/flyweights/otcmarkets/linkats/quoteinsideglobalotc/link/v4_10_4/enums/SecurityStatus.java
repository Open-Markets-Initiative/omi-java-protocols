package omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_10_4.enums;

/**
 * Current security status.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatus {

    /**
     * Security is active
     */
    ACTIVE('A'),

    /**
     * Quote only
     */
    QUOTE_ONLY('Q'),

    /**
     * Security suspended
     */
    SUSPENDED('S'),

    /**
     * Security halted
     */
    HALTED('H'),

    /**
     * Internal halt
     */
    INTERNAL_HALT('I'),

    /**
     * Security revoked
     */
    REVOKED('R'),

    /**
     * Security deleted
     */
    DELETED('D');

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
