package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Type of the product
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProductType {

    /**
     * Equity
     */
    EQUITY((short) 1),

    /**
     * Fixed income
     */
    FIXED_INCOME((short) 2),

    /**
     * Derivative Futures
     */
    DERIVATIVE_FUTURES((short) 3),

    /**
     * Derivative Options
     */
    DERIVATIVE_OPTIONS((short) 4),

    /**
     * Index
     */
    INDEX((short) 5),

    /**
     * Currency
     */
    CURRENCY((short) 6),

    /**
     * Structured Product
     */
    STRUCTURED_PRODUCT((short) 7),

    /**
     * Tracker
     */
    TRACKER((short) 9);

    private static final ProductType[] BY_WIRE = new ProductType[256];

    static {
        for (ProductType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ProductType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ProductType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
