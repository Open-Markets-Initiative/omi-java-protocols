package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Valid only in retransmission reply messages.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Resendstatus {

    /**
     * All complete
     */
    ALL_COMPLETE((short) 1),

    /**
     * Partially complete (part of the requested data was not returned)
     */
    PARTIALLY_COMPLETE_PART_OF_THE_REQUESTED_DATA_WAS_NOT_RETURNED((short) 2),

    /**
     * No permission
     */
    NO_PERMISSION((short) 3),

    /**
     * Data not available
     */
    DATA_NOT_AVAILABLE((short) 4),

    /**
     * A retransmission request is being processed
     */
    A_RETRANSMISSION_REQUEST_IS_BEING_PROCESSED((short) 5),

    /**
     * Other
     */
    OTHER((short) 99);

    private static final Resendstatus[] BY_WIRE = new Resendstatus[256];

    static {
        for (Resendstatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Resendstatus(short wire) {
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
    public static Resendstatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
