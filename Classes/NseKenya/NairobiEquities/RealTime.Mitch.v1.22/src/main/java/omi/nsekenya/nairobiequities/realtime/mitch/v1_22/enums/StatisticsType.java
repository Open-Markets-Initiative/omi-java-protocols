package omi.nsekenya.nairobiequities.realtime.mitch.v1_22.enums;

import java.util.Optional;

/**
 * Level the statistics relate to.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatisticsType {

    /**
     * Market
     */
    MARKET((short) 0, "Market"),

    /**
     * Sector
     */
    SECTOR((short) 1, "Sector"),

    /**
     * Instrument Type
     */
    INSTRUMENT_TYPE((short) 2, "Instrument Type");

    private final short wire;

    private final String description;

    StatisticsType(short wire, String description) {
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
    public static Optional<StatisticsType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(MARKET);
            case 1 -> Optional.of(SECTOR);
            case 2 -> Optional.of(INSTRUMENT_TYPE);
            default -> Optional.empty();
        };
    }
}
