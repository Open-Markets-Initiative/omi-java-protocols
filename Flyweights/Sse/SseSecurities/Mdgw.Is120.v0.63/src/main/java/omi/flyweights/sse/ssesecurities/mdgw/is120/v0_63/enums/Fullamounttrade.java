package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Whether the trade is for the full amount
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Fullamounttrade {

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No
     */
    NO((short) 2);

    private static final Fullamounttrade[] BY_WIRE = new Fullamounttrade[256];

    static {
        for (Fullamounttrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Fullamounttrade(short wire) {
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
    public static Fullamounttrade get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
