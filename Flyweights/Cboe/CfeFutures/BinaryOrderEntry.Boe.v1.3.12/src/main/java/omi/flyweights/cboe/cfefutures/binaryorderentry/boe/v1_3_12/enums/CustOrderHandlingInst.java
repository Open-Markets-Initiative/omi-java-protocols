package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums;

/**
 * Defines the CustOrderHandlingInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustOrderHandlingInst {

    /**
     * Desk (high touch)
     */
    DESK('W'),

    /**
     * Electronic (default)
     */
    ELECTRONIC('Y'),

    /**
     * Vendor-provided platform, billed by Executing Broker
     */
    VENDOR_PROVIDED_PLATFORM_BILLED_BY_EXECUTING_BROKER('C'),

    /**
     * Sponsored Access via Exchange API or FIX, provided by executing broker
     */
    SPONSORED_ACCESS_VIA_EXCHANGE_API_OR_FIX_PROVIDED_BY('G'),

    /**
     * Premium algorithmic trading provider, billed by executing broker
     */
    PREMIUM_ALGORITHMIC_TRADING_PROVIDER_BILLED_BY_EXECUTING('H'),

    /**
     * Other, including other-provided screen
     */
    OTHER_INCLUDING_OTHER_PROVIDED_SCREEN('D');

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
