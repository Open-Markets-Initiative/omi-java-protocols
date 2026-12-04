package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

/**
 * B=Buy side sweep, S=Sell side sweep
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy side (Bought on quote executions)
     */
    BUY('B'),

    /**
     * Sell side (Sold on quote executions)
     */
    SELL('S'),

    /**
     * Not Disclosed (Auction Notification)
     */
    NOT_DISCLOSED('*'),

    /**
     * Buy book side (short)
     */
    BUY_SHORT('T'),

    /**
     * Buy book side (short exempt)
     */
    BUY_SHORT_EXEMPT('X'),

    /**
     * Sell book side (short)
     */
    SELL_SHORT('Y'),

    /**
     * Sell book side (short exempt)
     */
    SELL_SHORT_EXEMPT('Z');

    private static final Side[] BY_WIRE = new Side[256];

    static {
        for (Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Side(char wire) {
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
    public static Side get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
