package omi.flyweights.nasdaq.uqdf.output.utp.v4_1_a.enums;

/**
 * Trading Action Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingActionStateIndicator {

    /**
     * Trading Halt
     */
    TRADING_HALT('H'),

    /**
     * Quotation Resumption Including After Ema
     */
    QUOTATION_RESUMPTION_INCLUDING_AFTER_EMA('Q'),

    /**
     * Trading Resumption
     */
    TRADING_RESUMPTION('T'),

    /**
     * Volatility Trading Pause
     */
    VOLATILITY_TRADING_PAUSE('P');

    private static final TradingActionStateIndicator[] BY_WIRE = new TradingActionStateIndicator[256];

    static {
        for (TradingActionStateIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingActionStateIndicator(char wire) {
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
    public static TradingActionStateIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
