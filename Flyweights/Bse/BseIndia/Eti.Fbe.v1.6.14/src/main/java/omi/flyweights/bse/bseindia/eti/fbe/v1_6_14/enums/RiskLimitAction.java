package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the RiskLimitAction values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskLimitAction {

    /**
     * Warning
     */
    WARNING((short) 4),

    /**
     * Queue Inbound
     */
    QUEUE_INBOUND((short) 0),

    /**
     * Reject
     */
    REJECT((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final RiskLimitAction[] BY_WIRE = new RiskLimitAction[256];

    static {
        for (RiskLimitAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RiskLimitAction(short wire) {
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
    public static RiskLimitAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
