package omi.memx.memxoptions.memo.sbe.v1_3.enums;

import java.util.Optional;

/**
 * AllocRejCode
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum AllocRejCode {

    /**
     * IncorrectQuantity
     */
    INCORRECT_QUANTITY(1, "IncorrectQuantity"),

    /**
     * IncorrectAllocatedQuantity
     */
    INCORRECT_ALLOCATED_QUANTITY(8, "IncorrectAllocatedQuantity"),

    /**
     * UnknownOrStaleExecID
     */
    UNKNOWN_OR_STALE_EXEC_ID(10, "UnknownOrStaleExecID"),

    /**
     * MismatchedData
     */
    MISMATCHED_DATA(11, "MismatchedData"),

    /**
     * DuplicateOrMissingIndividualAllocID
     */
    DUPLICATE_OR_MISSING_INDIVIDUAL_ALLOC_ID(14, "DuplicateOrMissingIndividualAllocID"),

    /**
     * TradeNotRecognized
     */
    TRADE_NOT_RECOGNIZED(15, "TradeNotRecognized"),

    /**
     * DuplicateTrade
     */
    DUPLICATE_TRADE(16, "DuplicateTrade"),

    /**
     * IncorrectOrMissingInstrument
     */
    INCORRECT_OR_MISSING_INSTRUMENT(17, "IncorrectOrMissingInstrument"),

    /**
     * UnknownOrMissingParty
     */
    UNKNOWN_OR_MISSING_PARTY(23, "UnknownOrMissingParty"),

    /**
     * IncorrectOrMissingSide
     */
    INCORRECT_OR_MISSING_SIDE(24, "IncorrectOrMissingSide"),

    /**
     * IncorrectOrMissingTradeDate
     */
    INCORRECT_OR_MISSING_TRADE_DATE(26, "IncorrectOrMissingTradeDate"),

    /**
     * MissingTradingCapacity
     */
    MISSING_TRADING_CAPACITY(27, "MissingTradingCapacity"),

    /**
     * InvalidTradingCapacity
     */
    INVALID_TRADING_CAPACITY(28, "InvalidTradingCapacity"),

    /**
     * MissingOpenOrCloseType
     */
    MISSING_OPEN_OR_CLOSE_TYPE(29, "MissingOpenOrCloseType"),

    /**
     * InvalidOpenOrCloseType
     */
    INVALID_OPEN_OR_CLOSE_TYPE(30, "InvalidOpenOrCloseType"),

    /**
     * Other
     */
    OTHER(99, "Other"),

    /**
     * NullValue
     */
    NULL_VALUE(65535, "NullValue");

    private final int wire;

    private final String description;

    AllocRejCode(int wire, String description) {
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
    public static Optional<AllocRejCode> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(INCORRECT_QUANTITY);
            case 8 -> Optional.of(INCORRECT_ALLOCATED_QUANTITY);
            case 10 -> Optional.of(UNKNOWN_OR_STALE_EXEC_ID);
            case 11 -> Optional.of(MISMATCHED_DATA);
            case 14 -> Optional.of(DUPLICATE_OR_MISSING_INDIVIDUAL_ALLOC_ID);
            case 15 -> Optional.of(TRADE_NOT_RECOGNIZED);
            case 16 -> Optional.of(DUPLICATE_TRADE);
            case 17 -> Optional.of(INCORRECT_OR_MISSING_INSTRUMENT);
            case 23 -> Optional.of(UNKNOWN_OR_MISSING_PARTY);
            case 24 -> Optional.of(INCORRECT_OR_MISSING_SIDE);
            case 26 -> Optional.of(INCORRECT_OR_MISSING_TRADE_DATE);
            case 27 -> Optional.of(MISSING_TRADING_CAPACITY);
            case 28 -> Optional.of(INVALID_TRADING_CAPACITY);
            case 29 -> Optional.of(MISSING_OPEN_OR_CLOSE_TYPE);
            case 30 -> Optional.of(INVALID_OPEN_OR_CLOSE_TYPE);
            case 99 -> Optional.of(OTHER);
            case 65535 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
