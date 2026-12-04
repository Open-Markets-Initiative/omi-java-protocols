package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * Defines the type of trade A: As-Of-Trade B: Block Trade L: Late Trade O: Hidden Trade S: Size Adjustment Trade R: Floor Trade D: Customer Cross Order or Qualified Contingent Cross Order Applies to Solicitation, Facilitation and Floor Trade only: g: Contingent Trade (trade was not controlled against the NBBO)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialTradeIndicator {

    /**
     * As Of Trade
     */
    AS_OF_TRADE('A'),

    /**
     * Block Trade
     */
    BLOCK_TRADE('B'),

    /**
     * Late Trade
     */
    LATE_TRADE('L'),

    /**
     * Hidden Trade
     */
    HIDDEN_TRADE('O'),

    /**
     * Size Adjustment Trade
     */
    SIZE_ADJUSTMENT_TRADE('S'),

    /**
     * Floor Trade
     */
    FLOOR_TRADE('R'),

    /**
     * Customer Cross Order Or Qualified Contingent Cross Order Applies To Solicitation Facilitation And Floor Trade Only
     */
    CUSTOMER_CROSS_ORDER_OR_QUALIFIED_CONTINGENT_CROSS_ORDER_APPLIES_TO_SOLICITATION_FACILITATION_AND_FLOOR_TRADE_ONLY('D'),

    /**
     * Contingent Trade Trade Was Not Controlled Against The Nbbo
     */
    CONTINGENT_TRADE_TRADE_WAS_NOT_CONTROLLED_AGAINST_THE_NBBO('g');

    private static final SpecialTradeIndicator[] BY_WIRE = new SpecialTradeIndicator[256];

    static {
        for (SpecialTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpecialTradeIndicator(char wire) {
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
    public static SpecialTradeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
