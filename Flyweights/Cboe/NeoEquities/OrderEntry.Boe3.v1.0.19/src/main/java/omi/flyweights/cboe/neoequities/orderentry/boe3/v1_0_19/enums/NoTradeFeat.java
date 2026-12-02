package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Defines how to prevent a self-trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NoTradeFeat {

    /**
     * Suppress From Tape
     */
    SUPPRESS_FROM_TAPE('T'),

    /**
     * Cancel Newest
     */
    CANCEL_NEWEST('N'),

    /**
     * Cancel Oldest
     */
    CANCEL_OLDEST('O'),

    /**
     * Decrement Larger Cancel Smaller
     */
    DECREMENT_LARGER_CANCEL_SMALLER('D'),

    /**
     * No Self Trade Protection
     */
    NO_SELF_TRADE_PROTECTION('U');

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
