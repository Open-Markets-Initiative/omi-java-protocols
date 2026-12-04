package omi.flyweights.memx.memxoptions.memo.sbe.v1_3.enums;

/**
 * AllocRejCode
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum AllocRejCode {

    /**
     * IncorrectQuantity
     */
    INCORRECT_QUANTITY(1),

    /**
     * IncorrectAllocatedQuantity
     */
    INCORRECT_ALLOCATED_QUANTITY(8),

    /**
     * UnknownOrStaleExecID
     */
    UNKNOWN_OR_STALE_EXEC_ID(10),

    /**
     * MismatchedData
     */
    MISMATCHED_DATA(11),

    /**
     * DuplicateOrMissingIndividualAllocID
     */
    DUPLICATE_OR_MISSING_INDIVIDUAL_ALLOC_ID(14),

    /**
     * TradeNotRecognized
     */
    TRADE_NOT_RECOGNIZED(15),

    /**
     * DuplicateTrade
     */
    DUPLICATE_TRADE(16),

    /**
     * IncorrectOrMissingInstrument
     */
    INCORRECT_OR_MISSING_INSTRUMENT(17),

    /**
     * UnknownOrMissingParty
     */
    UNKNOWN_OR_MISSING_PARTY(23),

    /**
     * IncorrectOrMissingSide
     */
    INCORRECT_OR_MISSING_SIDE(24),

    /**
     * IncorrectOrMissingTradeDate
     */
    INCORRECT_OR_MISSING_TRADE_DATE(26),

    /**
     * MissingTradingCapacity
     */
    MISSING_TRADING_CAPACITY(27),

    /**
     * InvalidTradingCapacity
     */
    INVALID_TRADING_CAPACITY(28),

    /**
     * MissingOpenOrCloseType
     */
    MISSING_OPEN_OR_CLOSE_TYPE(29),

    /**
     * InvalidOpenOrCloseType
     */
    INVALID_OPEN_OR_CLOSE_TYPE(30),

    /**
     * Other
     */
    OTHER(99),

    /**
     * NullValue
     */
    NULL_VALUE(65535);

    private static final AllocRejCode[] VALUES = values();

    private final int wire;

    AllocRejCode(int wire) {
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
    public static AllocRejCode get(int wire) {
        for (AllocRejCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
