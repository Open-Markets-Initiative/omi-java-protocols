package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.enums;

/**
 * Execution source code provided during order entry to describe broker service
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustOrderHandlingInst {

    /**
     * high touch
     */
    DESK('W'),

    /**
     * Electronic
     */
    ELECTRONIC('Y'),

    /**
     * Vendor Provided Platform Billed By
     */
    VENDORPROVIDED_PLATFORM_BILLED_BY_EXECUTING_BROKER('C'),

    /**
     * Sponsored Access Via Exchange Api
     */
    SPONSORED_ACCESS_VIA_EXCHANGE_API_OR_FIX_PROVIDED_BY_EXECUTING_BROKER('G'),

    /**
     * Premium Algorithmic Trading
     */
    PREMIUM_ALGORITHMIC_TRADING_PROVIDER_BILLED_BY_EXECUTING_BROKER('H'),

    /**
     * Other
     */
    OTHER('D'),

    /**
     * NULL (0x00), Apply Default
     */
    APPLY_DEFAULT('0');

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
