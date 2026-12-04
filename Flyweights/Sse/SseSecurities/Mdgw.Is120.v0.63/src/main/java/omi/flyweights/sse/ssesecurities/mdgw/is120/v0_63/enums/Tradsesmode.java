package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Trading session mode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Tradsesmode {

    /**
     * System test
     */
    SYSTEM_TEST((short) 1),

    /**
     * Simulated trading
     */
    SIMULATED_TRADING((short) 2),

    /**
     * Production (normal trading)
     */
    PRODUCTION_NORMAL_TRADING((short) 3);

    private static final Tradsesmode[] BY_WIRE = new Tradsesmode[256];

    static {
        for (Tradsesmode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Tradsesmode(short wire) {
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
    public static Tradsesmode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
