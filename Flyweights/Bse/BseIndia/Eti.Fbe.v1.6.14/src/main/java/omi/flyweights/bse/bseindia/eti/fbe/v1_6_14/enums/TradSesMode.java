package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the TradSesMode values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradSesMode {

    /**
     * Development
     */
    TESTING((short) 1),

    /**
     * Simulation
     */
    SIMULATED((short) 2),

    /**
     * Production
     */
    PRODUCTION((short) 3),

    /**
     * Acceptance
     */
    ACCEPTANCE((short) 4),

    /**
     * Disaster Recovery
     */
    DISASTER_RECOVERY((short) 5),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TradSesMode[] BY_WIRE = new TradSesMode[256];

    static {
        for (TradSesMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradSesMode(short wire) {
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
    public static TradSesMode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
