package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.enums;

/**
 * Lockout Instruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LockoutInstruction {

    /**
     * No Lockout
     */
    NO_LOCKOUT('N'),

    /**
     * Lockout Until Corresponding Reset Risk Received
     */
    LOCKOUT_UNTIL_CORRESPONDING_RESET_RISK_RECEIVED('L');

    private static final LockoutInstruction[] BY_WIRE = new LockoutInstruction[256];

    static {
        for (LockoutInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LockoutInstruction(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LockoutInstruction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
