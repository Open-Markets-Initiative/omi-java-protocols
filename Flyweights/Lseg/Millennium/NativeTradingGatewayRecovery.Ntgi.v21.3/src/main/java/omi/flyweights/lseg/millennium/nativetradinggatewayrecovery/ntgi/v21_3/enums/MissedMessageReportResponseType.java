package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums;

/**
 * Defines the MissedMessageReportResponseType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MissedMessageReportResponseType {

    /**
     * Download Complete
     */
    DOWNLOAD_COMPLETE((short) 0),

    /**
     * Message Limit Reached
     */
    MESSAGE_LIMIT_REACHED((short) 1),

    /**
     * Service Unavailable
     */
    SERVICE_UNAVAILABLE((short) 3);

    private static final MissedMessageReportResponseType[] BY_WIRE = new MissedMessageReportResponseType[256];

    static {
        for (MissedMessageReportResponseType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MissedMessageReportResponseType(short wire) {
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
    public static MissedMessageReportResponseType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
