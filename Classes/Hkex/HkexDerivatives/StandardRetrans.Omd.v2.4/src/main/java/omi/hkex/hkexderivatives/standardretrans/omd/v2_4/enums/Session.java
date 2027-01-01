package omi.hkex.hkexderivatives.standardretrans.omd.v2_4.enums;

import java.util.Optional;

/**
 * Session indicator used to distinguish between the T and T+1 sessions
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Session {

    /**
     * Statistics for T Session
     */
    STATISTICS_FOR_T_SESSION((short) 0, "Statistics for T Session"),

    /**
     * Statistics for T+1 Session
     */
    STATISTICS_FOR_T_PLUS_ONE_SESSION((short) 1, "Statistics for T+1 Session");

    private final short wire;

    private final String description;

    Session(short wire, String description) {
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
    public static Optional<Session> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(STATISTICS_FOR_T_SESSION);
            case 1 -> Optional.of(STATISTICS_FOR_T_PLUS_ONE_SESSION);
            default -> Optional.empty();
        };
    }
}
