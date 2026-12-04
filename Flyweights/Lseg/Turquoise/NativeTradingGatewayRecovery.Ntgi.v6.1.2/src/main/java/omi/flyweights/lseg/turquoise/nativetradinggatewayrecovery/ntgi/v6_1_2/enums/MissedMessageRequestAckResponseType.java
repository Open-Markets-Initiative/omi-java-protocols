package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Whether the recovery request is successful.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MissedMessageRequestAckResponseType {

    /**
     * Successful
     */
    SUCCESSFUL((byte) 0),

    /**
     * Recovery Request Limit Reached
     */
    RECOVERY_REQUEST_LIMIT_REACHED((byte) 1),

    /**
     * Invalid App Id
     */
    INVALID_APP_ID((byte) 2),

    /**
     * Service Unavailable
     */
    SERVICE_UNAVAILABLE((byte) 3);

    private static final MissedMessageRequestAckResponseType[] BY_WIRE = new MissedMessageRequestAckResponseType[256];

    static {
        for (MissedMessageRequestAckResponseType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MissedMessageRequestAckResponseType(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MissedMessageRequestAckResponseType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
