package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Security type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TickbytickMarketDataMessageSecuritytype {

    /**
     * Bonds (non-matched trading)
     */
    BONDS_NONMATCHED_TRADING((short) 13);

    private static final TickbytickMarketDataMessageSecuritytype[] BY_WIRE = new TickbytickMarketDataMessageSecuritytype[256];

    static {
        for (TickbytickMarketDataMessageSecuritytype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TickbytickMarketDataMessageSecuritytype(short wire) {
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
    public static TickbytickMarketDataMessageSecuritytype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
