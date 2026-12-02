package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * Ignored if NoTradeKey is not set. Declares the handling of self-trading
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NoTradeFeat {

    /**
     * No Self Trade Protection
     */
    NO_SELF_TRADE_PROTECTION('U'),

    /**
     * Cancel Newest
     */
    CANCEL_NEWEST('N'),

    /**
     * Cancel Oldest
     */
    CANCEL_OLDEST('O'),

    /**
     * Cancel Both
     */
    CANCEL_BOTH('B'),

    /**
     * Cancel Smallest
     */
    CANCEL_SMALLEST('S'),

    /**
     * Decrement Larger Cancel Smaller
     */
    DECREMENT_LARGER_CANCEL_SMALLER('D'),

    /**
     * Do not restate OrderQty.
     */
    SAME_AS_D_ABOVE_BUT_ONLY_DECREMENT_LEAVES_QTY('d'),

    /**
     * the resultant trade is reported to CHESS as a booking purpose trade and as a cancel on public market data feeds.
     */
    BOOKING_PURPOSE_TRADE('X'),

    /**
     * NULL (0x00), Apply the port default.
     */
    APPLY_THE_PORT_DEFAULT('0');

    private static final NoTradeFeat[] BY_WIRE = new NoTradeFeat[256];

    static {
        for (NoTradeFeat value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NoTradeFeat(char wire) {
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
    public static NoTradeFeat get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
