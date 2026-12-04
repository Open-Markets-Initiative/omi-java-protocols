package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Whether all requested messages have been sent.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MissedMessageReportResponseType {

    /**
     * Download Complete
     */
    DOWNLOAD_COMPLETE((byte) 0),

    /**
     * Message Limit Reached
     */
    MESSAGE_LIMIT_REACHED((byte) 1),

    /**
     * Service Unavailable
     */
    SERVICE_UNAVAILABLE((byte) 2);

    private static final MissedMessageReportResponseType[] BY_WIRE = new MissedMessageReportResponseType[256];

    static {
        for (MissedMessageReportResponseType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MissedMessageReportResponseType(byte wire) {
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
    public static MissedMessageReportResponseType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
