package omi.flyweights.siac.cqs.output.cta.v1_91.enums;

/**
 * Quote message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteMessageType {

    /**
     * Auction Status Message
     */
    AUCTION_STATUS_MESSAGE('A'),

    /**
     * Long Quote Message
     */
    LONG_QUOTE_MESSAGE('L'),

    /**
     * Short Quote Message
     */
    SHORT_QUOTE_MESSAGE('Q'),

    /**
     * Special Long Quote Message
     */
    SPECIAL_LONG_QUOTE_MESSAGE('S');

    private static final QuoteMessageType[] BY_WIRE = new QuoteMessageType[256];

    static {
        for (QuoteMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteMessageType(char wire) {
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
    public static QuoteMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
