package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * Defines the ExtExecInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExtExecInst {

    /**
     * None
     */
    NONE('N'),

    /**
     * All Or None (Periodic Auction Only)
     */
    ALL_OR_NONE('G'),

    /**
     * Retail Order
     */
    RETAIL_ORDER('R'),

    /**
     * Retail All Or None
     */
    RETAIL_ALL_OR_NONE('A'),

    /**
     * Retail Liquidity Provision The all or none instruction applies to periodic auctions only. An ExtendedExecInst of L is only valid for attested Retail Liq- uidity Providers. This implies an OrderAttributeTypes (8015) value of 2. Retail liquidity provider orders cannot participate in auctions - they will be rejected if submitted directly, or expired if posted pre-auction transition.
     */
    RETAIL_LIQUIDITY_PROVISION('L');

    private static final ExtExecInst[] BY_WIRE = new ExtExecInst[256];

    static {
        for (ExtExecInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExtExecInst(char wire) {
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
    public static ExtExecInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
