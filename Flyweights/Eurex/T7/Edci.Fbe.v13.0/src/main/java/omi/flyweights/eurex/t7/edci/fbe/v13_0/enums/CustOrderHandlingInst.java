package omi.flyweights.eurex.t7.edci.fbe.v13_0.enums;

/**
 * Defines the CustOrderHandlingInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustOrderHandlingInst {

    /**
     * Desk
     */
    W('W'),

    /**
     * Electronic
     */
    Y('Y'),

    /**
     * Vendor-provided Platform billed by Executing Broker
     */
    C('C'),

    /**
     * Sponsored Access via Exchange API or FIX provided by Executing Broker
     */
    G('G'),

    /**
     * Premium Algorithmic Trading Provider billed by Executing Broker
     */
    H('H'),

    /**
     * Other, including Other-provided Screen
     */
    D('D');

    private static final CustOrderHandlingInst[] BY_WIRE = new CustOrderHandlingInst[256];

    static {
        for (CustOrderHandlingInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CustOrderHandlingInst(char wire) {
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
    public static CustOrderHandlingInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
