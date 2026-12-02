package omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums;

/**
 * Boolean flag (0/1) to automatically send a quote request message following the security definition (35=d) message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AutoQuoteRequest {

    /**
     * False, No
     */
    FALSE((short) 0),

    /**
     * True, Yes
     */
    TRUE((short) 1);

    private static final AutoQuoteRequest[] BY_WIRE = new AutoQuoteRequest[256];

    static {
        for (AutoQuoteRequest value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AutoQuoteRequest(short wire) {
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
    public static AutoQuoteRequest get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
