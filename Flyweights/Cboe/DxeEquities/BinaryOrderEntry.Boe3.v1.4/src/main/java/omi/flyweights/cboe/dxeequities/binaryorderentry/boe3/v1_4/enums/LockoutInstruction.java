package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.enums;

/**
 * 3rd character: Lockout Instruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LockoutInstruction {

    /**
     * No lockout (default)
     */
    NO_LOCKOUT('N'),

    /**
     * Lockout until corresponding Purge Reset message received
     */
    LOCKOUT('L');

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
