package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Confirmation of achieving the intended action. If the action (e.g., Buy Only state) has already been achieved before the command, the result will be positive
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CommandResult {

    /**
     * Success
     */
    SUCCESS((short) 1),

    /**
     * Failure
     */
    FAILURE((short) 2);

    private static final CommandResult[] BY_WIRE = new CommandResult[256];

    static {
        for (CommandResult value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CommandResult(short wire) {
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
    public static CommandResult get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
