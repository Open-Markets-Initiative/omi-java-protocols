package omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.enums;

/**
 * Status of the Retransmission response.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetransStatus {

    /**
     * Request Accepted
     */
    REQUEST_ACCEPTED((short) 0),

    /**
     * Unknown Or Unauthorized Channel Id
     */
    UNKNOWN_OR_UNAUTHORIZED_CHANNEL_ID((short) 1),

    /**
     * Messages Not Available
     */
    MESSAGES_NOT_AVAILABLE((short) 2),

    /**
     * Exceeds Maximum Sequence Range
     */
    EXCEEDS_MAXIMUM_SEQUENCE_RANGE((short) 100),

    /**
     * Exceeds Maximum Requests In A Day
     */
    EXCEEDS_MAXIMUM_REQUESTS_IN_A_DAY((short) 101);

    private static final RetransStatus[] BY_WIRE = new RetransStatus[256];

    static {
        for (RetransStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RetransStatus(short wire) {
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
    public static RetransStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
