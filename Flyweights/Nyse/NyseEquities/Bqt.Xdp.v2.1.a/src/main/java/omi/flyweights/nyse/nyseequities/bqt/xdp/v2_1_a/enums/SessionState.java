package omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums;

/**
 * Unused. Defaulted to 0x00.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SessionState {

    /**
     * Early Session State
     */
    EARLY_SESSION_STATE('X'),

    /**
     * Core Session State
     */
    CORE_SESSION_STATE('Y'),

    /**
     * Late Session State
     */
    LATE_SESSION_STATE('Z'),

    /**
     * NULL (0x00), default when the field is not populated
     */
    NO_VALUE('0');

    private static final SessionState[] BY_WIRE = new SessionState[256];

    static {
        for (SessionState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SessionState(char wire) {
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
    public static SessionState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
