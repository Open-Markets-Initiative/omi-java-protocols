package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1.enums;

/**
 * Indicates if the order is a Trade Now order (optional field).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeNow {

    /**
     * Trade Now
     */
    TRADE_NOW('B'),

    /**
     * Not a Trade Now message
     */
    NOT_A_TRADE_NOW('N');

    private static final TradeNow[] BY_WIRE = new TradeNow[256];

    static {
        for (TradeNow value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeNow(char wire) {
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
    public static TradeNow get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
