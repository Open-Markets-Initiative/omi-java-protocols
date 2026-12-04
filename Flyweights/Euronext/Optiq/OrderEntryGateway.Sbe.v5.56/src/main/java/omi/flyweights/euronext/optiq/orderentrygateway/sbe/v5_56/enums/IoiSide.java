package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.enums;

/**
 * iOISide
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IoiSide {

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2),

    /**
     * Undisclosed
     */
    UNDISCLOSED((short) 4);

    private static final IoiSide[] BY_WIRE = new IoiSide[256];

    static {
        for (IoiSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IoiSide(short wire) {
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
    public static IoiSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
