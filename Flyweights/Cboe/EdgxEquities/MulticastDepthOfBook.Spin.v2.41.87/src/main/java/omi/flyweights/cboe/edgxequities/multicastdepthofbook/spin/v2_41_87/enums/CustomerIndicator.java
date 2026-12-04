package omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_87.enums;

/**
 * Space filled on all equities markets. R = Retail Priority order (EDGX Equities only).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerIndicator {

    /**
     * Retail Priority Order Edgx Equities Only
     */
    RETAIL_PRIORITY_ORDER_EDGX_EQUITIES_ONLY('R');

    private static final CustomerIndicator[] BY_WIRE = new CustomerIndicator[256];

    static {
        for (CustomerIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CustomerIndicator(char wire) {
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
    public static CustomerIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
