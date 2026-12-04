package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Retransmission category
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Resendtype {

    /**
     * Tick-by-tick market data
     */
    TICKBYTICK_MARKET_DATA((short) 1);

    private static final Resendtype[] BY_WIRE = new Resendtype[256];

    static {
        for (Resendtype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Resendtype(short wire) {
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
    public static Resendtype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
