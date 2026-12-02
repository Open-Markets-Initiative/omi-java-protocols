package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums;

/**
 * How the price was determined.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenCloseIndicator {

    /**
     * Auction Trade
     */
    AUCTION_TRADE('A'),

    /**
     * Regular Trade
     */
    REGULAR_TRADE('B'),

    /**
     * Mid Point
     */
    MID_POINT('C'),

    /**
     * Last Regular Trade
     */
    LAST_REGULAR_TRADE('D'),

    /**
     * Last Auction
     */
    LAST_AUCTION('E'),

    /**
     * Manual
     */
    MANUAL('F'),

    /**
     * Vwap
     */
    VWAP('H'),

    /**
     * Previous Close
     */
    PREVIOUS_CLOSE('I'),

    /**
     * Theoretical Price
     */
    THEORETICAL_PRICE('T'),

    /**
     * Best Bid
     */
    BEST_BID('U'),

    /**
     * Best Offer
     */
    BEST_OFFER('V'),

    /**
     * None
     */
    NONE('W'),

    /**
     * Vwap Of Last N Trades
     */
    VWAP_OF_LAST_N_TRADES('X'),

    /**
     * Reference Price
     */
    REFERENCE_PRICE('Y'),

    /**
     * Price Unavailable
     */
    PRICE_UNAVAILABLE('Z');

    private static final OpenCloseIndicator[] BY_WIRE = new OpenCloseIndicator[256];

    static {
        for (OpenCloseIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenCloseIndicator(char wire) {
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
    public static OpenCloseIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
