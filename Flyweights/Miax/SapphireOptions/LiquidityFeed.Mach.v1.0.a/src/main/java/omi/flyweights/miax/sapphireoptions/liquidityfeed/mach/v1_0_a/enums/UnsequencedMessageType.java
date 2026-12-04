package omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.enums;

/**
 * Market-data Refresh request/response discriminator carried over the SesM unsequenced channel (Request Type R, Response Type r, End of Refresh E)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Sent by the firm over the SLF Retransmission Interface (SesM Unsequenced Data Packet) to request a Last Value Refresh of a particular data set identified by Refresh Message Type.
     */
    REFRESH_REQUEST_MESSAGE('R'),

    /**
     * Sent by MIAX Sapphire over the SLF Retransmission Interface (SesM Unsequenced Data Packet) carrying one Application Message that satisfies a previous Refresh Request. When the Refresh Message Type is 'O' (Order Book Refresh), the response is a series of messages (System Time, latest System State, Series Update, Underlying Trading Status Notifications, Complex Strategy Definitions, open Simple orders, and open Complex orders) sharing the last sequence number from the live feed at the time of the request. Note: MIAX Sapphire PDF assigns Response Type "R" (uppercase) to this message, colliding with the Request Type "R" byte; lowercase "r" is used here to match the Pearl convention for case-distinct discrimination.
     */
    REFRESH_RESPONSE_MESSAGE('r'),

    /**
     * Sent by MIAX Sapphire over the SLF Retransmission Interface (SesM Unsequenced Data Packet) when the refresh response is complete.
     */
    END_OF_REFRESH_NOTIFICATION_MESSAGE('E');

    private static final UnsequencedMessageType[] BY_WIRE = new UnsequencedMessageType[256];

    static {
        for (UnsequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnsequencedMessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static UnsequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
