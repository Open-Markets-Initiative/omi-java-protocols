package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * T8 Identifier of the message template
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE((short) 1),

    /**
     * ShortTwoSidedBulkQuoteMessage
     */
    SHORT_TWO_SIDED_BULK_QUOTE_MESSAGE((short) 2),

    /**
     * LongTwoSidedBulkQuoteMessage
     */
    LONG_TWO_SIDED_BULK_QUOTE_MESSAGE((short) 3),

    /**
     * ShortOneSidedBulkQuoteMessage
     */
    SHORT_ONE_SIDED_BULK_QUOTE_MESSAGE((short) 4),

    /**
     * LongOneSidedBulkQuoteMessage
     */
    LONG_ONE_SIDED_BULK_QUOTE_MESSAGE((short) 5),

    /**
     * OrderCancelReplaceRequestMessage
     */
    ORDER_CANCEL_REPLACE_REQUEST_MESSAGE((short) 6),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE((short) 7),

    /**
     * MassCancelRequestMessage
     */
    MASS_CANCEL_REQUEST_MESSAGE((short) 8),

    /**
     * MassCancelClearLockoutRequestMessage
     */
    MASS_CANCEL_CLEAR_LOCKOUT_REQUEST_MESSAGE((short) 9),

    /**
     * MassCancelBulkClearAllLockoutsRequestMessage
     */
    MASS_CANCEL_BULK_CLEAR_ALL_LOCKOUTS_REQUEST_MESSAGE((short) 32),

    /**
     * MassCancelBulkClearLockoutsByEFIDOrUnderlierRequestMessage
     */
    MASS_CANCEL_BULK_CLEAR_LOCKOUTS_BY_EFID_OR_UNDERLIER_REQUEST_MESSAGE((short) 33),

    /**
     * AllocationInstructionMessage
     */
    ALLOCATION_INSTRUCTION_MESSAGE((short) 10),

    /**
     * ExecutionReport_NewMessage
     */
    EXECUTION_REPORT_NEW_MESSAGE((short) 11),

    /**
     * ExecutionReport_BulkQuote_PendingNewMessage
     */
    EXECUTION_REPORT_BULK_QUOTE_PENDING_NEW_MESSAGE((short) 12),

    /**
     * ExecutionReport_BulkQuote_ComponentNewMessage
     */
    EXECUTION_REPORT_BULK_QUOTE_COMPONENT_NEW_MESSAGE((short) 13),

    /**
     * ExecutionReport_RejectedMessage
     */
    EXECUTION_REPORT_REJECTED_MESSAGE((short) 14),

    /**
     * ExecutionReport_TradeMessage
     */
    EXECUTION_REPORT_TRADE_MESSAGE((short) 15),

    /**
     * ExecutionReport_PendingCancelMessage
     */
    EXECUTION_REPORT_PENDING_CANCEL_MESSAGE((short) 16),

    /**
     * ExecutionReport_CanceledMessage
     */
    EXECUTION_REPORT_CANCELED_MESSAGE((short) 17),

    /**
     * ExecutionReport_PendingReplaceMessage
     */
    EXECUTION_REPORT_PENDING_REPLACE_MESSAGE((short) 18),

    /**
     * ExecutionReport_ReplacedMessage
     */
    EXECUTION_REPORT_REPLACED_MESSAGE((short) 19),

    /**
     * ExecutionReport_TradeCorrectionMessage
     */
    EXECUTION_REPORT_TRADE_CORRECTION_MESSAGE((short) 20),

    /**
     * ExecutionReport_TradeBreakMessage
     */
    EXECUTION_REPORT_TRADE_BREAK_MESSAGE((short) 21),

    /**
     * ExecutionReport_RestatementMessage
     */
    EXECUTION_REPORT_RESTATEMENT_MESSAGE((short) 22),

    /**
     * PendingMassCancelMessage
     */
    PENDING_MASS_CANCEL_MESSAGE((short) 23),

    /**
     * MassCancelRejectMessage
     */
    MASS_CANCEL_REJECT_MESSAGE((short) 24),

    /**
     * MassCancelDoneMessage
     */
    MASS_CANCEL_DONE_MESSAGE((short) 25),

    /**
     * OrderCancelRejectMessage
     */
    ORDER_CANCEL_REJECT_MESSAGE((short) 26),

    /**
     * AllocationInstructionAckMessage
     */
    ALLOCATION_INSTRUCTION_ACK_MESSAGE((short) 27),

    /**
     * AllocationInstructionAlertMessage
     */
    ALLOCATION_INSTRUCTION_ALERT_MESSAGE((short) 28),

    /**
     * UserNotificationMessage
     */
    USER_NOTIFICATION_MESSAGE((short) 29),

    /**
     * MassCancelClearLockoutRejectMessage
     */
    MASS_CANCEL_CLEAR_LOCKOUT_REJECT_MESSAGE((short) 30),

    /**
     * MassCancelClearLockoutDoneMessage
     */
    MASS_CANCEL_CLEAR_LOCKOUT_DONE_MESSAGE((short) 31),

    /**
     * MassCancelBulkClearLockoutRejectMessage
     */
    MASS_CANCEL_BULK_CLEAR_LOCKOUT_REJECT_MESSAGE((short) 35),

    /**
     * MassCancelBulkClearLockoutAcceptedMessage
     */
    MASS_CANCEL_BULK_CLEAR_LOCKOUT_ACCEPTED_MESSAGE((short) 36);

    private static final TemplateId[] BY_WIRE = new TemplateId[256];

    static {
        for (TemplateId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TemplateId(short wire) {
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
    public static TemplateId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
