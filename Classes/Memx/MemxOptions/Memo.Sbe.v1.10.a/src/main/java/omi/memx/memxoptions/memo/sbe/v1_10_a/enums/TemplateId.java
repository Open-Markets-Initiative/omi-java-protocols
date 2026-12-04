package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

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
     * ShortTwoSidedBulkQuoteMessage
     */
    SHORT_TWO_SIDED_BULK_QUOTE_MESSAGE((short) 2, "ShortTwoSidedBulkQuoteMessage"),

    /**
     * LongTwoSidedBulkQuoteMessage
     */
    LONG_TWO_SIDED_BULK_QUOTE_MESSAGE((short) 3, "LongTwoSidedBulkQuoteMessage"),

    /**
     * ShortOneSidedBulkQuoteMessage
     */
    SHORT_ONE_SIDED_BULK_QUOTE_MESSAGE((short) 4, "ShortOneSidedBulkQuoteMessage"),

    /**
     * LongOneSidedBulkQuoteMessage
     */
    LONG_ONE_SIDED_BULK_QUOTE_MESSAGE((short) 5, "LongOneSidedBulkQuoteMessage"),

    /**
     * OrderCancelReplaceRequestMessage
     */
    ORDER_CANCEL_REPLACE_REQUEST_MESSAGE((short) 6, "OrderCancelReplaceRequestMessage"),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE((short) 7, "OrderCancelRequestMessage"),

    /**
     * MassCancelRequestMessage
     */
    MASS_CANCEL_REQUEST_MESSAGE((short) 8, "MassCancelRequestMessage"),

    /**
     * MassCancelClearLockoutRequestMessage
     */
    MASS_CANCEL_CLEAR_LOCKOUT_REQUEST_MESSAGE((short) 9, "MassCancelClearLockoutRequestMessage"),

    /**
     * MassCancelBulkClearAllLockoutsRequestMessage
     */
    MASS_CANCEL_BULK_CLEAR_ALL_LOCKOUTS_REQUEST_MESSAGE((short) 32, "MassCancelBulkClearAllLockoutsRequestMessage"),

    /**
     * MassCancelBulkClearLockoutsByEFIDOrUnderlierRequestMessage
     */
    MASS_CANCEL_BULK_CLEAR_LOCKOUTS_BY_EFID_OR_UNDERLIER_REQUEST_MESSAGE((short) 33, "MassCancelBulkClearLockoutsByEFIDOrUnderlierRequestMessage"),

    /**
     * AllocationInstructionMessage
     */
    ALLOCATION_INSTRUCTION_MESSAGE((short) 10, "AllocationInstructionMessage"),

    /**
     * ExecutionReport_NewMessage
     */
    EXECUTION_REPORT_NEW_MESSAGE((short) 11, "ExecutionReport_NewMessage"),

    /**
     * ExecutionReport_BulkQuote_PendingNewMessage
     */
    EXECUTION_REPORT_BULK_QUOTE_PENDING_NEW_MESSAGE((short) 12, "ExecutionReport_BulkQuote_PendingNewMessage"),

    /**
     * ExecutionReport_BulkQuote_ComponentNewMessage
     */
    EXECUTION_REPORT_BULK_QUOTE_COMPONENT_NEW_MESSAGE((short) 13, "ExecutionReport_BulkQuote_ComponentNewMessage"),

    /**
     * ExecutionReport_RejectedMessage
     */
    EXECUTION_REPORT_REJECTED_MESSAGE((short) 14, "ExecutionReport_RejectedMessage"),

    /**
     * ExecutionReport_TradeMessage
     */
    EXECUTION_REPORT_TRADE_MESSAGE((short) 15, "ExecutionReport_TradeMessage"),

    /**
     * ExecutionReport_PendingCancelMessage
     */
    EXECUTION_REPORT_PENDING_CANCEL_MESSAGE((short) 16, "ExecutionReport_PendingCancelMessage"),

    /**
     * ExecutionReport_CanceledMessage
     */
    EXECUTION_REPORT_CANCELED_MESSAGE((short) 17, "ExecutionReport_CanceledMessage"),

    /**
     * ExecutionReport_PendingReplaceMessage
     */
    EXECUTION_REPORT_PENDING_REPLACE_MESSAGE((short) 18, "ExecutionReport_PendingReplaceMessage"),

    /**
     * ExecutionReport_ReplacedMessage
     */
    EXECUTION_REPORT_REPLACED_MESSAGE((short) 19, "ExecutionReport_ReplacedMessage"),

    /**
     * ExecutionReport_TradeCorrectionMessage
     */
    EXECUTION_REPORT_TRADE_CORRECTION_MESSAGE((short) 20, "ExecutionReport_TradeCorrectionMessage"),

    /**
     * ExecutionReport_TradeBreakMessage
     */
    EXECUTION_REPORT_TRADE_BREAK_MESSAGE((short) 21, "ExecutionReport_TradeBreakMessage"),

    /**
     * ExecutionReport_RestatementMessage
     */
    EXECUTION_REPORT_RESTATEMENT_MESSAGE((short) 22, "ExecutionReport_RestatementMessage"),

    /**
     * PendingMassCancelMessage
     */
    PENDING_MASS_CANCEL_MESSAGE((short) 23, "PendingMassCancelMessage"),

    /**
     * MassCancelRejectMessage
     */
    MASS_CANCEL_REJECT_MESSAGE((short) 24, "MassCancelRejectMessage"),

    /**
     * MassCancelDoneMessage
     */
    MASS_CANCEL_DONE_MESSAGE((short) 25, "MassCancelDoneMessage"),

    /**
     * OrderCancelRejectMessage
     */
    ORDER_CANCEL_REJECT_MESSAGE((short) 26, "OrderCancelRejectMessage"),

    /**
     * AllocationInstructionAckMessage
     */
    ALLOCATION_INSTRUCTION_ACK_MESSAGE((short) 27, "AllocationInstructionAckMessage"),

    /**
     * AllocationInstructionAlertMessage
     */
    ALLOCATION_INSTRUCTION_ALERT_MESSAGE((short) 28, "AllocationInstructionAlertMessage"),

    /**
     * UserNotificationMessage
     */
    USER_NOTIFICATION_MESSAGE((short) 29, "UserNotificationMessage"),

    /**
     * MassCancelClearLockoutRejectMessage
     */
    MASS_CANCEL_CLEAR_LOCKOUT_REJECT_MESSAGE((short) 30, "MassCancelClearLockoutRejectMessage"),

    /**
     * MassCancelClearLockoutDoneMessage
     */
    MASS_CANCEL_CLEAR_LOCKOUT_DONE_MESSAGE((short) 31, "MassCancelClearLockoutDoneMessage"),

    /**
     * MassCancelBulkClearLockoutRejectMessage
     */
    MASS_CANCEL_BULK_CLEAR_LOCKOUT_REJECT_MESSAGE((short) 35, "MassCancelBulkClearLockoutRejectMessage"),

    /**
     * MassCancelBulkClearLockoutAcceptedMessage
     */
    MASS_CANCEL_BULK_CLEAR_LOCKOUT_ACCEPTED_MESSAGE((short) 36, "MassCancelBulkClearLockoutAcceptedMessage");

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
            case 2 -> Optional.of(SHORT_TWO_SIDED_BULK_QUOTE_MESSAGE);
            case 3 -> Optional.of(LONG_TWO_SIDED_BULK_QUOTE_MESSAGE);
            case 4 -> Optional.of(SHORT_ONE_SIDED_BULK_QUOTE_MESSAGE);
            case 5 -> Optional.of(LONG_ONE_SIDED_BULK_QUOTE_MESSAGE);
            case 6 -> Optional.of(ORDER_CANCEL_REPLACE_REQUEST_MESSAGE);
            case 7 -> Optional.of(ORDER_CANCEL_REQUEST_MESSAGE);
            case 8 -> Optional.of(MASS_CANCEL_REQUEST_MESSAGE);
            case 9 -> Optional.of(MASS_CANCEL_CLEAR_LOCKOUT_REQUEST_MESSAGE);
            case 32 -> Optional.of(MASS_CANCEL_BULK_CLEAR_ALL_LOCKOUTS_REQUEST_MESSAGE);
            case 33 -> Optional.of(MASS_CANCEL_BULK_CLEAR_LOCKOUTS_BY_EFID_OR_UNDERLIER_REQUEST_MESSAGE);
            case 10 -> Optional.of(ALLOCATION_INSTRUCTION_MESSAGE);
            case 11 -> Optional.of(EXECUTION_REPORT_NEW_MESSAGE);
            case 12 -> Optional.of(EXECUTION_REPORT_BULK_QUOTE_PENDING_NEW_MESSAGE);
            case 13 -> Optional.of(EXECUTION_REPORT_BULK_QUOTE_COMPONENT_NEW_MESSAGE);
            case 14 -> Optional.of(EXECUTION_REPORT_REJECTED_MESSAGE);
            case 15 -> Optional.of(EXECUTION_REPORT_TRADE_MESSAGE);
            case 16 -> Optional.of(EXECUTION_REPORT_PENDING_CANCEL_MESSAGE);
            case 17 -> Optional.of(EXECUTION_REPORT_CANCELED_MESSAGE);
            case 18 -> Optional.of(EXECUTION_REPORT_PENDING_REPLACE_MESSAGE);
            case 19 -> Optional.of(EXECUTION_REPORT_REPLACED_MESSAGE);
            case 20 -> Optional.of(EXECUTION_REPORT_TRADE_CORRECTION_MESSAGE);
            case 21 -> Optional.of(EXECUTION_REPORT_TRADE_BREAK_MESSAGE);
            case 22 -> Optional.of(EXECUTION_REPORT_RESTATEMENT_MESSAGE);
            case 23 -> Optional.of(PENDING_MASS_CANCEL_MESSAGE);
            case 24 -> Optional.of(MASS_CANCEL_REJECT_MESSAGE);
            case 25 -> Optional.of(MASS_CANCEL_DONE_MESSAGE);
            case 26 -> Optional.of(ORDER_CANCEL_REJECT_MESSAGE);
            case 27 -> Optional.of(ALLOCATION_INSTRUCTION_ACK_MESSAGE);
            case 28 -> Optional.of(ALLOCATION_INSTRUCTION_ALERT_MESSAGE);
            case 29 -> Optional.of(USER_NOTIFICATION_MESSAGE);
            case 30 -> Optional.of(MASS_CANCEL_CLEAR_LOCKOUT_REJECT_MESSAGE);
            case 31 -> Optional.of(MASS_CANCEL_CLEAR_LOCKOUT_DONE_MESSAGE);
            case 35 -> Optional.of(MASS_CANCEL_BULK_CLEAR_LOCKOUT_REJECT_MESSAGE);
            case 36 -> Optional.of(MASS_CANCEL_BULK_CLEAR_LOCKOUT_ACCEPTED_MESSAGE);
            default -> Optional.empty();
        };
    }
}
