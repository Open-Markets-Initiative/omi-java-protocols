package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_35.enums;

/**
 * phaseId
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PhaseId {

    /**
     * Inaccessible
     */
    INACCESSIBLE((short) 1),

    /**
     * Closed
     */
    CLOSED((short) 2),

    /**
     * Call
     */
    CALL((short) 3),

    /**
     * Uncrossing
     */
    UNCROSSING((short) 4),

    /**
     * Continuous
     */
    CONTINUOUS((short) 5),

    /**
     * Continuous_Uncrossing
     */
    CONTINUOUS_UNCROSSING((short) 7);

    private static final PhaseId[] BY_WIRE = new PhaseId[256];

    static {
        for (PhaseId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PhaseId(short wire) {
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
    public static PhaseId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
