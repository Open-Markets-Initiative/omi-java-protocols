package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Expiration style
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpirationStyle {

    /**
     * Standard (third Friday of each month)
     */
    STANDARD('S'),

    /**
     * DAILY
     */
    DAILY('D'),

    /**
     * WEEKLY
     */
    WEEKLY('W'),

    /**
     * Quarterly
     */
    QUATERLY('Q');

    private static final ExpirationStyle[] BY_WIRE = new ExpirationStyle[256];

    static {
        for (ExpirationStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExpirationStyle(char wire) {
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
    public static ExpirationStyle get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
