package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v2_1_2011_2.enums;

/**
 * Indicates the current trading state for the stock.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentTradingState {

    /**
     * Halted Or Paused Across All Us Equity Markets Sr Os
     */
    HALTED_OR_PAUSED_ACROSS_ALL_US_EQUITY_MARKETS_SR_OS('H'),

    /**
     * Halted Or Paused On Nasdaq Only
     */
    HALTED_OR_PAUSED_ON_NASDAQ_ONLY('V'),

    /**
     * Quotation Only Period For Cross Sro Halt Or Pause
     */
    QUOTATION_ONLY_PERIOD_FOR_CROSS_SRO_HALT_OR_PAUSE('Q'),

    /**
     * Quotation Only Period For Nasdaq Only Halt Or Pause
     */
    QUOTATION_ONLY_PERIOD_FOR_NASDAQ_ONLY_HALT_OR_PAUSE('R'),

    /**
     * Trading On Nasdaq
     */
    TRADING_ON_NASDAQ('T');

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
