package omi.flyweights.eurex.t7.xti.fbe.v14_1.enums;

/**
 * Defines the ClearingInstruction values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingInstruction {

    /**
     * Bilateral netting only
     */
    BILATERAL_NETTING_ONLY((short) 2),

    /**
     * Self clearing
     */
    SELF_CLEARING((short) 13),

    /**
     * Broker Internalized Auction Volume Discovery
     */
    AVD_BROKER_INTERNALIZATION((short) 100),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ClearingInstruction[] BY_WIRE = new ClearingInstruction[256];

    static {
        for (ClearingInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClearingInstruction(short wire) {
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
    public static ClearingInstruction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
