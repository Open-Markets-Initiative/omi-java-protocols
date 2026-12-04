package omi.miax.miaxoptions.expressinterface.mei.v2_10_a.enums;

import java.util.Optional;

/**
 * eQuote Request Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EQuoteRequestStatus {

    /**
     * Request Accepted Successfully
     */
    REQUEST_ACCEPTED_SUCCESSFULLY(' ', "Request Accepted Successfully"),

    /**
     * Invalid Product ID / Invalid Strategy ID
     */
    INVALID_PRODUCT_ID('I', "Invalid Product ID / Invalid Strategy ID"),

    /**
     * No Event With Such Event Id
     */
    NO_EVENT_WITH_SUCH_EVENT_ID('A', "No Event With Such Event Id"),

    /**
     * Invalid eQuote Action / Invalid complex eQuote Action
     */
    INVALID_E_QUOTE_ACTION('B', "Invalid eQuote Action / Invalid complex eQuote Action"),

    /**
     * Invalid Size
     */
    INVALID_SIZE('V', "Invalid Size"),

    /**
     * E Quote Size Minimum Required Size
     */
    E_QUOTE_SIZE_MINIMUM_REQUIRED_SIZE('M', "E Quote Size Minimum Required Size"),

    /**
     * Invalid Price
     */
    INVALID_PRICE('P', "Invalid Price"),

    /**
     * Invalid eQuote Type / Invalid complex eQuote Type
     */
    INVALID_E_QUOTE_TYPE('T', "Invalid eQuote Type / Invalid complex eQuote Type"),

    /**
     * Invalid Side
     */
    INVALID_SIDE('S', "Invalid Side"),

    /**
     * E Quote Not Permitted For This Price
     */
    E_QUOTE_NOT_PERMITTED_FOR_THIS_PRICE('1', "E Quote Not Permitted For This Price"),

    /**
     * eQuote not permitted for this side / Complex eQuote not permitted for this side
     */
    E_QUOTE_NOT_PERMITTED_FOR_THIS_SIDE('2', "eQuote not permitted for this side / Complex eQuote not permitted for this side"),

    /**
     * eQuote represented by target message ID was not found / Complex eQuote represented by target message ID was not found
     */
    E_QUOTE_REPRESENTED_BY_TARGET_MESSAGE_ID_WAS_NOT_FOUND('3', "eQuote represented by target message ID was not found / Complex eQuote represented by target message ID was not found"),

    /**
     * Client Message Id Not Unique
     */
    CLIENT_MESSAGE_ID_NOT_UNIQUE('4', "Client Message Id Not Unique"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('U', "Unknown Mpid"),

    /**
     * Rejected Due To Quote Protection
     */
    REJECTED_DUE_TO_QUOTE_PROTECTION('5', "Rejected Due To Quote Protection"),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X', "Not Permitted"),

    /**
     * Test eQuote successfully accepted prior to LQW or SET-LQW as applicable, but not placed on MIAX book / Test complex eQuote successfully accepted prior to LQW, but not placed on MIAX book
     */
    TEST_E_QUOTE_SUCCESSFULLY_ACCEPTED_PRIOR_TO_LQW_OR_SET_LQW_AS_APPLICABLE_BUT_NOT_PLACED_ON_MIAX_BOOK('K', "Test eQuote successfully accepted prior to LQW or SET-LQW as applicable, but not placed on MIAX book / Test complex eQuote successfully accepted prior to LQW, but not placed on MIAX book"),

    /**
     * MIAX closed for trading of this product; request cannot be completed / MIAX closed for trading of this strategy; request cannot be completed
     */
    MIAX_CLOSED_FOR_TRADING_OF_THIS_PRODUCT_REQUEST_CANNOT_BE_COMPLETED('C', "MIAX closed for trading of this product; request cannot be completed / MIAX closed for trading of this strategy; request cannot be completed"),

    /**
     * Rejected due to self-crossing PRIME agency order / Rejected due to self-crossing cPRIME agency order
     */
    REJECTED_DUE_TO_SELF_CROSSING_PRIME_AGENCY_ORDER('D', "Rejected due to self-crossing PRIME agency order / Rejected due to self-crossing cPRIME agency order"),

    /**
     * Rejected Due To Single Side Liquidity Protection In Effect
     */
    REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT('Y', "Rejected Due To Single Side Liquidity Protection In Effect"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version"),

    /**
     * Outside Price Range For Strategy
     */
    OUTSIDE_PRICE_RANGE_FOR_STRATEGY('J', "Outside Price Range For Strategy"),

    /**
     * Complex Feature Is Disabled
     */
    COMPLEX_FEATURE_IS_DISABLED('G', "Complex Feature Is Disabled"),

    /**
     * Rejected due to stock clearing account (Underlying MPID or DTC account number) not configured.
     */
    REJECTED_DUE_TO_STOCK_CLEARING_ACCOUNT_UNDERLYING_MPID_OR_DTC_ACCOUNT_NUMBER_NOT_CONFIGURED('7', "Rejected due to stock clearing account (Underlying MPID or DTC account number) not configured."),

    /**
     * Invalid Sell Short Indicator
     */
    INVALID_SELL_SHORT_INDICATOR('8', "Invalid Sell Short Indicator");

    private final char wire;

    private final String description;

    EQuoteRequestStatus(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<EQuoteRequestStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(REQUEST_ACCEPTED_SUCCESSFULLY);
            case 'I' -> Optional.of(INVALID_PRODUCT_ID);
            case 'A' -> Optional.of(NO_EVENT_WITH_SUCH_EVENT_ID);
            case 'B' -> Optional.of(INVALID_E_QUOTE_ACTION);
            case 'V' -> Optional.of(INVALID_SIZE);
            case 'M' -> Optional.of(E_QUOTE_SIZE_MINIMUM_REQUIRED_SIZE);
            case 'P' -> Optional.of(INVALID_PRICE);
            case 'T' -> Optional.of(INVALID_E_QUOTE_TYPE);
            case 'S' -> Optional.of(INVALID_SIDE);
            case '1' -> Optional.of(E_QUOTE_NOT_PERMITTED_FOR_THIS_PRICE);
            case '2' -> Optional.of(E_QUOTE_NOT_PERMITTED_FOR_THIS_SIDE);
            case '3' -> Optional.of(E_QUOTE_REPRESENTED_BY_TARGET_MESSAGE_ID_WAS_NOT_FOUND);
            case '4' -> Optional.of(CLIENT_MESSAGE_ID_NOT_UNIQUE);
            case 'U' -> Optional.of(UNKNOWN_MPID);
            case '5' -> Optional.of(REJECTED_DUE_TO_QUOTE_PROTECTION);
            case 'X' -> Optional.of(NOT_PERMITTED);
            case 'K' -> Optional.of(TEST_E_QUOTE_SUCCESSFULLY_ACCEPTED_PRIOR_TO_LQW_OR_SET_LQW_AS_APPLICABLE_BUT_NOT_PLACED_ON_MIAX_BOOK);
            case 'C' -> Optional.of(MIAX_CLOSED_FOR_TRADING_OF_THIS_PRODUCT_REQUEST_CANNOT_BE_COMPLETED);
            case 'D' -> Optional.of(REJECTED_DUE_TO_SELF_CROSSING_PRIME_AGENCY_ORDER);
            case 'Y' -> Optional.of(REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            case 'J' -> Optional.of(OUTSIDE_PRICE_RANGE_FOR_STRATEGY);
            case 'G' -> Optional.of(COMPLEX_FEATURE_IS_DISABLED);
            case '7' -> Optional.of(REJECTED_DUE_TO_STOCK_CLEARING_ACCOUNT_UNDERLYING_MPID_OR_DTC_ACCOUNT_NUMBER_NOT_CONFIGURED);
            case '8' -> Optional.of(INVALID_SELL_SHORT_INDICATOR);
            default -> Optional.empty();
        };
    }
}
