package omi.miax.miaxoptions.expressinterface.mei.v1_8.enums;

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
     * Invalid Product Id
     */
    INVALID_PRODUCT_ID('I', "Invalid Product Id"),

    /**
     * No Event With Such Event Id
     */
    NO_EVENT_WITH_SUCH_EVENT_ID('A', "No Event With Such Event Id"),

    /**
     * Invalid E Quote Action
     */
    INVALID_E_QUOTE_ACTION('B', "Invalid E Quote Action"),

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
     * Invalid E Quote Type
     */
    INVALID_E_QUOTE_TYPE('T', "Invalid E Quote Type"),

    /**
     * Invalid Side
     */
    INVALID_SIDE('S', "Invalid Side"),

    /**
     * E Quote Not Permitted For This Price
     */
    E_QUOTE_NOT_PERMITTED_FOR_THIS_PRICE('1', "E Quote Not Permitted For This Price"),

    /**
     * E Quote Not Permitted For This Side
     */
    E_QUOTE_NOT_PERMITTED_FOR_THIS_SIDE('2', "E Quote Not Permitted For This Side"),

    /**
     * E Quote Represented By Target Message Id Was Not Found
     */
    E_QUOTE_REPRESENTED_BY_TARGET_MESSAGE_ID_WAS_NOT_FOUND('3', "E Quote Represented By Target Message Id Was Not Found"),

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
     * Test E Quote Successfully Accepted Prior To Lqw But Not Placed On Miax Book
     */
    TEST_E_QUOTE_SUCCESSFULLY_ACCEPTED_PRIOR_TO_LQW_BUT_NOT_PLACED_ON_MIAX_BOOK('K', "Test E Quote Successfully Accepted Prior To Lqw But Not Placed On Miax Book"),

    /**
     * Miax Closed For Trading Of This Product Request Cannot Be Completed
     */
    MIAX_CLOSED_FOR_TRADING_OF_THIS_PRODUCT_REQUEST_CANNOT_BE_COMPLETED('C', "Miax Closed For Trading Of This Product Request Cannot Be Completed"),

    /**
     * Rejected Due To Self Crossing Prime Agency Order
     */
    REJECTED_DUE_TO_SELF_CROSSING_PRIME_AGENCY_ORDER('D', "Rejected Due To Self Crossing Prime Agency Order"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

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
            case 'K' -> Optional.of(TEST_E_QUOTE_SUCCESSFULLY_ACCEPTED_PRIOR_TO_LQW_BUT_NOT_PLACED_ON_MIAX_BOOK);
            case 'C' -> Optional.of(MIAX_CLOSED_FOR_TRADING_OF_THIS_PRODUCT_REQUEST_CANNOT_BE_COMPLETED);
            case 'D' -> Optional.of(REJECTED_DUE_TO_SELF_CROSSING_PRIME_AGENCY_ORDER);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
