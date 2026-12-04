package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.enums;

/**
 * Extended execution instruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExtExecInst {

    /**
     * None
     */
    NONE('N'),

    /**
     * Retail Order Eligible For Retail Rebate
     */
    RETAIL_ORDER_ELIGIBLE_FOR_RETAIL_REBATE('R'),

    /**
     * BYX and EDGX
     */
    RETAIL_ORDER_PRICE_IMPROVEMENT_ONLY('P'),

    /**
     * BYX and EDGX
     */
    RETAIL_PRICE_IMPROVING_ORDER('T'),

    /**
     * EDGX
     */
    RETAIL_PRIORITY_ORDER_ELIGIBLE_FOR_RETAIL_PRIORITY_AND_RETAIL_REBATE_RATE('X');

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
