package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.enums;

/**
 * Defines the ContraStockLegShortSale values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraStockLegShortSale {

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

    private static final ContraStockLegShortSale[] BY_WIRE = new ContraStockLegShortSale[256];

    static {
        for (ContraStockLegShortSale value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraStockLegShortSale(char wire) {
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
    public static ContraStockLegShortSale get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
