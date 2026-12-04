package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Acknowledgement event type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckType {

    /**
     * New Interest acknowledgement
     */
    NEW_INTEREST((short) 1),

    /**
     * Order priority update with new OrderID
     */
    ORDER_PRIORITY_UPDATE_NEW_ORDER_ID((short) 2),

    /**
     * Order priority update with same OrderID
     */
    ORDER_PRIORITY_UPDATE_SAME_ORDER_ID((short) 3),

    /**
     * Bulk cancel acknowledgement
     */
    BULK_CANCEL_ACK((short) 4),

    /**
     * Cancel request is pending
     */
    PENDING_CANCEL((short) 5),

    /**
     * Cancel/Replace request is pending
     */
    PENDING_REPLACE((short) 6),

    /**
     * Modify request is pending
     */
    PENDING_MODIFY((short) 7),

    /**
     * Order successfully replaced
     */
    REPLACED((short) 8),

    /**
     * Order successfully modified
     */
    MODIFIED((short) 9),

    /**
     * Order canceled
     */
    CANCELED((short) 11),

    /**
     * Order done for day
     */
    DONE_FOR_DAY((short) 12),

    /**
     * GTC renewal or restatement
     */
    GTC_RENEWAL_OR_RESTATEMENT((short) 17),

    /**
     * individual Market Maker quote Reject
     */
    INDIVIDUAL_MARKET_MAKER_QUOTE_REJECT((short) 18);

    private static final AckType[] BY_WIRE = new AckType[256];

    static {
        for (AckType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AckType(short wire) {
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
    public static AckType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
