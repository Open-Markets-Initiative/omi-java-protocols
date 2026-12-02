package omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_1.enums;

/**
 * Execution Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutionReasonCode {

    /**
     * Execution Reason
     */
    DEFAULT((short) 0),

    /**
     * Execution Reason
     */
    FILLED((short) 3),

    /**
     * Execution Reason
     */
    PARTIAL_FILL_DID_NOT_LOSE_POSITION((short) 7);

    private static final ExecutionReasonCode[] BY_WIRE = new ExecutionReasonCode[256];

    static {
        for (ExecutionReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecutionReasonCode(short wire) {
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
    public static ExecutionReasonCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
