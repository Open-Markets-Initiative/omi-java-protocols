package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * ExDestination
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExDestination {

    /**
     * None
     */
    NONE((short) 101),

    /**
     * RMO
     */
    RMO((short) 102),

    /**
     * SEF
     */
    SEF((short) 103),

    /**
     * MTF
     */
    MTF((short) 104),

    /**
     * Local
     */
    LOCAL((short) 105);

    private static final ExDestination[] BY_WIRE = new ExDestination[256];

    static {
        for (ExDestination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExDestination(short wire) {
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
    public static ExDestination get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
