package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

/**
 * Product ID format, 1 for a numeric and 2 for a text product ID.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SymbolType {

    /**
     * Numeric Product Id
     */
    NUMERIC_PRODUCT_ID((short) 1),

    /**
     * Text Product Id
     */
    TEXT_PRODUCT_ID((short) 2),

    /**
     * Numeric Product Id Long Format
     */
    NUMERIC_PRODUCT_ID_LONG_FORMAT((short) 3),

    /**
     * Text Product Id Long Format
     */
    TEXT_PRODUCT_ID_LONG_FORMAT((short) 4);

    private static final SymbolType[] BY_WIRE = new SymbolType[256];

    static {
        for (SymbolType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SymbolType(short wire) {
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
    public static SymbolType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
