package omi.okx.okxdigital.private_.sbe.v1_0.enums;

import java.util.Optional;

/**
 * cancelSource
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum CancelSource {

    /**
     * SYSTEM
     */
    SYSTEM((byte) 0, "SYSTEM"),

    /**
     * USER
     */
    USER((byte) 1, "USER"),

    /**
     * PRE_REDUCE_MARGIN
     */
    PRE_REDUCE_MARGIN((byte) 2, "PRE_REDUCE_MARGIN"),

    /**
     * RISK_CONTROL
     */
    RISK_CONTROL((byte) 3, "RISK_CONTROL"),

    /**
     * BORROW_CAP
     */
    BORROW_CAP((byte) 4, "BORROW_CAP"),

    /**
     * ADL
     */
    ADL((byte) 6, "ADL"),

    /**
     * FUTURES_EXPIRY
     */
    FUTURES_EXPIRY((byte) 7, "FUTURES_EXPIRY"),

    /**
     * FUNDING_FEE_BALANCE
     */
    FUNDING_FEE_BALANCE((byte) 9, "FUNDING_FEE_BALANCE"),

    /**
     * OPTION_EXPIRY
     */
    OPTION_EXPIRY((byte) 10, "OPTION_EXPIRY"),

    /**
     * FOK_INCOMPLETE
     */
    FOK_INCOMPLETE((byte) 13, "FOK_INCOMPLETE"),

    /**
     * IOC_REMAINDER
     */
    IOC_REMAINDER((byte) 14, "IOC_REMAINDER"),

    /**
     * PRICE_LIMIT
     */
    PRICE_LIMIT((byte) 15, "PRICE_LIMIT"),

    /**
     * POSITION_MARKET_CLOSED
     */
    POSITION_MARKET_CLOSED((byte) 17, "POSITION_MARKET_CLOSED"),

    /**
     * CANCEL_ALL_AFTER
     */
    CANCEL_ALL_AFTER((byte) 20, "CANCEL_ALL_AFTER"),

    /**
     * POSITION_FULLY_CLOSED
     */
    POSITION_FULLY_CLOSED((byte) 21, "POSITION_FULLY_CLOSED"),

    /**
     * BETTER_SAME_SIDE_CURRENT_REDUCE_ONLY
     */
    BETTER_SAME_SIDE_CURRENT_REDUCE_ONLY((byte) 22, "BETTER_SAME_SIDE_CURRENT_REDUCE_ONLY"),

    /**
     * BETTER_SAME_SIDE_EXISTING_REDUCE_ONLY
     */
    BETTER_SAME_SIDE_EXISTING_REDUCE_ONLY((byte) 23, "BETTER_SAME_SIDE_EXISTING_REDUCE_ONLY"),

    /**
     * SLIPPAGE_PROTECTION
     */
    SLIPPAGE_PROTECTION((byte) 27, "SLIPPAGE_PROTECTION"),

    /**
     * POST_ONLY_WOULD_TAKE
     */
    POST_ONLY_WOULD_TAKE((byte) 31, "POST_ONLY_WOULD_TAKE"),

    /**
     * STP
     */
    STP((byte) 32, "STP"),

    /**
     * TAKER_MATCH_COUNT_LIMIT
     */
    TAKER_MATCH_COUNT_LIMIT((byte) 33, "TAKER_MATCH_COUNT_LIMIT"),

    /**
     * LINKED_STOP_LOSS_TRIGGERED
     */
    LINKED_STOP_LOSS_TRIGGERED((byte) 36, "LINKED_STOP_LOSS_TRIGGERED"),

    /**
     * LINKED_STOP_LOSS_CANCELED
     */
    LINKED_STOP_LOSS_CANCELED((byte) 37, "LINKED_STOP_LOSS_CANCELED"),

    /**
     * MMP_CANCELED_BY_USER
     */
    MMP_CANCELED_BY_USER((byte) 38, "MMP_CANCELED_BY_USER"),

    /**
     * MMP_TRIGGERED
     */
    MMP_TRIGGERED((byte) 39, "MMP_TRIGGERED"),

    /**
     * CHASE_DISTANCE
     */
    CHASE_DISTANCE((byte) 42, "CHASE_DISTANCE"),

    /**
     * INDEX_PRICE_VALIDATION
     */
    INDEX_PRICE_VALIDATION((byte) 43, "INDEX_PRICE_VALIDATION"),

    /**
     * AUTO_CONVERSION_BALANCE
     */
    AUTO_CONVERSION_BALANCE((byte) 44, "AUTO_CONVERSION_BALANCE"),

    /**
     * ELP_PRICE_VALIDATION
     */
    ELP_PRICE_VALIDATION((byte) 45, "ELP_PRICE_VALIDATION"),

    /**
     * DELTA_REDUCTION
     */
    DELTA_REDUCTION((byte) 46, "DELTA_REDUCTION"),

    /**
     * cancelSource
     */
    NO_VALUE((byte) -128, "cancelSource");

    private final byte wire;

    private final String description;

    CancelSource(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<CancelSource> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(SYSTEM);
            case 1 -> Optional.of(USER);
            case 2 -> Optional.of(PRE_REDUCE_MARGIN);
            case 3 -> Optional.of(RISK_CONTROL);
            case 4 -> Optional.of(BORROW_CAP);
            case 6 -> Optional.of(ADL);
            case 7 -> Optional.of(FUTURES_EXPIRY);
            case 9 -> Optional.of(FUNDING_FEE_BALANCE);
            case 10 -> Optional.of(OPTION_EXPIRY);
            case 13 -> Optional.of(FOK_INCOMPLETE);
            case 14 -> Optional.of(IOC_REMAINDER);
            case 15 -> Optional.of(PRICE_LIMIT);
            case 17 -> Optional.of(POSITION_MARKET_CLOSED);
            case 20 -> Optional.of(CANCEL_ALL_AFTER);
            case 21 -> Optional.of(POSITION_FULLY_CLOSED);
            case 22 -> Optional.of(BETTER_SAME_SIDE_CURRENT_REDUCE_ONLY);
            case 23 -> Optional.of(BETTER_SAME_SIDE_EXISTING_REDUCE_ONLY);
            case 27 -> Optional.of(SLIPPAGE_PROTECTION);
            case 31 -> Optional.of(POST_ONLY_WOULD_TAKE);
            case 32 -> Optional.of(STP);
            case 33 -> Optional.of(TAKER_MATCH_COUNT_LIMIT);
            case 36 -> Optional.of(LINKED_STOP_LOSS_TRIGGERED);
            case 37 -> Optional.of(LINKED_STOP_LOSS_CANCELED);
            case 38 -> Optional.of(MMP_CANCELED_BY_USER);
            case 39 -> Optional.of(MMP_TRIGGERED);
            case 42 -> Optional.of(CHASE_DISTANCE);
            case 43 -> Optional.of(INDEX_PRICE_VALIDATION);
            case 44 -> Optional.of(AUTO_CONVERSION_BALANCE);
            case 45 -> Optional.of(ELP_PRICE_VALIDATION);
            case 46 -> Optional.of(DELTA_REDUCTION);
            case -128 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
