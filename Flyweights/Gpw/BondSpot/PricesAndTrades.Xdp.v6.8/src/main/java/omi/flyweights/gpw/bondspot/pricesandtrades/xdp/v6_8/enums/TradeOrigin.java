package omi.flyweights.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

/**
 * This field indicates the origin of the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeOrigin {

    /**
     * Orders From The Book
     */
    ORDERS_FROM_THE_BOOK('B'),

    /**
     * Block Trade
     */
    BLOCK_TRADE('O'),

    /**
     * Ipo Trade
     */
    IPO_TRADE('I'),

    /**
     * Tender Offer Trade
     */
    TENDER_OFFER_TRADE('T'),

    /**
     * Biso Trade
     */
    BISO_TRADE('S'),

    /**
     * Trade Reporting For Future Use
     */
    TRADE_REPORTING_FOR_FUTURE_USE('R');

    private static final TradeOrigin[] BY_WIRE = new TradeOrigin[256];

    static {
        for (TradeOrigin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeOrigin(char wire) {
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
    public static TradeOrigin get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
