package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums;

/**
 * Codes that apply special information that the Broker / Dealer needs to report, as specified by the customer. Defines source of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustOrderHandlingInst {

    /**
     * FCM provided screen
     */
    FC_MPROVIDEDSCREEN('C'),

    /**
     * Other provided screen
     */
    OTHERPROVIDEDSCREEN('D'),

    /**
     * FCM API or FIX
     */
    FCMAP_IOR_FIX('G'),

    /**
     * Algo Engine
     */
    ALGO_ENGINE('H'),

    /**
     * Desk Electronic
     */
    DESK_ELECTRONIC('W'),

    /**
     * Client Electronic
     */
    CLIENT_ELECTRONIC('Y');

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
