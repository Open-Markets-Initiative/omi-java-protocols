package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * custOrderHandlingInst
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustOrderHandlingInst {

    /**
     * Vendor-provided platform billed by executing broker
     */
    C('C'),

    /**
     * Other, including other-provided screen
     */
    D('D'),

    /**
     * Sponsored access via exchange API or provided by executing broker
     */
    G('G'),

    /**
     * Premium algorithmic trading provider billed by executing broker
     */
    H('H'),

    /**
     * Desk
     */
    W('W'),

    /**
     * Electronic
     */
    Y('Y'),

    /**
     * custOrderHandlingInst
     */
    NO_VALUE('0');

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
