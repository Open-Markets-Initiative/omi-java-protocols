package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums;

/**
 * TradingSession
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSession {

    /**
     * Overnight
     */
    OVERNIGHT('0'),

    /**
     * Opening
     */
    OPENING('1'),

    /**
     * Trading
     */
    TRADING('2'),

    /**
     * PostTrading
     */
    POST_TRADING('3'),

    /**
     * Closed
     */
    CLOSED('4');

    private static final TradingSession[] BY_WIRE = new TradingSession[256];

    static {
        for (TradingSession value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingSession(char wire) {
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
    public static TradingSession get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
