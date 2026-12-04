package omi.cboe.bxeequities.auctionfeed.asciipitch.v1_4.enums;

import java.util.Optional;

/**
 * Single ASCII character identifying the sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Disseminates indicative price and size information during auctions for Cboe auction-eligible securities.
     */
    AUCTION_UPDATE_MESSAGE('l', "Disseminates indicative price and size information during auctions for Cboe auction-eligible securities."),

    /**
     * Disseminates the results of an auction in a Cboe auction-eligible security.
     */
    AUCTION_SUMMARY_MESSAGE('j', "Disseminates the results of an auction in a Cboe auction-eligible security.");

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
            case 'l' -> Optional.of(AUCTION_UPDATE_MESSAGE);
            case 'j' -> Optional.of(AUCTION_SUMMARY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
