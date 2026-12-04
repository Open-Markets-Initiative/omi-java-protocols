package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

/**
 * Indicates the primary listing market for the stock.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListingMarket {

    /**
     * The TMX Senior Market (TSX)
     */
    THE_TMX_SENIOR_MARKET('T'),

    /**
     * The Canadian Securities Exchange
     */
    THE_CANADIAN_SECURITIES_EXCHANGE('C'),

    /**
     * The TMX Venture Market
     */
    THE_TMX_VENTURE_MARKET('V'),

    /**
     * The NEO Exchange
     */
    THE_NEO_EXCHANGE('N');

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
