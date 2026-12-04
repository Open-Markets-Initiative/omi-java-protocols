package omi.bmv.bmvmarketdata.product11.intra.v1_1.enums;

import java.util.Optional;

/**
 * "P" – Opening Auction "S" – Other Auctions " " – Continuous Market "N" – Not Applicable
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionIndicator {

    /**
     * Opening Auction
     */
    OPENING_AUCTION('P', "Opening Auction"),

    /**
     * Other Auctions
     */
    OTHER_AUCTIONS('S', "Other Auctions"),

    /**
     * Continuous Market
     */
    CONTINUOUS_MARKET(' ', "Continuous Market"),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N', "Not Applicable");

    private final char wire;

    private final String description;

    AuctionIndicator(char wire, String description) {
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
    public static Optional<AuctionIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(OPENING_AUCTION);
            case 'S' -> Optional.of(OTHER_AUCTIONS);
            case ' ' -> Optional.of(CONTINUOUS_MARKET);
            case 'N' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
