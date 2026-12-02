package omi.flyweights.cme.globex.derived.sbe.v12_0.enums;

/**
 * Indicates which side is aggressor of the trade
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AggressorSide {

    /**
     * Indicates which side is aggressor of the trade
     */
    NO_VALUE((short) 255),

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2);

    private static final AggressorSide[] BY_WIRE = new AggressorSide[256];

    static {
        for (AggressorSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AggressorSide(short wire) {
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
    public static AggressorSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
