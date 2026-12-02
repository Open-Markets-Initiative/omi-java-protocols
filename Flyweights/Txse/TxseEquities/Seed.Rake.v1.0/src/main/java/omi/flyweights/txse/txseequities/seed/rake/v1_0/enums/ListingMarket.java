package omi.flyweights.txse.txseequities.seed.rake.v1_0.enums;

/**
 * Enum ListingMarket. Added in 0.20.draft; absent in pre-0.20 senders, so it is a length-tolerant trailing field - present only when the frame extends past lotSize.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ListingMarket {

    /**
     * TXSE is not the listing market for this symbol.
     */
    NOT_AVAILABLE((byte) 0),

    /**
     * Texas Stock Exchange, LLC.
     */
    TXSE((byte) 70);

    private static final ListingMarket[] BY_WIRE = new ListingMarket[256];

    static {
        for (ListingMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ListingMarket(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ListingMarket get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
