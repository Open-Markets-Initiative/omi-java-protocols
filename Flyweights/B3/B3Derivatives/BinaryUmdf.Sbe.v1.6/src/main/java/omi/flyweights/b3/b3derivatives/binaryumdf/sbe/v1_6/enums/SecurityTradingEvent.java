package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.enums;

/**
 * securityTradingEvent
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingEvent {

    /**
     * Change of Trading Session.
     */
    TRADING_SESSION_CHANGE((short) 4),

    /**
     * Security Status maintained separately from Group Status.
     */
    SECURITY_STATUS_CHANGE((short) 101),

    /**
     * Security Status following Group Status.
     */
    SECURITY_REJOINS_SECURITY_GROUP_STATUS((short) 102),

    /**
     * securityTradingEvent
     */
    NO_VALUE((short) 255);

    private static final SecurityTradingEvent[] BY_WIRE = new SecurityTradingEvent[256];

    static {
        for (SecurityTradingEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingEvent(short wire) {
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
    public static SecurityTradingEvent get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
