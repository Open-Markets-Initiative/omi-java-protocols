package omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.enums;

/**
 * The tick direction of this trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickDirection {

    /**
     * Lower Than Previous Last Sale
     */
    LOWER_THAN_PREVIOUS_LAST_SALE('-'),

    /**
     * Higher Than Previous Last Sale
     */
    HIGHER_THAN_PREVIOUS_LAST_SALE('+'),

    /**
     * No Change From Or Since Tse Previous Close Or First Tse Trade Of An Ipo
     */
    NO_CHANGE_FROM_OR_SINCE_TSE_PREVIOUS_CLOSE_OR_FIRST_TSE_TRADE_OF_AN_IPO('0'),

    /**
     * Same As Previous Last Sale And Most Recent Price Change Was Downward
     */
    SAME_AS_PREVIOUS_LAST_SALE_AND_MOST_RECENT_PRICE_CHANGE_WAS_DOWNWARD('D'),

    /**
     * Same As Previous Last Sale And Most Recent Price Change Was Upward
     */
    SAME_AS_PREVIOUS_LAST_SALE_AND_MOST_RECENT_PRICE_CHANGE_WAS_UPWARD('U');

    private static final TickDirection[] BY_WIRE = new TickDirection[256];

    static {
        for (TickDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TickDirection(char wire) {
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
    public static TickDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
