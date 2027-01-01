package omi.flyweights.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.enums;

/**
 * Sequenced Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Auction Update messages disseminate Cboe price and size information during auctions for Cboe listed securities and for CMC.
     */
    AUCTION_UPDATE_MESSAGE('I'),

    /**
     * The extended version of the Auction Update message accommodates larger prices.
     */
    EXTENDED_AUCTION_UPDATE_MESSAGE('3'),

    /**
     * Auction Summary messages disseminate the results of a Cboe listed security auction and for Cboe Market Close.
     */
    AUCTION_SUMMARY_MESSAGE('J'),

    /**
     * The extended version of the Auction Summary message accommodates larger prices.
     */
    EXTENDED_AUCTION_SUMMARY_MESSAGE('4');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
