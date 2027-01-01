package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * AggregatedBook
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AggregatedBook {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * AggregatedBook
     */
    NO_VALUE((short) 255);

    private static final AggregatedBook[] BY_WIRE = new AggregatedBook[256];

    static {
        for (AggregatedBook value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AggregatedBook(short wire) {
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
    public static AggregatedBook get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
