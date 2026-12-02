package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums;

/**
 * massActionScope
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionScope {

    /**
     * ALL_ORDERS_FOR_A_TRADING_SESSION
     */
    ALL_ORDERS_FOR_A_TRADING_SESSION((short) 6),

    /**
     * massActionScope
     */
    NO_VALUE((short) 0);

    private static final MassActionScope[] BY_WIRE = new MassActionScope[256];

    static {
        for (MassActionScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassActionScope(short wire) {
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
    public static MassActionScope get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
