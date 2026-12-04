package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v5_0_2015.enums;

/**
 * Indicates the trading state for the issue at the time of the GLIMPSE transmission.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Halted/Paused across all U.S. equity markets
     */
    HALTED_PAUSED_ACROSS_ALL_US_EQUITY_MARKETS('H'),

    /**
     * Quotation only period for cross-market halt or pause
     */
    QUOTATION_ONLY_PERIOD_FOR_CROSS_MARKET_HALT_OR_PAUSE('Q'),

    /**
     * Trading on NASDAQ
     */
    TRADING_ON_NASDAQ('T');

    private static final TradingState[] BY_WIRE = new TradingState[256];

    static {
        for (TradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingState(char wire) {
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
    public static TradingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
