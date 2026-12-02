package omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.enums;

/**
 * A flag that indicates whether this is an original, retransmitted, or ‘replayed’ message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeliveryFlag {

    /**
     * Heartbeat
     */
    HEARTBEAT((short) 1),

    /**
     * Contains original and Refresh msgs
     */
    CONTAINS_ORIGINAL_AND_REFRESH_MSGS((short) 2),

    /**
     * Contains only Refresh messages
     */
    CONTAINS_ONLY_REFRESH_MESSAGES((short) 3),

    /**
     * XDP Failover
     */
    XDP_FAILOVER((short) 10),

    /**
     * Contains only original messages
     */
    CONTAINS_ONLY_ORIGINAL_MESSAGES((short) 11),

    /**
     * Sequence Number Reset Message
     */
    SEQUENCE_NUMBER_RESET_MESSAGE((short) 12);

    private static final DeliveryFlag[] BY_WIRE = new DeliveryFlag[256];

    static {
        for (DeliveryFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DeliveryFlag(short wire) {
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
    public static DeliveryFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
