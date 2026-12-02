package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Acknowledgement status of the session configuration.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckStatus {

    /**
     * Unsolicited / Start of Day
     */
    UNSOLICITED((short) 0),

    /**
     * User Request Valid
     */
    USER_REQUEST_VALID((short) 1),

    /**
     * User Request Invalid (Rejected)
     */
    USER_REQUEST_INVALID((short) 2);

    private static final AckStatus[] BY_WIRE = new AckStatus[256];

    static {
        for (AckStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AckStatus(short wire) {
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
    public static AckStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
