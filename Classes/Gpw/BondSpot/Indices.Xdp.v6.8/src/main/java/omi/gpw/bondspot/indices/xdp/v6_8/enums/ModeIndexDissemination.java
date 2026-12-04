package omi.gpw.bondspot.indices.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Mode of index dissemination
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModeIndexDissemination {

    /**
     * Index Is Quoted In Determined Time Intervals
     */
    INDEX_IS_QUOTED_IN_DETERMINED_TIME_INTERVALS('C', "Index Is Quoted In Determined Time Intervals"),

    /**
     * Index Is Quoted On Determined Hours
     */
    INDEX_IS_QUOTED_ON_DETERMINED_HOURS('F', "Index Is Quoted On Determined Hours");

    private final char wire;

    private final String description;

    ModeIndexDissemination(char wire, String description) {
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
    public static Optional<ModeIndexDissemination> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(INDEX_IS_QUOTED_IN_DETERMINED_TIME_INTERVALS);
            case 'F' -> Optional.of(INDEX_IS_QUOTED_ON_DETERMINED_HOURS);
            default -> Optional.empty();
        };
    }
}
