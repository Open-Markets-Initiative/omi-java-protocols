package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * Whether the order relates to liquidity provision activity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityProvisionIndicatorValue {

    /**
     * No Liquidity Provision
     */
    NO_LIQUIDITY_PROVISION('N'),

    /**
     * Liquidity Provision
     */
    LIQUIDITY_PROVISION('Y');

    private static final LiquidityProvisionIndicatorValue[] BY_WIRE = new LiquidityProvisionIndicatorValue[256];

    static {
        for (LiquidityProvisionIndicatorValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityProvisionIndicatorValue(char wire) {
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
    public static LiquidityProvisionIndicatorValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
