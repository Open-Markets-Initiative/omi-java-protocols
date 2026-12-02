package omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.enums;

/**
 * Indicates the current trading state for the stock.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Halted across all U.S. equity markets / SROs
     */
    HALTED_ACROSS_ALL_US_EQUITY_MARKETS_SR_OS('H'),

    /**
     * Paused across all U.S. equity markets / SROs (Nasdaq-listed securities only)
     */
    PAUSED_ACROSS_ALL_US_EQUITY_MARKETS_SR_OS('P'),

    /**
     * Quotation only period for cross-SRO halt or pause
     */
    QUOTATION_ONLY_PERIOD_FOR_CROSS_SRO_HALT_OR_PAUSE('Q'),

    /**
     * Trading on Nasdaq PSX
     */
    TRADING_ON_NASDAQ_PSX('T');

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
