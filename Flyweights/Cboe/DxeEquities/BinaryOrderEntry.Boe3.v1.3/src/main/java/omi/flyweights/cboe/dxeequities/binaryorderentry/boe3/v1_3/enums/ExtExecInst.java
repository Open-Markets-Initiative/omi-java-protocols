package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.enums;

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
     * Retail Order
     */
    RETAIL_ORDER('R'),

    /**
     * Retail Liquidity Provision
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
