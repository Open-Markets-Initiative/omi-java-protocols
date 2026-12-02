package omi.flyweights.eurex.t7.xti.fbe.v11_0.enums;

/**
 * Defines the QuoteCondition values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * Active
     */
    ACTIVE('A'),

    /**
     * Closed
     */
    CLOSED('B'),

    /**
     * Suspended
     */
    SUSPENDED('z'),

    /**
     * Expired
     */
    EXPIRED('8'),

    /**
     * Locked
     */
    LOCKED('E');

    private static final QuoteCondition[] BY_WIRE = new QuoteCondition[256];

    static {
        for (QuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteCondition(char wire) {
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
    public static QuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
