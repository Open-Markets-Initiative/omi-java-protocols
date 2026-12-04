package omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.enums;

import java.util.Optional;

/**
 * Reason code for the jump.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReasonCode {

    /**
     * Do not resend.
     */
    DO_NOT_RESEND((short) 1, "Do not resend."),

    /**
     * No longer available.
     */
    NO_LONGER_AVAILABLE((short) 2, "No longer available."),

    /**
     * Disaster.
     */
    DISASTER((short) 3, "Disaster.");

    private final short wire;

    private final String description;

    ReasonCode(short wire, String description) {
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
    public static Optional<ReasonCode> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(DO_NOT_RESEND);
            case 2 -> Optional.of(NO_LONGER_AVAILABLE);
            case 3 -> Optional.of(DISASTER);
            default -> Optional.empty();
        };
    }
}
