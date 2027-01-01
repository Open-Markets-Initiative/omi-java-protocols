package omi.flyweights.eurex.t7.edci.fbe.v14_1.enums;

/**
 * Defines the SelfMatchPreventionInstruction values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SelfMatchPreventionInstruction {

    /**
     * Reject cross on business unit level
     */
    CROSS_REJECTED_BU((short) 100),

    /**
     * Reject cross on market level
     */
    CROSS_REJECTED_MARKET((short) 101),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SelfMatchPreventionInstruction[] BY_WIRE = new SelfMatchPreventionInstruction[256];

    static {
        for (SelfMatchPreventionInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SelfMatchPreventionInstruction(short wire) {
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
    public static SelfMatchPreventionInstruction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
