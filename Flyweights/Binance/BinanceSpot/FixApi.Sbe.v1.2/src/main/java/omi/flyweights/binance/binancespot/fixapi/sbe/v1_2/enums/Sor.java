package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * SOR
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Sor {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * SOR
     */
    NO_VALUE((short) 255);

    private static final Sor[] BY_WIRE = new Sor[256];

    static {
        for (Sor value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Sor(short wire) {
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
    public static Sor get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
