package omi.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * See Status Code Appendix
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteStatusCode {

    /**
     * Valid Request
     */
    VALID_REQUEST(' ', "Valid Request"),

    /**
     * Invalid Badge
     */
    INVALID_BADGE('A', "Invalid Badge"),

    /**
     * Invalid Instrument/Underlying
     */
    INVALID_INSTRUMENT_UNDERLYING('B', "Invalid Instrument/Underlying"),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('C', "Not Permitted"),

    /**
     * Invalid Side
     */
    INVALID_SIDE('D', "Invalid Side"),

    /**
     * Invalid Size
     */
    INVALID_SIZE('E', "Invalid Size"),

    /**
     * Invalid Price
     */
    INVALID_PRICE('F', "Invalid Price"),

    /**
     * Invalid Spread
     */
    INVALID_SPREAD('G', "Invalid Spread"),

    /**
     * Invalid Indicator/Attribute
     */
    INVALID_INDICATOR_ATTRIBUTE('H', "Invalid Indicator/Attribute"),

    /**
     * Reentry Required
     */
    REENTRY_REQUIRED('I', "Reentry Required"),

    /**
     * Opening Rotation in Progress
     */
    OPENING_ROTATION_IN_PROGRESS('J', "Opening Rotation in Progress"),

    /**
     * Kill-Switch Reentry Required
     */
    KILL_SWITCH_REENTRY_REQUIRED('K', "Kill-Switch Reentry Required"),

    /**
     * Full Replenishment Required
     */
    FULL_REPLENISHMENT_REQUIRED('L', "Full Replenishment Required"),

    /**
     * Active Counter Exceeded
     */
    ACTIVE_COUNTER_EXCEEDED('M', "Active Counter Exceeded"),

    /**
     * Too Late To Act
     */
    TOO_LATE_TO_ACT('N', "Too Late To Act"),

    /**
     * Not in Free Trading
     */
    NOT_IN_FREE_TRADING('P', "Not in Free Trading"),

    /**
     * Invalid Auction Information
     */
    INVALID_AUCTION_INFORMATION('Q', "Invalid Auction Information"),

    /**
     * Market Closed
     */
    MARKET_CLOSED('R', "Market Closed"),

    /**
     * Post-Only Reprice
     */
    POST_ONLY_REPRICE('S', "Post-Only Reprice"),

    /**
     * Request Pending
     */
    REQUEST_PENDING('T', "Request Pending"),

    /**
     * Invalid Format/Bad Block
     */
    INVALID_FORMAT_BAD_BLOCK('Y', "Invalid Format/Bad Block"),

    /**
     * System Error
     */
    SYSTEM_ERROR('Z', "System Error");

    private final char wire;

    private final String description;

    QuoteStatusCode(char wire, String description) {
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
    public static Optional<QuoteStatusCode> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(VALID_REQUEST);
            case 'A' -> Optional.of(INVALID_BADGE);
            case 'B' -> Optional.of(INVALID_INSTRUMENT_UNDERLYING);
            case 'C' -> Optional.of(NOT_PERMITTED);
            case 'D' -> Optional.of(INVALID_SIDE);
            case 'E' -> Optional.of(INVALID_SIZE);
            case 'F' -> Optional.of(INVALID_PRICE);
            case 'G' -> Optional.of(INVALID_SPREAD);
            case 'H' -> Optional.of(INVALID_INDICATOR_ATTRIBUTE);
            case 'I' -> Optional.of(REENTRY_REQUIRED);
            case 'J' -> Optional.of(OPENING_ROTATION_IN_PROGRESS);
            case 'K' -> Optional.of(KILL_SWITCH_REENTRY_REQUIRED);
            case 'L' -> Optional.of(FULL_REPLENISHMENT_REQUIRED);
            case 'M' -> Optional.of(ACTIVE_COUNTER_EXCEEDED);
            case 'N' -> Optional.of(TOO_LATE_TO_ACT);
            case 'P' -> Optional.of(NOT_IN_FREE_TRADING);
            case 'Q' -> Optional.of(INVALID_AUCTION_INFORMATION);
            case 'R' -> Optional.of(MARKET_CLOSED);
            case 'S' -> Optional.of(POST_ONLY_REPRICE);
            case 'T' -> Optional.of(REQUEST_PENDING);
            case 'Y' -> Optional.of(INVALID_FORMAT_BAD_BLOCK);
            case 'Z' -> Optional.of(SYSTEM_ERROR);
            default -> Optional.empty();
        };
    }
}
