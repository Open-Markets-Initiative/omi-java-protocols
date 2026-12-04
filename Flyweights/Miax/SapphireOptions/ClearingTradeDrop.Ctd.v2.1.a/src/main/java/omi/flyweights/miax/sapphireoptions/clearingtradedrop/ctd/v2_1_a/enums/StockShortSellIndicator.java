package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Stock Short Sell indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockShortSellIndicator {

    /**
     * Not A Short Sale
     */
    NOT_A_SHORT_SALE('N'),

    /**
     * Short Sale
     */
    SHORT_SALE('Y'),

    /**
     * Short Sale Exempt
     */
    SHORT_SALE_EXEMPT('E'),

    /**
     * ‘ ‘ (space) = Not applicable (e.g. when this is an option leg or a buy stock leg)
     */
    NOT_APPLICABLE(' ');

    private static final StockShortSellIndicator[] BY_WIRE = new StockShortSellIndicator[256];

    static {
        for (StockShortSellIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StockShortSellIndicator(char wire) {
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
    public static StockShortSellIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
