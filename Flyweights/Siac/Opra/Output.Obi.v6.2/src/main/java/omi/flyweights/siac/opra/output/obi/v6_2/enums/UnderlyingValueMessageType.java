package omi.flyweights.siac.opra.output.obi.v6_2.enums;

/**
 * Underlying Value Message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingValueMessageType {

    /**
     * Index based on Last Sale
     */
    INDEX_BASED_ON_LAST_SALE(' '),

    /**
     * Index based on Bid and Offer
     */
    INDEX_BASED_ON_BID_AND_OFFER('I');

    private static final UnderlyingValueMessageType[] BY_WIRE = new UnderlyingValueMessageType[256];

    static {
        for (UnderlyingValueMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnderlyingValueMessageType(char wire) {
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
    public static UnderlyingValueMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
