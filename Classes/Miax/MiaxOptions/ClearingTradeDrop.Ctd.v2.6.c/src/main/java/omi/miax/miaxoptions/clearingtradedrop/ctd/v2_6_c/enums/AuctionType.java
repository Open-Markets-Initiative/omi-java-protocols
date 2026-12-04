package omi.miax.miaxoptions.clearingtradedrop.ctd.v2_6_c.enums;

import java.util.Optional;

/**
 * Simple Market Auction Type. Only applicable when Market State is Auction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ', "Not Applicable"),

    /**
     * Opening
     */
    OPENING('1', "Opening"),

    /**
     * Reopening
     */
    REOPENING('2', "Reopening"),

    /**
     * Closing
     */
    CLOSING('3', "Closing"),

    /**
     * Routing
     */
    ROUTING('4', "Routing"),

    /**
     * Liquidity Refresh
     */
    LIQUIDITY_REFRESH('5', "Liquidity Refresh"),

    /**
     * Prime Paired Order
     */
    PRIME_PAIRED_ORDER('6', "Prime Paired Order"),

    /**
     * Prime Customer Cross
     */
    PRIME_CUSTOMER_CROSS('7', "Prime Customer Cross"),

    /**
     * Prime Qualified Contingent Cross
     */
    PRIME_QUALIFIED_CONTINGENT_CROSS('8', "Prime Qualified Contingent Cross"),

    /**
     * Liquidity Exposure Process (LEP)
     */
    LIQUIDITY_EXPOSURE_PROCESS('9', "Liquidity Exposure Process (LEP)"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    AuctionType(char wire, String description) {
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
    public static Optional<AuctionType> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(OPENING);
            case '2' -> Optional.of(REOPENING);
            case '3' -> Optional.of(CLOSING);
            case '4' -> Optional.of(ROUTING);
            case '5' -> Optional.of(LIQUIDITY_REFRESH);
            case '6' -> Optional.of(PRIME_PAIRED_ORDER);
            case '7' -> Optional.of(PRIME_CUSTOMER_CROSS);
            case '8' -> Optional.of(PRIME_QUALIFIED_CONTINGENT_CROSS);
            case '9' -> Optional.of(LIQUIDITY_EXPOSURE_PROCESS);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
