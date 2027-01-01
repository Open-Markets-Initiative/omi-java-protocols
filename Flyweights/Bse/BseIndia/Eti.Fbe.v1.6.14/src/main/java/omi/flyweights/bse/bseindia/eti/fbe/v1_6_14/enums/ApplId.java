package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the ApplId values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ApplId {

    /**
     * Trade Enhancement Data
     */
    TRADE_ENHANCEMENT((short) 0),

    /**
     * Trade
     */
    TRADE((short) 1),

    /**
     * News
     */
    NEWS((short) 2),

    /**
     * Service Availability
     */
    SERVICE_AVAILABILITY((short) 3),

    /**
     * Session Data
     */
    SESSION_DATA((short) 4),

    /**
     * Listener Data
     */
    LISTENER_DATA((short) 5),

    /**
     * Risk Control
     */
    RISK_CONTROL((short) 6),

    /**
     * Risk Admin
     */
    RISK_ADMIN((short) 8),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ApplId[] BY_WIRE = new ApplId[256];

    static {
        for (ApplId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ApplId(short wire) {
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
    public static ApplId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
