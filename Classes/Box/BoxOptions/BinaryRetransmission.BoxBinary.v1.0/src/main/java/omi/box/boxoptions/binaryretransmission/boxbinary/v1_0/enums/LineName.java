package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Specific line name for which market data retransmission is being requested
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LineName {

    /**
     * Top Of Book
     */
    TOP_OF_BOOK('1', "Top Of Book"),

    /**
     * Market Depth
     */
    MARKET_DEPTH('5', "Market Depth"),

    /**
     * Complex
     */
    COMPLEX('C', "Complex"),

    /**
     * Auction
     */
    AUCTION('P', "Auction"),

    /**
     * Dictionary
     */
    DICTIONARY('D', "Dictionary"),

    /**
     * Snapshot Top Of Book
     */
    SNAPSHOT_TOP_OF_BOOK('T', "Snapshot Top Of Book"),

    /**
     * Snapshot Of Market Depth
     */
    SNAPSHOT_OF_MARKET_DEPTH('M', "Snapshot Of Market Depth");

    private final char wire;

    private final String description;

    LineName(char wire, String description) {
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
    public static Optional<LineName> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(TOP_OF_BOOK);
            case '5' -> Optional.of(MARKET_DEPTH);
            case 'C' -> Optional.of(COMPLEX);
            case 'P' -> Optional.of(AUCTION);
            case 'D' -> Optional.of(DICTIONARY);
            case 'T' -> Optional.of(SNAPSHOT_TOP_OF_BOOK);
            case 'M' -> Optional.of(SNAPSHOT_OF_MARKET_DEPTH);
            default -> Optional.empty();
        };
    }
}
