package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums;

/**
 * quoteRejectReason
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRejectReason {

    /**
     * quoteRejectReason
     */
    NO_VALUE(0x0L),

    /**
     * Technical Error Function Not Performed
     */
    TECHNICAL_ERROR_FUNCTION_NOT_PERFORMED(0x270FL),

    /**
     * Exercise Price Not Allowed
     */
    EXERCISE_PRICE_NOT_ALLOWED(0x1F46L),

    /**
     * No Positions Blocked
     */
    NO_POSITIONS_BLOCKED(0x1F47L),

    /**
     * Quantity Doesnt Match With The Original Request Quantity On Original Request Quantity On Original Request
     */
    QUANTITY_DOESNT_MATCH_WITH_THE_ORIGINAL_REQUEST_QUANTITY_ON_ORIGINAL_REQUEST_QUANTITY_ON_ORIGINAL_REQUEST(0x1F48L),

    /**
     * Exercise Must Be On Maturity Date
     */
    EXERCISE_MUST_BE_ON_MATURITY_DATE(0x1F4BL),

    /**
     * Function Not Available This Time
     */
    FUNCTION_NOT_AVAILABLE_THIS_TIME(0x1F4EL),

    /**
     * Blocking Quantity More Than 999999999
     */
    BLOCKING_QUANTITY_MORE_THAN_999999999(0x1F4FL),

    /**
     * Trade Does Not Belong To The Specified Firm Firm Id Xxx
     */
    TRADE_DOES_NOT_BELONG_TO_THE_SPECIFIED_FIRM_FIRM_ID_XXX(0x1F54L),

    /**
     * Blocking Qty More Than Available Quantity
     */
    BLOCKING_QTY_MORE_THAN_AVAILABLE_QUANTITY(0x1F55L),

    /**
     * There Arent Positions Available To Exercise
     */
    THERE_ARENT_POSITIONS_AVAILABLE_TO_EXERCISE(0x1F56L),

    /**
     * Total Qty Must Be The Sum Of All Alloc Qty
     */
    TOTAL_QTY_MUST_BE_THE_SUM_OF_ALL_ALLOCQTY(0x1F57L),

    /**
     * Trade Already Cancelled Or Does Not Exist Trade Id Xxx
     */
    TRADE_ALREADY_CANCELLED_OR_DOES_NOT_EXIST_TRADE_ID_XXX(0x1F58L),

    /**
     * Available Quantity To Block Is Zero
     */
    AVAILABLE_QUANTITY_TO_BLOCK_IS_ZERO(0x1F5BL),

    /**
     * Invalid Operation For Contract Type
     */
    INVALID_OPERATION_FOR_CONTRACT_TYPE(0x1F5CL),

    /**
     * Function Closed Or Suspended
     */
    FUNCTION_CLOSED_OR_SUSPENDED(0x1F64L),

    /**
     * Exercise Price Outside Required Moneyness
     */
    EXERCISE_PRICE_OUTSIDE_REQUIRED_MONEYNESS(0x1F67L),

    /**
     * Invalid Exercise Request Id To Cancel
     */
    INVALID_EXERCISE_REQUEST_ID_TO_CANCEL(0x1F68L),

    /**
     * Invalid Blocking Id To Unblock
     */
    INVALID_BLOCKING_ID_TO_UNBLOCK(0x1F7BL),

    /**
     * Invalid Quantity To Unblock
     */
    INVALID_QUANTITY_TO_UNBLOCK(0x1F7EL),

    /**
     * On Behalf Operation Not Allowed During Ccr Recovery
     */
    ON_BEHALF_OPERATION_NOT_ALLOWED_DURING_CCR_RECOVERY(0x1F7FL),

    /**
     * Problem Parsing Incoming Message
     */
    PROBLEM_PARSING_INCOMING_MESSAGE(0x1F81L),

    /**
     * Exercise Quantity Should Be Greater Than Zero
     */
    EXERCISE_QUANTITY_SHOULD_BE_GREATER_THAN_ZERO(0x1F82L),

    /**
     * Contrary Exercise Already Registered For This Position
     */
    CONTRARY_EXERCISE_ALREADY_REGISTERED_FOR_THIS_POSITION(0x1F85L),

    /**
     * In The Money Contract Allows Contrary Exercise To Not Exercise Automatically Only
     */
    INTHEMONEY_CONTRACT_ALLOWS_CONTRARY_EXERCISE_TO_NOT_EXERCISE_AUTOMATICALLY_ONLY(0x1F86L),

    /**
     * At Out The Money Contract Allows Contrary Exercise To Exercise Automatically Only
     */
    ATOUTTHEMONEY_CONTRACT_ALLOWS_CONTRARY_EXERCISE_TO_EXERCISE_AUTOMATICALLY_ONLY(0x1F87L),

    /**
     * Dma Is Not Allowed To Request Contrary Exercise
     */
    DMA_IS_NOT_ALLOWED_TO_REQUEST_CONTRARY_EXERCISE(0x1F88L),

    /**
     * Contrary Exercises Can Only Be Requested By Default Link Or Position Owner With Direct Access On Absence Of Default Link
     */
    CONTRARY_EXERCISES_CAN_ONLY_BE_REQUESTED_BY_DEFAULT_LINK_OR_POSITION_OWNER_WITH_DIRECT_ACCESS_ON_ABSENCE_OF_DEFAULT_LINK(0x1F89L),

    /**
     * Contrary Exercise Invalid Operation
     */
    CONTRARY_EXERCISE_INVALID_OPERATION(0x1F8AL),

    /**
     * Threshold Must Not Be Informed
     */
    THRESHOLD_MUST_NOT_BE_INFORMED(0x1F8BL);

    private static final QuoteRejectReason[] VALUES = values();

    private final long wire;

    QuoteRejectReason(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteRejectReason get(long wire) {
        for (QuoteRejectReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
