package omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums;

/**
 * The side of the visible passive order(s) that triggered the trade summary.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeSummarySide {

    /**
     * No Side Only Hidden Quantity Executed
     */
    NO_SIDE_ONLY_HIDDEN_QUANTITY_EXECUTED(' '),

    /**
     * Buy Side
     */
    BUY_SIDE('B'),

    /**
     * Sell Side
     */
    SELL_SIDE('S');

    private static final TradeSummarySide[] BY_WIRE = new TradeSummarySide[256];

    static {
        for (TradeSummarySide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeSummarySide(char wire) {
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
    public static TradeSummarySide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
