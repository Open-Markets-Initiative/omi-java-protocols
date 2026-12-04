package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums;

/**
 * Trading Action Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingActionCode {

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

    private static final TradingActionCode[] BY_WIRE = new TradingActionCode[256];

    static {
        for (TradingActionCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingActionCode(char wire) {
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
    public static TradingActionCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
