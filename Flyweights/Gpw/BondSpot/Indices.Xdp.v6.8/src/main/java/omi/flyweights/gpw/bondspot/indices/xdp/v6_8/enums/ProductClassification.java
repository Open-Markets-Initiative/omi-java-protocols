package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Information product classification
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProductClassification {

    /**
     * Wse Index From The Main Market
     */
    WSE_INDEX_FROM_THE_MAIN_MARKET('W'),

    /**
     * External Index
     */
    EXTERNAL_INDEX('Z'),

    /**
     * Another Wse Information Product
     */
    ANOTHER_WSE_INFORMATION_PRODUCT('V'),

    /**
     * Wse Strategy Dividend Point Index
     */
    WSE_STRATEGY_DIVIDEND_POINT_INDEX('M'),

    /**
     * Wse Strategy Index Of Short Type
     */
    WSE_STRATEGY_INDEX_OF_SHORT_TYPE('S'),

    /**
     * Wse Strategy Index Of Leverage Type
     */
    WSE_STRATEGY_INDEX_OF_LEVERAGE_TYPE('L');

    private static final ProductClassification[] BY_WIRE = new ProductClassification[256];

    static {
        for (ProductClassification value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ProductClassification(char wire) {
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
    public static ProductClassification get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
