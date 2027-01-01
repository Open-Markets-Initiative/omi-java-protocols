package omi.nseindia.nseix.recovery.tbt.v1_4.enums;

import java.util.Optional;

/**
 * '1' T Session, '2' T+1 Session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionIndc {

    /**
     * T Session
     */
    T_SESSION((short) 1, "T Session"),

    /**
     * T 1 Session
     */
    T1_SESSION((short) 2, "T 1 Session");

    private final short wire;

    private final String description;

    SessionIndc(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<SessionIndc> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(T_SESSION);
            case 2 -> Optional.of(T1_SESSION);
            default -> Optional.empty();
        };
    }
}
