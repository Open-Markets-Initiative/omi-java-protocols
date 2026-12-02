package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Defines the behavior of self-trade prevention when using NoTradeKey. If option E is selected, resulting trades are suppressed on public market data, and ExecuteMatch appendage will be returned to entry firm. Default N (Cancel Newest)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NoTradeFeat {

    /**
     * Cancel Newest
     */
    CANCEL_NEWEST('N'),

    /**
     * Cancel Oldest
     */
    CANCEL_OLDEST('O'),

    /**
     * Decrement and Cancel
     */
    DECREMENT_AND_CANCEL('D'),

    /**
     * Execute Trade
     */
    EXECUTE_TRADE('E');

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
