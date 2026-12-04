package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Order Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdStatus2 {

    /**
     * Pending No Volume Filled
     */
    PENDING_NO_VOLUME_FILLED('0'),

    /**
     * Rejected
     */
    REJECTED('8'),

    /**
     * Parcially Filled
     */
    PARCIALLY_FILLED('1'),

    /**
     * Totally Filled
     */
    TOTALLY_FILLED('2'),

    /**
     * Cancelled Not Filled
     */
    CANCELLED_NOT_FILLED('4'),

    /**
     * Cancelled Partially Filled
     */
    CANCELLED_PARTIALLY_FILLED('P'),

    /**
     * Non Working Order Pending Validation
     */
    NON_WORKING_ORDER_PENDING_VALIDATION('A'),

    /**
     * Non Working Order Pending Activation
     */
    NON_WORKING_ORDER_PENDING_ACTIVATION('S');

    private static final OrdStatus2[] BY_WIRE = new OrdStatus2[256];

    static {
        for (OrdStatus2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrdStatus2(char wire) {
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
    public static OrdStatus2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
