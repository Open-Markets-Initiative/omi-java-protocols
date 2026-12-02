package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_3.enums;

/**
 * TradingSession
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSession {

    /**
     * Trading
     */
    TRADING('1'),

    /**
     * Closed
     */
    CLOSED('2');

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
