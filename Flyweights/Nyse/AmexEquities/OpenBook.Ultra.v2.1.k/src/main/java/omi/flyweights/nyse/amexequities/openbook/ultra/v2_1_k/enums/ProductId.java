package omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_k.enums;

/**
 * Product identifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProductId {

    /**
     * NYSE OpenBook Ultra
     */
    NYSE_OPENBOOK_ULTRA((short) 12),

    /**
     * NYSE American OpenBook Ultra
     */
    NYSE_AMERICAN_OPENBOOK_ULTRA((short) 62);

    private static final ProductId[] BY_WIRE = new ProductId[256];

    static {
        for (ProductId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ProductId(short wire) {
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
    public static ProductId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
