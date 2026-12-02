package omi.flyweights.nasdaq.nsmequities.level2.itch.v2_0_2026.enums;

/**
 * Denotes the side of the market associated with the price level update
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketSide {

    /**
     * Bid update
     */
    BID_UPDATE('B'),

    /**
     * Offer/ask update
     */
    OFFER_ASK_UPDATE('S');

    private static final MarketSide[] BY_WIRE = new MarketSide[256];

    static {
        for (MarketSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketSide(char wire) {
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
    public static MarketSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
