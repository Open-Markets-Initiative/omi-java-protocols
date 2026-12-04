package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_52.enums;

/**
 * iOIType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IoiType {

    /**
     * Ack
     */
    ACK((short) 1),

    /**
     * Reject
     */
    REJECT((short) 2),

    /**
     * New_IOI_Notification
     */
    NEW_IOI_NOTIFICATION((short) 3),

    /**
     * IOI_Reply_Notification
     */
    IOI_REPLY_NOTIFICATION((short) 4),

    /**
     * IOI_Cancellation_Notification
     */
    IOI_CANCELLATION_NOTIFICATION((short) 5),

    /**
     * IOI_Replacement_Notification
     */
    IOI_REPLACEMENT_NOTIFICATION((short) 6);

    private static final IoiType[] BY_WIRE = new IoiType[256];

    static {
        for (IoiType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IoiType(short wire) {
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
    public static IoiType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
