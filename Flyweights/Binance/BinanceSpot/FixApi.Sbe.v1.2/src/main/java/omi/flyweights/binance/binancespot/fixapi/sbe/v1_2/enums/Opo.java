package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * OPO
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Opo {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * OPO
     */
    NO_VALUE((short) 255);

    private static final Opo[] BY_WIRE = new Opo[256];

    static {
        for (Opo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Opo(short wire) {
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
    public static Opo get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
