package omi.flyweights.eurex.t7.xti.fbe.v14_0.enums;

/**
 * Defines the QuoteEventType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEventType {

    /**
     * Modified side
     */
    MODIFIEDQUOTESIDE((short) 2),

    /**
     * Removed Quote Side
     */
    REMOVEDQUOTESIDE((short) 3),

    /**
     * Partially Filled
     */
    PARTIALLYFILLED((short) 4),

    /**
     * Filled
     */
    FILLED((short) 5),

    /**
     * Quantity removed
     */
    REMOVED_QUANTITY((short) 6),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteEventType[] BY_WIRE = new QuoteEventType[256];

    static {
        for (QuoteEventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteEventType(short wire) {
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
    public static QuoteEventType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
