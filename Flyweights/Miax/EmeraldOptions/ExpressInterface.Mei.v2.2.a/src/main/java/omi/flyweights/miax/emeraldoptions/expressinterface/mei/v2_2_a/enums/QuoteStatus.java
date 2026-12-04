package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

/**
 * Quote status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteStatus {

    /**
     * Quote Successfully Accepted
     */
    QUOTE_SUCCESSFULLY_ACCEPTED(' '),

    /**
     * Test Quote Successfully Accepted Prior To Lqw But Not Placed On Emerald Book
     */
    TEST_QUOTE_SUCCESSFULLY_ACCEPTED_PRIOR_TO_LQW_BUT_NOT_PLACED_ON_EMERALD_BOOK('T'),

    /**
     * Emerald Closed For Trading Of This Product Request Cannot Be Completed
     */
    EMERALD_CLOSED_FOR_TRADING_OF_THIS_PRODUCT_REQUEST_CANNOT_BE_COMPLETED('C'),

    /**
     * Invalid Product Id
     */
    INVALID_PRODUCT_ID('O'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('P'),

    /**
     * Invalid Size
     */
    INVALID_SIZE('Q'),

    /**
     * Invalid Side
     */
    INVALID_SIDE('S'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('U'),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X'),

    /**
     * Quote Size Minimum Required Size
     */
    QUOTE_SIZE_MINIMUM_REQUIRED_SIZE('M'),

    /**
     * Rejected Due To Quote Protection
     */
    REJECTED_DUE_TO_QUOTE_PROTECTION('R'),

    /**
     * Rejected Due To Self Crossing Prime Agency Order
     */
    REJECTED_DUE_TO_SELF_CROSSING_PRIME_AGENCY_ORDER('D'),

    /**
     * Rejected Due To Single Side Liquidity Protection In Effect
     */
    REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT('Y'),

    /**
     * Invalid To Change
     */
    INVALID_TO_CHANGE('A'),

    /**
     * Invalid Quote Handling Instruction
     */
    INVALID_QUOTE_HANDLING_INSTRUCTION('B'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z');

    private static final QuoteStatus[] BY_WIRE = new QuoteStatus[256];

    static {
        for (QuoteStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteStatus(char wire) {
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
    public static QuoteStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
