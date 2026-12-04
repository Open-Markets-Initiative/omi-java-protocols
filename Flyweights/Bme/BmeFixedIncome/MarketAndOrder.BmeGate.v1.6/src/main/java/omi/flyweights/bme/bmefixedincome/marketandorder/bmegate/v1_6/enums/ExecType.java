package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Confirmation type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecType {

    /**
     * New Order Confirmation
     */
    NEW_ORDER_CONFIRMATION('A'),

    /**
     * Order Cancellation
     */
    ORDER_CANCELLATION('B'),

    /**
     * Order Refresh Due To Change Of Book
     */
    ORDER_REFRESH_DUE_TO_CHANGE_OF_BOOK('C'),

    /**
     * Order Modification
     */
    ORDER_MODIFICATION('M'),

    /**
     * Order Modification Deleting Intermediated Member
     */
    ORDER_MODIFICATION_DELETING_INTERMEDIATED_MEMBER('G'),

    /**
     * Order Modification Changing Intermediated Member
     */
    ORDER_MODIFICATION_CHANGING_INTERMEDIATED_MEMBER('F'),

    /**
     * Order Refresh
     */
    ORDER_REFRESH('R'),

    /**
     * Stop Order Triggered At The Close Order Activation
     */
    STOP_ORDER_TRIGGERED_AT_THE_CLOSE_ORDER_ACTIVATION('D'),

    /**
     * Order Rejection
     */
    ORDER_REJECTION('8'),

    /**
     * Order Pending Validation
     */
    ORDER_PENDING_VALIDATION('N'),

    /**
     * Order Modification Pending Validation
     */
    ORDER_MODIFICATION_PENDING_VALIDATION('P'),

    /**
     * Order Refresh Due To New Display Qty
     */
    ORDER_REFRESH_DUE_TO_NEW_DISPLAY_QTY('V'),

    /**
     * Beginning Of Day Order Refresh
     */
    BEGINNING_OF_DAY_ORDER_REFRESH('I'),

    /**
     * Expired Order
     */
    EXPIRED_ORDER('X'),

    /**
     * Order Status
     */
    ORDER_STATUS('W');

    private static final ExecType[] BY_WIRE = new ExecType[256];

    static {
        for (ExecType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecType(char wire) {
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
    public static ExecType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
