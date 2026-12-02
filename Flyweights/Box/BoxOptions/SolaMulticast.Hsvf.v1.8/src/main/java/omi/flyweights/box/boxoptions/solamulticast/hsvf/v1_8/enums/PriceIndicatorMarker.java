package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums;

/**
 * Identifies the type of transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceIndicatorMarker {

    /**
     * As Of Trade
     */
    AS_OF_TRADE('A'),

    /**
     * Trades Performed At The End Of A Pip Allocation Phase
     */
    TRADES_PERFORMED_AT_THE_END_OF_A_PIP_ALLOCATION_PHASE('C'),

    /**
     * Late Trade
     */
    LATE_TRADE('L'),

    /**
     * Trades Performed During The Opening
     */
    TRADES_PERFORMED_DURING_THE_OPENING('O'),

    /**
     * Reference Price
     */
    REFERENCE_PRICE('S'),

    /**
     * Trades Resulting From The Transmission Of An Iso Inbound Order
     */
    TRADES_RESULTING_FROM_THE_TRANSMISSION_OF_AN_ISO_INBOUND_ORDER('W'),

    /**
     * Trades Performed When The Market Is Crossed
     */
    TRADES_PERFORMED_WHEN_THE_MARKET_IS_CROSSED('X'),

    /**
     * Contingent Trade Price Of The Trade Was Not Controlled Against The Nbbo
     */
    CONTINGENT_TRADE_PRICE_OF_THE_TRADE_WAS_NOT_CONTROLLED_AGAINST_THE_NBBO('G'),

    /**
     * Trade Involving An Implied Order Or Leg Trade Of A Complex Order Instrument
     */
    TRADE_INVOLVING_AN_IMPLIED_ORDER_OR_LEG_TRADE_OF_A_COMPLEX_ORDER_INSTRUMENT('I'),

    /**
     * Trade Done On A Complex Order Instrument
     */
    TRADE_DONE_ON_A_COMPLEX_ORDER_INSTRUMENT('P'),

    /**
     * Actual Transaction Took Place
     */
    ACTUAL_TRANSACTION_TOOK_PLACE(' ');

    private static final PriceIndicatorMarker[] BY_WIRE = new PriceIndicatorMarker[256];

    static {
        for (PriceIndicatorMarker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceIndicatorMarker(char wire) {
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
    public static PriceIndicatorMarker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
