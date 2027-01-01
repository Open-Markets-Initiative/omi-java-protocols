package omi.flyweights.siac.cts.output.cta.v2_11_b.enums;

/**
 * Identifies the type of Index message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndicesMessageType {

    /**
     * Index Message
     */
    INDEX_MESSAGE('I'),

    /**
     * Bid And Offer Index Message
     */
    BID_AND_OFFER_INDEX_MESSAGE('Q');

    private static final IndicesMessageType[] BY_WIRE = new IndicesMessageType[256];

    static {
        for (IndicesMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IndicesMessageType(char wire) {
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
    public static IndicesMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
