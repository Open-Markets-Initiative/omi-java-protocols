package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_30.enums;

/**
 * lPActionCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LpActionCode {

    /**
     * Knock_In_By_Issuer_KIBI
     */
    KNOCK_IN_BY_ISSUER_KIBI((short) 1),

    /**
     * Knock_Out_By_Issuer_KOBI
     */
    KNOCK_OUT_BY_ISSUER_KOBI((short) 2),

    /**
     * Payment_After_Knock_Out_PAKO
     */
    PAYMENT_AFTER_KNOCK_OUT_PAKO((short) 3),

    /**
     * Bid_Only
     */
    BID_ONLY((short) 4),

    /**
     * Offer_Only
     */
    OFFER_ONLY((short) 5);

    private static final LpActionCode[] BY_WIRE = new LpActionCode[256];

    static {
        for (LpActionCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LpActionCode(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LpActionCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
