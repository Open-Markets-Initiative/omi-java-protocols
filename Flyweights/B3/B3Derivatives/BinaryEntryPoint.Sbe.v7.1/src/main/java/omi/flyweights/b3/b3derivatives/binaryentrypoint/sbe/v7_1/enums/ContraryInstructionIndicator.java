package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums;

/**
 * contraryInstructionIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraryInstructionIndicator {

    /**
     * false, N, 0
     */
    FALSE_VALUE((short) 0),

    /**
     * true, Y, 1
     */
    TRUE_VALUE((short) 1);

    private static final ContraryInstructionIndicator[] BY_WIRE = new ContraryInstructionIndicator[256];

    static {
        for (ContraryInstructionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ContraryInstructionIndicator(short wire) {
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
    public static ContraryInstructionIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
