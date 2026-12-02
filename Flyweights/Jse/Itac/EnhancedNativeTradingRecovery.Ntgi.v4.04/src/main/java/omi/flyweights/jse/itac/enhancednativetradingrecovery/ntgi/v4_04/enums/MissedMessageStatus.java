package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Outcome of the missed message request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MissedMessageStatus {

    /**
     * Request Accepted Successful
     */
    REQUEST_ACCEPTED_SUCCESSFUL((short) 0),

    /**
     * Request Limit Reached
     */
    REQUEST_LIMIT_REACHED((short) 1),

    /**
     * Invalid Partition Id
     */
    INVALID_PARTITION_ID((short) 2),

    /**
     * Service Unavailable
     */
    SERVICE_UNAVAILABLE((short) 3);

    private static final MissedMessageStatus[] BY_WIRE = new MissedMessageStatus[256];

    static {
        for (MissedMessageStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MissedMessageStatus(short wire) {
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
    public static MissedMessageStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
