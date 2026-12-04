package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums;

/**
 * Syntax Violation Flag (Y/N)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SyntaxViolation {

    /**
     * Syntax Violation— Port Will Disconnect
     */
    SYNTAX_VIOLATION__PORT_WILL_DISCONNECT('Y'),

    /**
     * No Syntax Violation
     */
    NO_SYNTAX_VIOLATION('N');

    private static final SyntaxViolation[] BY_WIRE = new SyntaxViolation[256];

    static {
        for (SyntaxViolation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SyntaxViolation(char wire) {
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
    public static SyntaxViolation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
