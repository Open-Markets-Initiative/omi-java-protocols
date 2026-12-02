package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums;

/**
 * A flag that indicates whether this is an original, retransmitted, or ‘replayed’ message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeliveryFlag {

    /**
     * Pillar Heartbeat Message
     */
    HEARTBEAT((short) 1),

    /**
     * Pillar Failover
     */
    PILLAR_FAILOVER((short) 10),

    /**
     * Original Message
     */
    ORIGINAL_MESSAGE((short) 11),

    /**
     * Sequence Number Reset Message
     */
    SEQUENCE_NUMBER_RESET_MESSAGE((short) 12),

    /**
     * Only one packet in retransmission sequence
     */
    ONE_RETRANSMISSION_PACKET((short) 13),

    /**
     * Part of a retransmission sequence
     */
    RETRANSMISSION_SEQUENCE_MESSAGE((short) 15),

    /**
     * One packet in Refresh sequence
     */
    ONE_REFRESH_PACKET((short) 17),

    /**
     * Start of Refresh sequence
     */
    REFRESH_SEQUENCE_START((short) 18),

    /**
     * Part of a Refresh sequence
     */
    REFRESH_SEQUENCE_MESSAGE((short) 19),

    /**
     * End of Refresh Sequence
     */
    REFRESH_SEQUENCE_END((short) 20),

    /**
     * Message Unavailable
     */
    MESSAGE_UNAVAILABLE((short) 21);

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
