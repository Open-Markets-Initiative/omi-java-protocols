package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.enums;

/**
 * See Disconnect Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DisconnectReason {

    /**
     * Sequence ID fault
     */
    SEQUENCE_ID_FAULT((short) 1),

    /**
     * Heartbeat fault
     */
    HEARTBEAT_FAULT((short) 2),

    /**
     * Unused (reserved)
     */
    UNUSED_RESERVED((short) 3),

    /**
     * Messaging rate exceeded (reserved)
     */
    MESSAGING_RATE_EXCEEDED_RESERVED((short) 4),

    /**
     * Failed to parse message
     */
    FAILED_TO_PARSE_MESSAGE((short) 5);

    private static final DisconnectReason[] BY_WIRE = new DisconnectReason[256];

    static {
        for (DisconnectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DisconnectReason(short wire) {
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
    public static DisconnectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
