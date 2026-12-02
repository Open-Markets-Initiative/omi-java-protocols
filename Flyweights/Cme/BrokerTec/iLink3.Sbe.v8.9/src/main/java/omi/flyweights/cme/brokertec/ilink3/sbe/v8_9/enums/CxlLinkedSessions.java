package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums;

/**
 * Value is echoed back from inbound customer request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CxlLinkedSessions {

    /**
     * Value is echoed back from inbound customer request
     */
    NO_VALUE((short) 255),

    /**
     * False, No
     */
    FALSE((short) 0),

    /**
     * True, Yes
     */
    TRUE((short) 1);

    private static final CxlLinkedSessions[] BY_WIRE = new CxlLinkedSessions[256];

    static {
        for (CxlLinkedSessions value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CxlLinkedSessions(short wire) {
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
    public static CxlLinkedSessions get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
