package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_3.enums;

/**
 * Clearing CCP code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CcpCode {

    /**
     * Self clearing
     */
    SELF_CLEARING((short) 1),

    /**
     * Emcfnl 2 A
     */
    EMCFNL_2A((short) 2);

    private static final CcpCode[] BY_WIRE = new CcpCode[256];

    static {
        for (CcpCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CcpCode(short wire) {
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
    public static CcpCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
