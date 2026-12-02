package omi.flyweights.eurex.t7.xti.fbe.v10_0.enums;

/**
 * Defines the QuoteStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteStatus {

    /**
     * Removed
     */
    REMOVED((short) 6),

    /**
     * Expired
     */
    EXPIRED((short) 7),

    /**
     * Active
     */
    ACTIVE((short) 16),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteStatus[] BY_WIRE = new QuoteStatus[256];

    static {
        for (QuoteStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteStatus(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
