package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Status of the session configuration acknowledgement
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckStatus {

    /**
     * Start-of-day or unsolicited acknowledgement
     */
    UNSOLICITED((short) 0),

    /**
     * User request accepted
     */
    USER_REQUEST_VALID((short) 1),

    /**
     * User request rejected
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
