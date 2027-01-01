package omi.flyweights.eurex.t7.edci.fbe.v14_1.enums;

/**
 * Defines the CrossMatchInstruction values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CrossMatchInstruction {

    /**
     * Cancel incoming order
     */
    CANCEL_AGGRESSIVE((short) 1),

    /**
     * Cancel resting order
     */
    CANCEL_PASSIVE((short) 2),

    /**
     * Reduce/Cancel both incoming and resting order
     */
    CANCEL_AGGRESSIVE_AND_PASSIVE((short) 3),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final CrossMatchInstruction[] BY_WIRE = new CrossMatchInstruction[256];

    static {
        for (CrossMatchInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CrossMatchInstruction(short wire) {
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
    public static CrossMatchInstruction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
