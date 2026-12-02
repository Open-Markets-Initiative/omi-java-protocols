package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * "Y" = CCP Session Trade, "N" = Not CCP Session Trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CcpSessionTrade {

    /**
     * Ccp Session Trade
     */
    CCP_SESSION_TRADE('Y'),

    /**
     * Not Ccp Session Trade
     */
    NOT_CCP_SESSION_TRADE('N');

    private static final CcpSessionTrade[] BY_WIRE = new CcpSessionTrade[256];

    static {
        for (CcpSessionTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CcpSessionTrade(char wire) {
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
    public static CcpSessionTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
