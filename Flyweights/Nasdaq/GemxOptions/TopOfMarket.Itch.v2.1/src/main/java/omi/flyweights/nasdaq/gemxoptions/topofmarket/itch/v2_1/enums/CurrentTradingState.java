package omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.enums;

/**
 * Reflects the current trading state for the options security in the options market.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentTradingState {

    /**
     * Buy Side Suspended
     */
    BUY_SIDE_SUSPENDED('B'),

    /**
     * Sell-Side Suspended
     */
    SELL_SIDE_SUSPENDED('S'),

    /**
     * Halt in Effect
     */
    HALT_IN_EFFECT('H'),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING('T'),

    /**
     * Pre-Open
     */
    PRE_OPEN('I'),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Re-Opening
     */
    RE_OPENING('R'),

    /**
     * Closed
     */
    CLOSED('X');

    private static final CurrentTradingState[] BY_WIRE = new CurrentTradingState[256];

    static {
        for (CurrentTradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CurrentTradingState(char wire) {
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
    public static CurrentTradingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
