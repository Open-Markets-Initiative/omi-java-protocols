package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Outcome of the missed message transmission
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransmissionStatus {

    /**
     * All Messages Transmitted
     */
    ALL_MESSAGES_TRANSMITTED((short) 0),

    /**
     * Message Limit Reached
     */
    MESSAGE_LIMIT_REACHED((short) 1),

    /**
     * Service Unavailable
     */
    SERVICE_UNAVAILABLE((short) 3);

    private static final TransmissionStatus[] BY_WIRE = new TransmissionStatus[256];

    static {
        for (TransmissionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TransmissionStatus(short wire) {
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
    public static TransmissionStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
