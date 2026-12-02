package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.enums;

/**
 * product
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Product {

    /**
     * Commodity.
     */
    COMMODITY((short) 2),

    /**
     * Corporate Fixed Income.
     */
    CORPORATE((short) 3),

    /**
     * Currency.
     */
    CURRENCY((short) 4),

    /**
     * Equity.
     */
    EQUITY((short) 5),

    /**
     * Public debt.
     */
    GOVERNMENT((short) 6),

    /**
     * Index.
     */
    INDEX((short) 7),

    /**
     * Economic indicator.
     */
    ECONOMIC_INDICATOR((short) 15),

    /**
     * Multileg.
     */
    MULTILEG((short) 16);

    private static final Product[] BY_WIRE = new Product[256];

    static {
        for (Product value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Product(short wire) {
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
    public static Product get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
