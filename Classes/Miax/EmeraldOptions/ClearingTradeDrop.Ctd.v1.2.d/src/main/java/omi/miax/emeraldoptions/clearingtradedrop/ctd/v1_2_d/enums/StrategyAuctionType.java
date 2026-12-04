package omi.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

import java.util.Optional;

/**
 * Only applicable when Strategy State is Standard Auction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyAuctionType {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ', "Not Applicable"),

    /**
     * Initial Improvement Opening
     */
    INITIAL_IMPROVEMENT_OPENING('I', "Initial Improvement Opening"),

    /**
     * Initial Improvement Opening: Book Crossed
     */
    INITIAL_IMPROVEMENT_OPENING_BOOK_CROSSED('Y', "Initial Improvement Opening: Book Crossed"),

    /**
     * Upon Receipt Improvement
     */
    UPON_RECEIPT_IMPROVEMENT('U', "Upon Receipt Improvement"),

    /**
     * Reevaluation Improvement
     */
    REEVALUATION_IMPROVEMENT('R', "Reevaluation Improvement"),

    /**
     * Reevaluation Improvement: Book Crossed
     */
    REEVALUATION_IMPROVEMENT_BOOK_CROSSED('P', "Reevaluation Improvement: Book Crossed"),

    /**
     * Immediate Book Uncrossing
     */
    IMMEDIATE_BOOK_UNCROSSING('C', "Immediate Book Uncrossing"),

    /**
     * Complex Liquidity Exposure Process (cLEP)
     */
    COMPLEX_LIQUIDITY_EXPOSURE_PROCESS('L', "Complex Liquidity Exposure Process (cLEP)"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    StrategyAuctionType(char wire, String description) {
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
    public static Optional<StrategyAuctionType> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case 'I' -> Optional.of(INITIAL_IMPROVEMENT_OPENING);
            case 'Y' -> Optional.of(INITIAL_IMPROVEMENT_OPENING_BOOK_CROSSED);
            case 'U' -> Optional.of(UPON_RECEIPT_IMPROVEMENT);
            case 'R' -> Optional.of(REEVALUATION_IMPROVEMENT);
            case 'P' -> Optional.of(REEVALUATION_IMPROVEMENT_BOOK_CROSSED);
            case 'C' -> Optional.of(IMMEDIATE_BOOK_UNCROSSING);
            case 'L' -> Optional.of(COMPLEX_LIQUIDITY_EXPOSURE_PROCESS);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
