package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * Whether the trade is new or an edit of one already reported
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * NEW, on a Category A Trade Message
     */
    NEW('N'),

    /**
     * EDIT, on a Category A Trade Message
     */
    EDIT('E'),

    /**
     * CANCEL, the only value a Category I Cancelled Trade Message carries
     */
    CANCEL('C');

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeType(char wire) {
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
    public static TradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
