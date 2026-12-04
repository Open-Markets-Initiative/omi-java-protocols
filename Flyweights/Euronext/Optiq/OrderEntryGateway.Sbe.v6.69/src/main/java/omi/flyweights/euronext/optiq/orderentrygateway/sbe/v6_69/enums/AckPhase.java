package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.enums;

/**
 * ackPhase
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckPhase {

    /**
     * Continuous_Trading_Phase
     */
    CONTINUOUS_TRADING_PHASE((short) 1),

    /**
     * Call_Phase
     */
    CALL_PHASE((short) 2),

    /**
     * Halt_Phase
     */
    HALT_PHASE((short) 3),

    /**
     * Closed_Phase
     */
    CLOSED_PHASE((short) 4),

    /**
     * Trading_At_Last_Phase
     */
    TRADING_AT_LAST_PHASE((short) 5),

    /**
     * Reserved
     */
    RESERVED((short) 6),

    /**
     * Suspended
     */
    SUSPENDED((short) 7),

    /**
     * Random_Uncrossing_Phase
     */
    RANDOM_UNCROSSING_PHASE((short) 8),

    /**
     * Uncrossing_Phase
     */
    UNCROSSING_PHASE((short) 9),

    /**
     * ackPhase
     */
    NO_VALUE((short) 255);

    private static final AckPhase[] BY_WIRE = new AckPhase[256];

    static {
        for (AckPhase value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AckPhase(short wire) {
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
    public static AckPhase get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
