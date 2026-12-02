package omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.enums;

/**
 * Code identifying the primary listing market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListingMarket {

    /**
     * Tsx
     */
    TSX('T'),

    /**
     * Venture
     */
    VENTURE('V'),

    /**
     * Cse
     */
    CSE('C'),

    /**
     * Neo
     */
    NEO('N');

    private static final ListingMarket[] BY_WIRE = new ListingMarket[256];

    static {
        for (ListingMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ListingMarket(char wire) {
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
    public static ListingMarket get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
