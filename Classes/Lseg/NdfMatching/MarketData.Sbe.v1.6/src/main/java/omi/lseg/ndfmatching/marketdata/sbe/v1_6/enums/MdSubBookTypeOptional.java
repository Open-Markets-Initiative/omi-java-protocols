package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * MDSubBookType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdSubBookTypeOptional {

    /**
     * MDSubBookType
     */
    NO_VALUE((short) 255, "MDSubBookType"),

    /**
     * Matching
     */
    MATCHING((short) 1, "Matching");

    private final short wire;

    private final String description;

    MdSubBookTypeOptional(short wire, String description) {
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
    public static Optional<MdSubBookTypeOptional> fromWire(short wire) {
        return switch (wire) {
            case 255 -> Optional.of(NO_VALUE);
            case 1 -> Optional.of(MATCHING);
            default -> Optional.empty();
        };
    }
}
