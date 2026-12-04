package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.enums;

/**
 * Re-pricing and display options
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisplayIndicator {

    /**
     * As determined by port level setting (defaults to S)
     */
    DEFAULT('V'),

    /**
     * Price Adjust
     */
    PRICE_ADJUST('P'),

    /**
     * Multiple Price Adjust
     */
    MULTIPLE_PRICE_ADJUST('m'),

    /**
     * Cancel Back The Order If It Cannot Be Booked And Displayed Without Adjustment
     */
    CANCEL_BACK_THE_ORDER_IF_IT_CANNOT_BE_BOOKED_AND_DISPLAYED_WITHOUT_ADJUSTMENT('R'),

    /**
     * Hidden Cancel Back The Order If It Cannot Be Booked Without Adjustment
     */
    HIDDEN_CANCEL_BACK_THE_ORDER_IF_IT_CANNOT_BE_BOOKED_WITHOUT_ADJUSTMENT('r'),

    /**
     * This is to override an opt-out of Display Price Siding at the port level
     */
    DISPLAY_PRICE_SLIDING('S'),

    /**
     * Display Price Sliding But Cancel Back If Order Crosses The Nbbo On Entry
     */
    DISPLAY_PRICE_SLIDING_BUT_CANCEL_BACK_IF_ORDER_CROSSES_THE_NBBO_ON_ENTRY('L'),

    /**
     * Multiple Display Price Sliding
     */
    MULTIPLE_DISPLAY_PRICE_SLIDING('M'),

    /**
     * Hidden Multiple Price Slide
     */
    HIDDEN_MULTIPLE_PRICE_SLIDE('h'),

    /**
     * For visible peg orders only; others will be rejected
     */
    VISIBLE('v'),

    /**
     * Implied for Midpoint Peg orders
     */
    INVISIBLE('I'),

    /**
     * Applicable only to fully routable, IOC orders (RoutingInst = R and TimeInForce = 3). After walking the price to the limit, there will be no final scrape at Cboe and the cancel reason code will state X (Expired) rather than N (No Liquidity).
     */
    NO_RESCRAPE_AT_LIMIT('N');

    private static final DisplayIndicator[] BY_WIRE = new DisplayIndicator[256];

    static {
        for (DisplayIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisplayIndicator(char wire) {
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
    public static DisplayIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
