package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1.enums;

/**
 * Indicates the current trading state for the stock.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Halted or paused across all U.S. equity markets / SROs
     */
    HALTED_OR_PAUSED_ALL_MARKETS('H'),

    /**
     * Halted or paused on NASDAQ only
     */
    HALTED_OR_PAUSED_NASDAQ_ONLY('V'),

    /**
     * Quotation only period for cross-SRO halt or pause
     */
    QUOTATION_ONLY_CROSS_SRO('Q'),

    /**
     * Quotation only period for NASDAQ only halt or pause
     */
    QUOTATION_ONLY_NASDAQ_ONLY('R'),

    /**
     * Trading on NASDAQ
     */
    TRADING('T');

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
