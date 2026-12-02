package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Whether hidden limit orders are excluded
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutionInstruction {

    /**
     * Do Not Exclude Hidden Limit Orders
     */
    DO_NOT_EXCLUDE_HIDDEN_LIMIT_ORDERS((byte) 0),

    /**
     * Exclude Hidden Limit Orders
     */
    EXCLUDE_HIDDEN_LIMIT_ORDERS((byte) 1);

    private static final ExecutionInstruction[] BY_WIRE = new ExecutionInstruction[256];

    static {
        for (ExecutionInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ExecutionInstruction(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExecutionInstruction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
