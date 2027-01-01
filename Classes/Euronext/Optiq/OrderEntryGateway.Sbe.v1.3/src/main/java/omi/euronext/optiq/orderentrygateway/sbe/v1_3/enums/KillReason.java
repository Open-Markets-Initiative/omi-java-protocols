package omi.euronext.optiq.orderentrygateway.sbe.v1_3.enums;

import java.util.Optional;

/**
 * killReason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum KillReason {

    /**
     * Order_Cancelled_by_Client
     */
    ORDER_CANCELLED_BY_CLIENT(1, "Order_Cancelled_by_Client"),

    /**
     * Order_Expired
     */
    ORDER_EXPIRED(2, "Order_Expired"),

    /**
     * Order_Cancelled_by_Market_Operations
     */
    ORDER_CANCELLED_BY_MARKET_OPERATIONS(3, "Order_Cancelled_by_Market_Operations"),

    /**
     * Order_Eliminated_due_to_Corporate_Event
     */
    ORDER_ELIMINATED_DUE_TO_CORPORATE_EVENT(4, "Order_Eliminated_due_to_Corporate_Event"),

    /**
     * Done_for_day
     */
    DONE_FOR_DAY(5, "Done_for_day"),

    /**
     * Cancelled_MTL_in_an_empty_Order_Book
     */
    CANCELLED_MTL_IN_AN_EMPTY_ORDER_BOOK(6, "Cancelled_MTL_in_an_empty_Order_Book"),

    /**
     * Cancelled_by_STP
     */
    CANCELLED_BY_STP(7, "Cancelled_by_STP"),

    /**
     * Remaining_quantity_killed_IOC
     */
    REMAINING_QUANTITY_KILLED_IOC(8, "Remaining_quantity_killed_IOC"),

    /**
     * Beginning_of_PAKO_Period
     */
    BEGINNING_OF_PAKO_PERIOD(9, "Beginning_of_PAKO_Period"),

    /**
     * Order_Cancelled_due_to_Cancel_On_Disconnect_Mechanism
     */
    ORDER_CANCELLED_DUE_TO_CANCEL_ON_DISCONNECT_MECHANISM(11, "Order_Cancelled_due_to_Cancel_On_Disconnect_Mechanism"),

    /**
     * RFQ_expired_
     */
    RFQ_EXPIRED(12, "RFQ_expired_"),

    /**
     * RFQ_partially_or_fully_matched_with_other_counterparts
     */
    RFQ_PARTIALLY_OR_FULLY_MATCHED_WITH_OTHER_COUNTERPARTS(13, "RFQ_partially_or_fully_matched_with_other_counterparts"),

    /**
     * RFQ_cancelled_by_the_issuer
     */
    RFQ_CANCELLED_BY_THE_ISSUER(14, "RFQ_cancelled_by_the_issuer"),

    /**
     * RFQ_Not_matched_due_to_issuer_orders_features
     */
    RFQ_NOT_MATCHED_DUE_TO_ISSUER_ORDERS_FEATURES(15, "RFQ_Not_matched_due_to_issuer_orders_features"),

    /**
     * Quote_cancelled_due_to_Knock_Out
     */
    QUOTE_CANCELLED_DUE_TO_KNOCK_OUT(16, "Quote_cancelled_due_to_Knock_Out"),

    /**
     * Order_cancelled_due_to_a_Kill_command
     */
    ORDER_CANCELLED_DUE_TO_A_KILL_COMMAND(17, "Order_cancelled_due_to_a_Kill_command");

    private final int wire;

    private final String description;

    KillReason(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<KillReason> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(ORDER_CANCELLED_BY_CLIENT);
            case 2 -> Optional.of(ORDER_EXPIRED);
            case 3 -> Optional.of(ORDER_CANCELLED_BY_MARKET_OPERATIONS);
            case 4 -> Optional.of(ORDER_ELIMINATED_DUE_TO_CORPORATE_EVENT);
            case 5 -> Optional.of(DONE_FOR_DAY);
            case 6 -> Optional.of(CANCELLED_MTL_IN_AN_EMPTY_ORDER_BOOK);
            case 7 -> Optional.of(CANCELLED_BY_STP);
            case 8 -> Optional.of(REMAINING_QUANTITY_KILLED_IOC);
            case 9 -> Optional.of(BEGINNING_OF_PAKO_PERIOD);
            case 11 -> Optional.of(ORDER_CANCELLED_DUE_TO_CANCEL_ON_DISCONNECT_MECHANISM);
            case 12 -> Optional.of(RFQ_EXPIRED);
            case 13 -> Optional.of(RFQ_PARTIALLY_OR_FULLY_MATCHED_WITH_OTHER_COUNTERPARTS);
            case 14 -> Optional.of(RFQ_CANCELLED_BY_THE_ISSUER);
            case 15 -> Optional.of(RFQ_NOT_MATCHED_DUE_TO_ISSUER_ORDERS_FEATURES);
            case 16 -> Optional.of(QUOTE_CANCELLED_DUE_TO_KNOCK_OUT);
            case 17 -> Optional.of(ORDER_CANCELLED_DUE_TO_A_KILL_COMMAND);
            default -> Optional.empty();
        };
    }
}
