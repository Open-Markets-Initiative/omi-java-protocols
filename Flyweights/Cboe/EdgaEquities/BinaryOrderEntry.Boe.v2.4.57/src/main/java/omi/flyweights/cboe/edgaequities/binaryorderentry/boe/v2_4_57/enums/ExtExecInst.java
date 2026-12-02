package omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums;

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
     * Retail Order, eligible for Retail rebate. BYX and EDGX:
     */
    RETAIL_ORDER_ELIGIBLE_FOR_RETAIL_REBATE('R'),

    /**
     * Retail Order (Price Improvement Only)
     */
    RETAIL_ORDER('P'),

    /**
     * Retail Price Improving Order EDGX:
     */
    RETAIL_PRICE_IMPROVING_ORDER('T'),

    /**
     * Retail Priority Order; eligible for Retail Priority and Retail rebate rate.
     */
    RETAIL_PRIORITY_ORDER('X');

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
