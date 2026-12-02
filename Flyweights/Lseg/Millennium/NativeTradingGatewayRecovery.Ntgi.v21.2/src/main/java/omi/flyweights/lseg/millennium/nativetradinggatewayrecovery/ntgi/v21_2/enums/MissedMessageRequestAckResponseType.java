package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Defines the MissedMessageRequestAckResponseType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MissedMessageRequestAckResponseType {

    /**
     * Successful
     */
    SUCCESSFUL((short) 0),

    /**
     * Recovery Request Limit Reached
     */
    RECOVERY_REQUEST_LIMIT_REACHED((short) 1),

    /**
     * Invalid App Id
     */
    INVALID_APP_ID((short) 2),

    /**
     * Service Unavailable
     */
    SERVICE_UNAVAILABLE((short) 3);

    private static final MissedMessageRequestAckResponseType[] BY_WIRE = new MissedMessageRequestAckResponseType[256];

    static {
        for (MissedMessageRequestAckResponseType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MissedMessageRequestAckResponseType(short wire) {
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
    public static MissedMessageRequestAckResponseType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
