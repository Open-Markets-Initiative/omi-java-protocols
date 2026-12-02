package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.enums;

/**
 * Reflects the current trading state for the options security in the Options Market. The allowable values are:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentTradingState {

    /**
     * Halt in effect
     */
    HALT('H'),

    /**
     * Trading on PHLX ®
     */
    TRADING('T'),

    /**
     * Buy Side Trading Suspended/Exhausted –i.e. Buy orders are not executable and Buy side book is non Firm.
     */
    BUY_SIDE_TRADING_SUSPENDED_EXHAUSTED('B'),

    /**
     * Sell Side Trading Suspended/Exhausted –i.e. Sell orders are not executable and Sell side book is non Firm.
     */
    SELL_SIDE_TRADING_SUSPENDED_EXHAUSTED('S');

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
