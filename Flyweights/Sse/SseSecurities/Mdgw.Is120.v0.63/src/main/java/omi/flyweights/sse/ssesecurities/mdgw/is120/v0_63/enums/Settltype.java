package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Settlement method
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Settltype {

    /**
     * Net settlement
     */
    NET_SETTLEMENT((short) 1),

    /**
     * RTGS
     */
    RTGS((short) 2);

    private static final Settltype[] BY_WIRE = new Settltype[256];

    static {
        for (Settltype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Settltype(short wire) {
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
    public static Settltype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
