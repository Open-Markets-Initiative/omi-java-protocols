package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.enums;

/**
 * ackType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckType {

    /**
     * New_Order_Ack
     */
    NEW_ORDER_ACK((short) 0),

    /**
     * Replace_Ack
     */
    REPLACE_ACK((short) 1),

    /**
     * Order_Creation_By_Market_Operations
     */
    ORDER_CREATION_BY_MARKET_OPERATIONS((short) 2),

    /**
     * Stop_Triggered_Ack
     */
    STOP_TRIGGERED_ACK((short) 3),

    /**
     * Collar_Confirmation_Ack
     */
    COLLAR_CONFIRMATION_ACK((short) 4),

    /**
     * Refilled_Iceberg_Ack
     */
    REFILLED_ICEBERG_ACK((short) 5),

    /**
     * MTL_Second_Ack
     */
    MTL_SECOND_ACK((short) 6),

    /**
     * KnockIn_By_Issuer_KIBI_Ack
     */
    KNOCK_IN_BY_ISSUER_KIBI_ACK((short) 7),

    /**
     * KnockOut_By_Issuer_KOBI_Ack
     */
    KNOCK_OUT_BY_ISSUER_KOBI_ACK((short) 8),

    /**
     * Payment_After_KnockOut_PAKO_Ack
     */
    PAYMENT_AFTER_KNOCK_OUT_PAKO_ACK((short) 9),

    /**
     * Price_Input_Ack
     */
    PRICE_INPUT_ACK((short) 10),

    /**
     * RFQ_Ack
     */
    RFQ_ACK((short) 11),

    /**
     * Bid_Only_Ack
     */
    BID_ONLY_ACK((short) 12),

    /**
     * Offer_Only_Ack
     */
    OFFER_ONLY_ACK((short) 13),

    /**
     * Iceberg_Transformed_to_Limit
     */
    ICEBERG_TRANSFORMED_TO_LIMIT((short) 14),

    /**
     * Ownership_Request_Ack
     */
    OWNERSHIP_REQUEST_ACK((short) 15),

    /**
     * VFU_VFC_Triggered_Ack
     */
    VFU_VFC_TRIGGERED_ACK((short) 16),

    /**
     * Open_Order_Request_Ack
     */
    OPEN_ORDER_REQUEST_ACK((short) 17),

    /**
     * Reload_Ack
     */
    RELOAD_ACK((short) 18),

    /**
     * RFIE_Ack
     */
    RFIE_ACK((short) 21),

    /**
     * Cross_Order_Ack
     */
    CROSS_ORDER_ACK((short) 22),

    /**
     * Move_Dark_to_COB_as_Limit
     */
    MOVE_DARK_TO_COB_AS_LIMIT((short) 23),

    /**
     * Move_Dark_to_COB_as_Market
     */
    MOVE_DARK_TO_COB_AS_MARKET((short) 24),

    /**
     * Parked_due_to_end_of_Session
     */
    PARKED_DUE_TO_END_OF_SESSION((short) 25),

    /**
     * Auto_RFQ_Confirmation_Ack
     */
    AUTO_RFQ_CONFIRMATION_ACK((short) 26),

    /**
     * AVD_Triggered_Ack
     */
    AVD_TRIGGERED_ACK((short) 27),

    /**
     * ackType
     */
    NO_VALUE((short) 255);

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
