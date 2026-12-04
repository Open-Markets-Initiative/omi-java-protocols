package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Confirmation type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecType2 {

    /**
     * New Order Confirmation
     */
    NEW_ORDER_CONFIRMATION('A'),

    /**
     * Order Cancellation
     */
    ORDER_CANCELLATION('B'),

    /**
     * Order Modification
     */
    ORDER_MODIFICATION('M'),

    /**
     * Order Refresh
     */
    ORDER_REFRESH('R'),

    /**
     * Order Rejection
     */
    ORDER_REJECTION('8'),

    /**
     * Expired Order
     */
    EXPIRED_ORDER('X'),

    /**
     * Order Status
     */
    ORDER_STATUS('W');

    private static final ExecType2[] BY_WIRE = new ExecType2[256];

    static {
        for (ExecType2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecType2(char wire) {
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
    public static ExecType2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
