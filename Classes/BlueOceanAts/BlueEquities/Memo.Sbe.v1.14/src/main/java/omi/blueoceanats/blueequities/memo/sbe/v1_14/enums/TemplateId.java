package omi.blueoceanats.blueequities.memo.sbe.v1_14.enums;

import java.util.Optional;

/**
 * T8 Identifier of the message template
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE((short) 1, "NewOrderSingleMessage"),

    /**
     * OrderCancelReplaceRequestMessage
     */
    ORDER_CANCEL_REPLACE_REQUEST_MESSAGE((short) 2, "OrderCancelReplaceRequestMessage"),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE((short) 3, "OrderCancelRequestMessage"),

    /**
     * MassCancelRequestMessage
     */
    MASS_CANCEL_REQUEST_MESSAGE((short) 4, "MassCancelRequestMessage"),

    /**
     * ExecutionReport_PendingNewMessage
     */
    EXECUTION_REPORT_PENDING_NEW_MESSAGE((short) 5, "ExecutionReport_PendingNewMessage"),

    /**
     * ExecutionReport_NewMessage
     */
    EXECUTION_REPORT_NEW_MESSAGE((short) 6, "ExecutionReport_NewMessage"),

    /**
     * ExecutionReport_RejectedMessage
     */
    EXECUTION_REPORT_REJECTED_MESSAGE((short) 7, "ExecutionReport_RejectedMessage"),

    /**
     * ExecutionReport_TradeMessage
     */
    EXECUTION_REPORT_TRADE_MESSAGE((short) 8, "ExecutionReport_TradeMessage"),

    /**
     * ExecutionReport_PendingCancelMessage
     */
    EXECUTION_REPORT_PENDING_CANCEL_MESSAGE((short) 9, "ExecutionReport_PendingCancelMessage"),

    /**
     * PendingMassCancelMessage
     */
    PENDING_MASS_CANCEL_MESSAGE((short) 10, "PendingMassCancelMessage"),

    /**
     * ExecutionReport_CanceledMessage
     */
    EXECUTION_REPORT_CANCELED_MESSAGE((short) 11, "ExecutionReport_CanceledMessage"),

    /**
     * MassCancelDoneMessage
     */
    MASS_CANCEL_DONE_MESSAGE((short) 12, "MassCancelDoneMessage"),

    /**
     * ExecutionReport_PendingReplaceMessage
     */
    EXECUTION_REPORT_PENDING_REPLACE_MESSAGE((short) 13, "ExecutionReport_PendingReplaceMessage"),

    /**
     * ExecutionReport_ReplacedMessage
     */
    EXECUTION_REPORT_REPLACED_MESSAGE((short) 14, "ExecutionReport_ReplacedMessage"),

    /**
     * ExecutionReport_TradeCorrectionMessage
     */
    EXECUTION_REPORT_TRADE_CORRECTION_MESSAGE((short) 15, "ExecutionReport_TradeCorrectionMessage"),

    /**
     * ExecutionReport_TradeBreakMessage
     */
    EXECUTION_REPORT_TRADE_BREAK_MESSAGE((short) 16, "ExecutionReport_TradeBreakMessage"),

    /**
     * ExecutionReport_RestatementMessage
     */
    EXECUTION_REPORT_RESTATEMENT_MESSAGE((short) 17, "ExecutionReport_RestatementMessage"),

    /**
     * OrderCancelRejectMessage
     */
    ORDER_CANCEL_REJECT_MESSAGE((short) 18, "OrderCancelRejectMessage"),

    /**
     * MassCancelRejectMessage
     */
    MASS_CANCEL_REJECT_MESSAGE((short) 20, "MassCancelRejectMessage");

    private final short wire;

    private final String description;

    TemplateId(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<TemplateId> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NEW_ORDER_SINGLE_MESSAGE);
            case 2 -> Optional.of(ORDER_CANCEL_REPLACE_REQUEST_MESSAGE);
            case 3 -> Optional.of(ORDER_CANCEL_REQUEST_MESSAGE);
            case 4 -> Optional.of(MASS_CANCEL_REQUEST_MESSAGE);
            case 5 -> Optional.of(EXECUTION_REPORT_PENDING_NEW_MESSAGE);
            case 6 -> Optional.of(EXECUTION_REPORT_NEW_MESSAGE);
            case 7 -> Optional.of(EXECUTION_REPORT_REJECTED_MESSAGE);
            case 8 -> Optional.of(EXECUTION_REPORT_TRADE_MESSAGE);
            case 9 -> Optional.of(EXECUTION_REPORT_PENDING_CANCEL_MESSAGE);
            case 10 -> Optional.of(PENDING_MASS_CANCEL_MESSAGE);
            case 11 -> Optional.of(EXECUTION_REPORT_CANCELED_MESSAGE);
            case 12 -> Optional.of(MASS_CANCEL_DONE_MESSAGE);
            case 13 -> Optional.of(EXECUTION_REPORT_PENDING_REPLACE_MESSAGE);
            case 14 -> Optional.of(EXECUTION_REPORT_REPLACED_MESSAGE);
            case 15 -> Optional.of(EXECUTION_REPORT_TRADE_CORRECTION_MESSAGE);
            case 16 -> Optional.of(EXECUTION_REPORT_TRADE_BREAK_MESSAGE);
            case 17 -> Optional.of(EXECUTION_REPORT_RESTATEMENT_MESSAGE);
            case 18 -> Optional.of(ORDER_CANCEL_REJECT_MESSAGE);
            case 20 -> Optional.of(MASS_CANCEL_REJECT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
