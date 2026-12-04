package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_b.enums;

/**
 * Sell Short indicator if this complex eQuote sells the stock leg of the strategy
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockSellShortIndicator {

    /**
     * Not Short
     */
    NOT_SHORT('N'),

    /**
     * Short
     */
    SHORT('Y'),

    /**
     * Short Exempt
     */
    SHORT_EXEMPT('E'),

    /**
     * (space) = N/A (Not applicable)
     */
    NOT_APPLICABLE(' ');

    private static final StockSellShortIndicator[] BY_WIRE = new StockSellShortIndicator[256];

    static {
        for (StockSellShortIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StockSellShortIndicator(char wire) {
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
    public static StockSellShortIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
