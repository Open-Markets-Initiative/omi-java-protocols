package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Side
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Side {

    /**
     * no change in Side
     */
    NO_CHANGE_IN_SIDE((short) 0),

    /**
     * buy
     */
    BUY((short) 1),

    /**
     * sell
     */
    SELL((short) 2),

    /**
     * sell short
     */
    SELL_SHORT((short) 3),

    /**
     * sell short exempt
     */
    SELL_SHORT_EXEMPT((short) 4),

    /**
     * cross
     */
    CROSS((short) 5),

    /**
     * cross short
     */
    CROSS_SHORT((short) 6),

    /**
     * cross short exempt
     */
    CROSS_SHORT_EXEMPT((short) 7);

    private static final Side[] BY_WIRE = new Side[256];

    static {
        for (Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Side(short wire) {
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
    public static Side get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
