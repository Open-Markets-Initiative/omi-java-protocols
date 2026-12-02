package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.enums;

/**
 * execPhase
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecPhase {

    /**
     * Continuous_Trading_Phase
     */
    CONTINUOUS_TRADING_PHASE((short) 1),

    /**
     * Uncrossing_Phase
     */
    UNCROSSING_PHASE((short) 2),

    /**
     * Trading_At_Last_Phase
     */
    TRADING_AT_LAST_PHASE((short) 3),

    /**
     * Continuous_Uncrossing_Phase
     */
    CONTINUOUS_UNCROSSING_PHASE((short) 4),

    /**
     * IPO
     */
    IPO((short) 5),

    /**
     * execPhase
     */
    NO_VALUE((short) 255);

    private static final ExecPhase[] BY_WIRE = new ExecPhase[256];

    static {
        for (ExecPhase value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecPhase(short wire) {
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
    public static ExecPhase get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
