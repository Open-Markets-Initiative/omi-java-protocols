package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * MarketSegmentID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketSegmentId {

    /**
     * Regular
     */
    REGULAR((short) 101, "Regular"),

    /**
     * Small
     */
    SMALL((short) 102, "Small");

    private final short wire;

    private final String description;

    MarketSegmentId(short wire, String description) {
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
    public static Optional<MarketSegmentId> fromWire(short wire) {
        return switch (wire) {
            case 101 -> Optional.of(REGULAR);
            case 102 -> Optional.of(SMALL);
            default -> Optional.empty();
        };
    }
}
