package omi.nasdaq.utp.input.utp.v4_0_c.enums;

import java.util.Optional;

/**
 * Syntax Violation Flag (Y/N)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SyntaxViolation {

    /**
     * Syntax Violation— Port Will Disconnect
     */
    SYNTAX_VIOLATION__PORT_WILL_DISCONNECT('Y', "Syntax Violation\u2014 Port Will Disconnect"),

    /**
     * No Syntax Violation
     */
    NO_SYNTAX_VIOLATION('N', "No Syntax Violation");

    private final char wire;

    private final String description;

    SyntaxViolation(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<SyntaxViolation> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(SYNTAX_VIOLATION__PORT_WILL_DISCONNECT);
            case 'N' -> Optional.of(NO_SYNTAX_VIOLATION);
            default -> Optional.empty();
        };
    }
}
