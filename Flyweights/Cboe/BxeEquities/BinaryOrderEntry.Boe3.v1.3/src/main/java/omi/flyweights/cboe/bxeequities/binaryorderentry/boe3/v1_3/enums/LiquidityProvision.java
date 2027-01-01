package omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums;

/**
 * Whether the order is related to liquidity provision activity, as defined by MiFID II
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityProvision {

    /**
     * Not Liquidity Provision (default)
     */
    NOT_LIQUIDITY_PROVISION('N'),

    /**
     * Liquidity Provision
     */
    LIQUIDITY_PROVISION('Y');

    private static final LiquidityProvision[] BY_WIRE = new LiquidityProvision[256];

    static {
        for (LiquidityProvision value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityProvision(char wire) {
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
    public static LiquidityProvision get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
