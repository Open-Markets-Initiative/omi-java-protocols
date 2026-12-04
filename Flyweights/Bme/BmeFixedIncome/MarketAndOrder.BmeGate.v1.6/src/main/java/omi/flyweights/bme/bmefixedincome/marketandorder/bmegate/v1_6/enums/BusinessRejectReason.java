package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Reason for rejection
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BusinessRejectReason {

    /**
     * Other
     */
    OTHER((short) 0),

    /**
     * Unsupported Message Type
     */
    UNSUPPORTED_MESSAGE_TYPE((short) 3),

    /**
     * Invalid Client Data Id
     */
    INVALID_CLIENT_DATA_ID((short) 30),

    /**
     * Sponsored Access
     */
    SPONSORED_ACCESS((short) 31),

    /**
     * Quote Operation Rejected
     */
    QUOTE_OPERATION_REJECTED((short) 32),

    /**
     * Invalid Security
     */
    INVALID_SECURITY((short) 33);

    private static final BusinessRejectReason[] BY_WIRE = new BusinessRejectReason[256];

    static {
        for (BusinessRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BusinessRejectReason(short wire) {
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
    public static BusinessRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
