package omi.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.enums;

import java.util.Optional;

/**
 * Sequenced Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Auction Update messages disseminate Cboe price and size information during auctions for Cboe listed securities and for CMC.
     */
    AUCTION_UPDATE_MESSAGE('I', "Auction Update messages disseminate Cboe price and size information during auctions for Cboe listed securities and for CMC."),

    /**
     * The extended version of the Auction Update message accommodates larger prices.
     */
    EXTENDED_AUCTION_UPDATE_MESSAGE('3', "The extended version of the Auction Update message accommodates larger prices."),

    /**
     * Auction Summary messages disseminate the results of a Cboe listed security auction and for Cboe Market Close.
     */
    AUCTION_SUMMARY_MESSAGE('J', "Auction Summary messages disseminate the results of a Cboe listed security auction and for Cboe Market Close."),

    /**
     * The extended version of the Auction Summary message accommodates larger prices.
     */
    EXTENDED_AUCTION_SUMMARY_MESSAGE('4', "The extended version of the Auction Summary message accommodates larger prices.");

    private final char wire;

    private final String description;

    SequencedMessageType(char wire, String description) {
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
    public static Optional<SequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(AUCTION_UPDATE_MESSAGE);
            case '3' -> Optional.of(EXTENDED_AUCTION_UPDATE_MESSAGE);
            case 'J' -> Optional.of(AUCTION_SUMMARY_MESSAGE);
            case '4' -> Optional.of(EXTENDED_AUCTION_SUMMARY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
