package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums;

/**
 * selfTradePreventionInstruction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SelfTradePreventionInstruction {

    /**
     * CANCEL_AGGRESSOR_ORDER
     */
    CANCEL_AGGRESSOR_ORDER((short) 1),

    /**
     * CANCEL_RESTING_ORDER
     */
    CANCEL_RESTING_ORDER((short) 2),

    /**
     * CANCEL_BOTH_ORDERS
     */
    CANCEL_BOTH_ORDERS((short) 3),

    /**
     * selfTradePreventionInstruction
     */
    NO_VALUE((short) 0);

    private static final SelfTradePreventionInstruction[] BY_WIRE = new SelfTradePreventionInstruction[256];

    static {
        for (SelfTradePreventionInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SelfTradePreventionInstruction(short wire) {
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
    public static SelfTradePreventionInstruction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
