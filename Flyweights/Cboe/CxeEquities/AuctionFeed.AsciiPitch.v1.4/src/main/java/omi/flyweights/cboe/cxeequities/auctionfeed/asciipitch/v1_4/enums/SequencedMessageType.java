package omi.flyweights.cboe.cxeequities.auctionfeed.asciipitch.v1_4.enums;

/**
 * Single ASCII character identifying the sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Disseminates indicative price and size information during auctions for Cboe auction-eligible securities.
     */
    AUCTION_UPDATE_MESSAGE('l'),

    /**
     * Disseminates the results of an auction in a Cboe auction-eligible security.
     */
    AUCTION_SUMMARY_MESSAGE('j');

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
