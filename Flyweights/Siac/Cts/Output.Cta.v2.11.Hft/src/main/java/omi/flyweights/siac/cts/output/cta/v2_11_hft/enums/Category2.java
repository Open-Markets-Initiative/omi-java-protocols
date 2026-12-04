package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Reason for Trade-Through Exemption / Other Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Category2 {

    /**
     * No Trade Through Exempt Reason
     */
    NO_TRADE_THROUGH_EXEMPT_REASON(' '),

    /**
     * Inter Market Sweep Order
     */
    INTER_MARKET_SWEEP_ORDER('F'),

    /**
     * Market Center Opening Trade
     */
    MARKET_CENTER_OPENING_TRADE('O'),

    /**
     * Derivatively Priced
     */
    DERIVATIVELY_PRICED('4'),

    /**
     * Market Center Reopening Trade
     */
    MARKET_CENTER_REOPENING_TRADE('5'),

    /**
     * Market Center Closing Trade
     */
    MARKET_CENTER_CLOSING_TRADE('6'),

    /**
     * Qualified Contingent Trade
     */
    QUALIFIED_CONTINGENT_TRADE('7'),

    /**
     * Reserved 8
     */
    RESERVED_8('8'),

    /**
     * Corrected Consolidated Close Price As Per Listing Market
     */
    CORRECTED_CONSOLIDATED_CLOSE_PRICE_AS_PER_LISTING_MARKET('9');

    private static final Category2[] BY_WIRE = new Category2[256];

    static {
        for (Category2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Category2(char wire) {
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
    public static Category2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
