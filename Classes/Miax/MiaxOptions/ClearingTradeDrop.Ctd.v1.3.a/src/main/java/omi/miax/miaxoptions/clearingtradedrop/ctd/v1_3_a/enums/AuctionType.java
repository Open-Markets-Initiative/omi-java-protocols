package omi.miax.miaxoptions.clearingtradedrop.ctd.v1_3_a.enums;

import java.util.Optional;

/**
 * Auction Type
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
    LIQUIDITY_REFRESH('5', "Liquidity Refresh");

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
            default -> Optional.empty();
        };
    }
}
