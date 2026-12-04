package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_10_a.enums;

/**
 * eQuote Request Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EQuoteRequestStatus {

    /**
     * Request Accepted Successfully
     */
    REQUEST_ACCEPTED_SUCCESSFULLY(' '),

    /**
     * Invalid Product ID / Invalid Strategy ID
     */
    INVALID_PRODUCT_ID('I'),

    /**
     * No Event With Such Event Id
     */
    NO_EVENT_WITH_SUCH_EVENT_ID('A'),

    /**
     * Invalid eQuote Action / Invalid complex eQuote Action
     */
    INVALID_E_QUOTE_ACTION('B'),

    /**
     * Invalid Size
     */
    INVALID_SIZE('V'),

    /**
     * E Quote Size Minimum Required Size
     */
    E_QUOTE_SIZE_MINIMUM_REQUIRED_SIZE('M'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('P'),

    /**
     * Invalid eQuote Type / Invalid complex eQuote Type
     */
    INVALID_E_QUOTE_TYPE('T'),

    /**
     * Invalid Side
     */
    INVALID_SIDE('S'),

    /**
     * E Quote Not Permitted For This Price
     */
    E_QUOTE_NOT_PERMITTED_FOR_THIS_PRICE('1'),

    /**
     * eQuote not permitted for this side / Complex eQuote not permitted for this side
     */
    E_QUOTE_NOT_PERMITTED_FOR_THIS_SIDE('2'),

    /**
     * eQuote represented by target message ID was not found / Complex eQuote represented by target message ID was not found
     */
    E_QUOTE_REPRESENTED_BY_TARGET_MESSAGE_ID_WAS_NOT_FOUND('3'),

    /**
     * Client Message Id Not Unique
     */
    CLIENT_MESSAGE_ID_NOT_UNIQUE('4'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('U'),

    /**
     * Rejected Due To Quote Protection
     */
    REJECTED_DUE_TO_QUOTE_PROTECTION('5'),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X'),

    /**
     * Test eQuote successfully accepted prior to LQW or SET-LQW as applicable, but not placed on MIAX book / Test complex eQuote successfully accepted prior to LQW, but not placed on MIAX book
     */
    TEST_E_QUOTE_SUCCESSFULLY_ACCEPTED_PRIOR_TO_LQW_OR_SET_LQW_AS_APPLICABLE_BUT_NOT_PLACED_ON_MIAX_BOOK('K'),

    /**
     * MIAX closed for trading of this product; request cannot be completed / MIAX closed for trading of this strategy; request cannot be completed
     */
    MIAX_CLOSED_FOR_TRADING_OF_THIS_PRODUCT_REQUEST_CANNOT_BE_COMPLETED('C'),

    /**
     * Rejected due to self-crossing PRIME agency order / Rejected due to self-crossing cPRIME agency order
     */
    REJECTED_DUE_TO_SELF_CROSSING_PRIME_AGENCY_ORDER('D'),

    /**
     * Rejected Due To Single Side Liquidity Protection In Effect
     */
    REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT('Y'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*'),

    /**
     * Outside Price Range For Strategy
     */
    OUTSIDE_PRICE_RANGE_FOR_STRATEGY('J'),

    /**
     * Complex Feature Is Disabled
     */
    COMPLEX_FEATURE_IS_DISABLED('G'),

    /**
     * Rejected due to stock clearing account (Underlying MPID or DTC account number) not configured.
     */
    REJECTED_DUE_TO_STOCK_CLEARING_ACCOUNT_UNDERLYING_MPID_OR_DTC_ACCOUNT_NUMBER_NOT_CONFIGURED('7'),

    /**
     * Invalid Sell Short Indicator
     */
    INVALID_SELL_SHORT_INDICATOR('8');

    private static final EQuoteRequestStatus[] BY_WIRE = new EQuoteRequestStatus[256];

    static {
        for (EQuoteRequestStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EQuoteRequestStatus(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EQuoteRequestStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
