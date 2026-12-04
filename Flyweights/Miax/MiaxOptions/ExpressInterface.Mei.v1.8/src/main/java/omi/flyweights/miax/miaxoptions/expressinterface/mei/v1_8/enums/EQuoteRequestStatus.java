package omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_8.enums;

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
     * Invalid Product Id
     */
    INVALID_PRODUCT_ID('I'),

    /**
     * No Event With Such Event Id
     */
    NO_EVENT_WITH_SUCH_EVENT_ID('A'),

    /**
     * Invalid E Quote Action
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
     * Invalid E Quote Type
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
     * E Quote Not Permitted For This Side
     */
    E_QUOTE_NOT_PERMITTED_FOR_THIS_SIDE('2'),

    /**
     * E Quote Represented By Target Message Id Was Not Found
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
     * Test E Quote Successfully Accepted Prior To Lqw But Not Placed On Miax Book
     */
    TEST_E_QUOTE_SUCCESSFULLY_ACCEPTED_PRIOR_TO_LQW_BUT_NOT_PLACED_ON_MIAX_BOOK('K'),

    /**
     * Miax Closed For Trading Of This Product Request Cannot Be Completed
     */
    MIAX_CLOSED_FOR_TRADING_OF_THIS_PRODUCT_REQUEST_CANNOT_BE_COMPLETED('C'),

    /**
     * Rejected Due To Self Crossing Prime Agency Order
     */
    REJECTED_DUE_TO_SELF_CROSSING_PRIME_AGENCY_ORDER('D'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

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
