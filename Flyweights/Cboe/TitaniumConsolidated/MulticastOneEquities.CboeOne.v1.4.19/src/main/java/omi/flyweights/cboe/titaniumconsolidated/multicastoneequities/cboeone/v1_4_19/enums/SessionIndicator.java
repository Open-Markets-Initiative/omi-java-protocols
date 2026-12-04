package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.enums;

/**
 * R=Regular trading session P=Pre- or post-market session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SessionIndicator {

    /**
     * Regular Trading Session
     */
    REGULAR_TRADING_SESSION('R'),

    /**
     * Pre Or Post Market Session
     */
    PRE_OR_POST_MARKET_SESSION('P');

    private static final SessionIndicator[] BY_WIRE = new SessionIndicator[256];

    static {
        for (SessionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SessionIndicator(char wire) {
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
    public static SessionIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
