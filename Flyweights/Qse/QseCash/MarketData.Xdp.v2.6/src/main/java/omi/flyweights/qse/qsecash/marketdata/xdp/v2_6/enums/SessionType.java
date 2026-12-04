package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Market Session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SessionType {

    /**
     * Early
     */
    EARLY('E'),

    /**
     * Core Session
     */
    CORE_SESSION('C'),

    /**
     * Late
     */
    LATE('L');

    private static final SessionType[] BY_WIRE = new SessionType[256];

    static {
        for (SessionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SessionType(char wire) {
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
    public static SessionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
