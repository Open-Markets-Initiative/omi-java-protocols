package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

/**
 * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockLegShortSale {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N'),

    /**
     * Sell Short (Sold Short on executions)
     */
    SELL_SHORT('H'),

    /**
     * Sell Short Exempt (Sold Short Exempt on executions)
     */
    SELL_SHORT_EXEMPT('E');

    private static final StockLegShortSale[] BY_WIRE = new StockLegShortSale[256];

    static {
        for (StockLegShortSale value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StockLegShortSale(char wire) {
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
    public static StockLegShortSale get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
