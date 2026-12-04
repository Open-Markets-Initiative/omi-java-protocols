package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

/**
 * If this is a multi-leg order for a stock combo where stock leg is to sell StockLegShortSale may be set to H or E. In all other cases value N should be used.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrimaryStockLegShortSale {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N'),

    /**
     * Sell Short; Sold Short in the execution messages
     */
    SELL_SHORT('H'),

    /**
     * Sell Short Exempt; Sold Short Exempt in the execution messages
     */
    SELL_SHORT_EXEMPT('E');

    private static final PrimaryStockLegShortSale[] BY_WIRE = new PrimaryStockLegShortSale[256];

    static {
        for (PrimaryStockLegShortSale value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrimaryStockLegShortSale(char wire) {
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
    public static PrimaryStockLegShortSale get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
