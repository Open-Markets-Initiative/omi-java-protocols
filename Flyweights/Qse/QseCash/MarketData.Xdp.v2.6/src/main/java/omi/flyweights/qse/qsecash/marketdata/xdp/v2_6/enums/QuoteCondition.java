package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Liquidity provider presence indicator:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * No Liquidity Provider Lp
     */
    NO_LIQUIDITY_PROVIDER_LP('0'),

    /**
     * Lp Only On Ask Side
     */
    LP_ONLY_ON_ASK_SIDE('1'),

    /**
     * Lp Only On Bid Side
     */
    LP_ONLY_ON_BID_SIDE('2'),

    /**
     * Lp On Ask And Bid Sides
     */
    LP_ON_ASK_AND_BID_SIDES('3');

    private static final QuoteCondition[] BY_WIRE = new QuoteCondition[256];

    static {
        for (QuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteCondition(char wire) {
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
    public static QuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
