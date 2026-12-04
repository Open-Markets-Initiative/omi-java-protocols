package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums;

/**
 * Symbol Trading Status (H=Halt, Q=Quotation, T=Trading, P=Volatility Pause)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SymbolState {

    /**
     * Trading Halt
     */
    TRADING_HALT('H'),

    /**
     * Quotation Only
     */
    QUOTATION_ONLY('Q'),

    /**
     * Trading
     */
    TRADING('T'),

    /**
     * Volatility Trading Pause
     */
    VOLATILITY_TRADING_PAUSE('P');

    private static final SymbolState[] BY_WIRE = new SymbolState[256];

    static {
        for (SymbolState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SymbolState(char wire) {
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
    public static SymbolState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
