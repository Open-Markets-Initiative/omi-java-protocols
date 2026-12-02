package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums;

/**
 * killReason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum KillReason {

    /**
     * Order_Cancelled_by_Client
     */
    ORDER_CANCELLEDBY_CLIENT(1),

    /**
     * Order_Expired
     */
    ORDER_EXPIRED(2),

    /**
     * Order_Cancelled_by_Market_Operations
     */
    ORDER_CANCELLEDBY_MARKET_OPERATIONS(3),

    /**
     * Order_Eliminated_due_to_Corporate_Event
     */
    ORDER_ELIMINATEDDUETO_CORPORATE_EVENT(4),

    /**
     * Done_for_day
     */
    DONEFORDAY(5),

    /**
     * Cancelled_MTL_in_an_empty_Order_Book
     */
    CANCELLED_MT_LINANEMPTY_ORDER_BOOK(6),

    /**
     * Cancelled_by_STP
     */
    CANCELLEDBY_STP(7),

    /**
     * Remaining_quantity_killed_IOC
     */
    REMAININGQUANTITYKILLED_IOC(8),

    /**
     * Beginning_of_PAKO_Period
     */
    BEGINNINGOF_PAKO_PERIOD(9),

    /**
     * Order_Cancelled_due_to_Cancel_On_Disconnect_Mechanism
     */
    ORDER_CANCELLEDDUETO_CANCEL_ON_DISCONNECT_MECHANISM(11),

    /**
     * RFQ_expired_
     */
    RF_QEXPIRED(12),

    /**
     * RFQ_partially_or_fully_matched_with_other_counterparts
     */
    RF_QPARTIALLYORFULLYMATCHEDWITHOTHERCOUNTERPARTS(13),

    /**
     * RFQ_cancelled_by_the_issuer
     */
    RF_QCANCELLEDBYTHEISSUER(14),

    /**
     * RFQ_Not_matched_due_to_issuer_orders_features
     */
    RFQ_NOTMATCHEDDUETOISSUERORDERSFEATURES(15),

    /**
     * Quote_cancelled_due_to_Knock_Out
     */
    QUOTECANCELLEDDUETO_KNOCK_OUT(16),

    /**
     * Order_cancelled_due_to_a_Kill_command
     */
    ORDERCANCELLEDDUETOA_KILLCOMMAND(17);

    private static final KillReason[] VALUES = values();

    private final int wire;

    KillReason(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static KillReason get(int wire) {
        for (KillReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
