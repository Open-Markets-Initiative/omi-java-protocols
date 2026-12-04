package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.enums;

/**
 * Reflects the current trading state for the options security in the Nasdaq Options Market. The allowable values are:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentTradingState {

    /**
     * Halt in effect
     */
    HALT_IN_EFFECT('H'),

    /**
     * Trading on Nasdaq
     */
    TRADING_ON_NASDAQ('T'),

    /**
     * Buy Side Trading Suspended, that is buy orders are not executable
     */
    BUY_SIDE_TRADING_SUSPENDED('B'),

    /**
     * Sell Side Trading Suspended, that is sell orders are not executable
     */
    SELL_SIDE_TRADING_SUSPENDED('S');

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
