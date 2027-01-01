package omi.flyweights.eurex.t7.eti.fbe.v14_1.enums;

/**
 * Defines the SessionSubMode values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionSubMode {

    /**
     * Regular Trading Session
     */
    REGULAR_TRADING_SESSION((short) 0),

    /**
     * Regular Back Office Session
     */
    REGULAR_BACK_OFFICE_SESSION((short) 2),

    /**
     * Sponsored Access Trading Session
     */
    SPONSORED_ACCESS_TRADING_SESSION((short) 4),

    /**
     * Sponsored Access Back Office Session
     */
    SPONSORED_ACCESS_BACK_OFFICE_SESSION((short) 5),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SessionSubMode[] BY_WIRE = new SessionSubMode[256];

    static {
        for (SessionSubMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionSubMode(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SessionSubMode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
