package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

import java.util.Optional;

/**
 * Indicates the scope of self-match prevention
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SmpLevel {

    /**
     * Empty
     */
    EMPTY((short) 0, "Empty"),

    /**
     * Within A Member
     */
    WITHIN_A_MEMBER((short) 1, "Within A Member"),

    /**
     * Across Members
     */
    ACROSS_MEMBERS((short) 2, "Across Members");

    private final short wire;

    private final String description;

    SmpLevel(short wire, String description) {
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
    public static Optional<SmpLevel> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(EMPTY);
            case 1 -> Optional.of(WITHIN_A_MEMBER);
            case 2 -> Optional.of(ACROSS_MEMBERS);
            default -> Optional.empty();
        };
    }
}
