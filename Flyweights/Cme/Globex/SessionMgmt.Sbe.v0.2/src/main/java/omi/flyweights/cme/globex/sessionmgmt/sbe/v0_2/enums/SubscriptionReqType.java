package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums;

/**
 * Subscription Request Type indicates to the type of response expected
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SubscriptionReqType {

    /**
     * Snapshot
     */
    SNAPSHOT((short) 0),

    /**
     * Snapshot and updates
     */
    SNAPSHOT_AND_UPDATES((short) 1),

    /**
     * Disable previous subscription
     */
    UNSUBSCRIBE((short) 2);

    private static final SubscriptionReqType[] BY_WIRE = new SubscriptionReqType[256];

    static {
        for (SubscriptionReqType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SubscriptionReqType(short wire) {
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
    public static SubscriptionReqType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
