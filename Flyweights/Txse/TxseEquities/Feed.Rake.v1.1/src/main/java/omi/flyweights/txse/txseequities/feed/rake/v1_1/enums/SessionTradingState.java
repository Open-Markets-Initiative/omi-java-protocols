package omi.flyweights.txse.txseequities.feed.rake.v1_1.enums;

/**
 * Enum SessionTradingState. Market-wide trading state indicating the default state for all symbols (individual symbols may have additional restrictions).
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SessionTradingState {

    /**
     * Market session is closed - outside of trading hours or not yet opened.
     */
    CLOSED((byte) 0),

    /**
     * Market session is open and trading is active (individual symbols may still be halted/paused).
     */
    TRADING((byte) 1),

    /**
     * Market-wide trading halt - all symbols halted (circuit breaker or system-wide halt).
     */
    HALTED((byte) 2);

    private static final SessionTradingState[] BY_WIRE = new SessionTradingState[256];

    static {
        for (SessionTradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SessionTradingState(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SessionTradingState get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
