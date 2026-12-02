package omi.flyweights.eurex.t7.eti.fbe.v15_0.enums;

/**
 * Defines the LegInputSource values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LegInputSource {

    /**
     * Client Broker
     */
    CLIENT_BROKER((short) 1),

    /**
     * Proprietary Broker
     */
    PROPRIETARY_BROKER((short) 2),

    /**
     * Buy side
     */
    BUY_SIDE((short) 3),

    /**
     * Sell side
     */
    SELL_SIDE((short) 4),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final LegInputSource[] BY_WIRE = new LegInputSource[256];

    static {
        for (LegInputSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LegInputSource(short wire) {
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
    public static LegInputSource get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
