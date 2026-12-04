package omi.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

import java.util.Optional;

/**
 * Quote status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteStatus {

    /**
     * Quote Successfully Accepted
     */
    QUOTE_SUCCESSFULLY_ACCEPTED(' ', "Quote Successfully Accepted"),

    /**
     * Test Quote Successfully Accepted Prior To Lqw But Not Placed On Emerald Book
     */
    TEST_QUOTE_SUCCESSFULLY_ACCEPTED_PRIOR_TO_LQW_BUT_NOT_PLACED_ON_EMERALD_BOOK('T', "Test Quote Successfully Accepted Prior To Lqw But Not Placed On Emerald Book"),

    /**
     * Emerald Closed For Trading Of This Product Request Cannot Be Completed
     */
    EMERALD_CLOSED_FOR_TRADING_OF_THIS_PRODUCT_REQUEST_CANNOT_BE_COMPLETED('C', "Emerald Closed For Trading Of This Product Request Cannot Be Completed"),

    /**
     * Invalid Product Id
     */
    INVALID_PRODUCT_ID('O', "Invalid Product Id"),

    /**
     * Invalid Price
     */
    INVALID_PRICE('P', "Invalid Price"),

    /**
     * Invalid Size
     */
    INVALID_SIZE('Q', "Invalid Size"),

    /**
     * Invalid Side
     */
    INVALID_SIDE('S', "Invalid Side"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('U', "Unknown Mpid"),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X', "Not Permitted"),

    /**
     * Quote Size Minimum Required Size
     */
    QUOTE_SIZE_MINIMUM_REQUIRED_SIZE('M', "Quote Size Minimum Required Size"),

    /**
     * Rejected Due To Quote Protection
     */
    REJECTED_DUE_TO_QUOTE_PROTECTION('R', "Rejected Due To Quote Protection"),

    /**
     * Rejected Due To Self Crossing Prime Agency Order
     */
    REJECTED_DUE_TO_SELF_CROSSING_PRIME_AGENCY_ORDER('D', "Rejected Due To Self Crossing Prime Agency Order"),

    /**
     * Rejected Due To Single Side Liquidity Protection In Effect
     */
    REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT('Y', "Rejected Due To Single Side Liquidity Protection In Effect"),

    /**
     * Invalid To Change
     */
    INVALID_TO_CHANGE('A', "Invalid To Change"),

    /**
     * Invalid Quote Handling Instruction
     */
    INVALID_QUOTE_HANDLING_INSTRUCTION('B', "Invalid Quote Handling Instruction"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error");

    private final char wire;

    private final String description;

    QuoteStatus(char wire, String description) {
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
    public static Optional<QuoteStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(QUOTE_SUCCESSFULLY_ACCEPTED);
            case 'T' -> Optional.of(TEST_QUOTE_SUCCESSFULLY_ACCEPTED_PRIOR_TO_LQW_BUT_NOT_PLACED_ON_EMERALD_BOOK);
            case 'C' -> Optional.of(EMERALD_CLOSED_FOR_TRADING_OF_THIS_PRODUCT_REQUEST_CANNOT_BE_COMPLETED);
            case 'O' -> Optional.of(INVALID_PRODUCT_ID);
            case 'P' -> Optional.of(INVALID_PRICE);
            case 'Q' -> Optional.of(INVALID_SIZE);
            case 'S' -> Optional.of(INVALID_SIDE);
            case 'U' -> Optional.of(UNKNOWN_MPID);
            case 'X' -> Optional.of(NOT_PERMITTED);
            case 'M' -> Optional.of(QUOTE_SIZE_MINIMUM_REQUIRED_SIZE);
            case 'R' -> Optional.of(REJECTED_DUE_TO_QUOTE_PROTECTION);
            case 'D' -> Optional.of(REJECTED_DUE_TO_SELF_CROSSING_PRIME_AGENCY_ORDER);
            case 'Y' -> Optional.of(REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT);
            case 'A' -> Optional.of(INVALID_TO_CHANGE);
            case 'B' -> Optional.of(INVALID_QUOTE_HANDLING_INSTRUCTION);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            default -> Optional.empty();
        };
    }
}
