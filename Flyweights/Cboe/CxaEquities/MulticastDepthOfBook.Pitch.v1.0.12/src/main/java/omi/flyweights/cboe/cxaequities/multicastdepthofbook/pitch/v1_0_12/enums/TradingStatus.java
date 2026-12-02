package omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums;

/**
 * Trading status of the session for the symbol.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Pre Market
     */
    PRE_MARKET('A'),

    /**
     * Trading
     */
    TRADING('T'),

    /**
     * Moc Trading
     */
    MOC_TRADING('M'),

    /**
     * Post Market
     */
    POST_MARKET('P'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Trading Suspended
     */
    TRADING_SUSPENDED('S'),

    /**
     * Pre Open
     */
    PRE_OPEN('O'),

    /**
     * Pre Close
     */
    PRE_CLOSE('E');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
