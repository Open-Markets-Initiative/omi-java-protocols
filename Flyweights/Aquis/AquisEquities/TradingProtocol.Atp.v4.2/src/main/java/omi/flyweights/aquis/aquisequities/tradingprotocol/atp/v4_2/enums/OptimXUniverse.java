package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_2.enums;

/**
 * OptimX universe visibility
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptimXUniverse {

    /**
     * Off
     */
    OFF((short) 0),

    /**
     * Show to all OptimX Clients
     */
    SHOW_TO_ALL_OPTIM_X_CLIENTS((short) 1),

    /**
     * Show to current broker clients only
     */
    SHOW_TO_CURRENT_BROKER_CLIENTS_ONLY((short) 2);

    private static final OptimXUniverse[] BY_WIRE = new OptimXUniverse[256];

    static {
        for (OptimXUniverse value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OptimXUniverse(short wire) {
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
    public static OptimXUniverse get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
