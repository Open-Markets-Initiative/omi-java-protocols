package omi.euronext.optiq.marketdatagateway.sbe.v6_65.enums;

import java.util.Optional;

/**
 * expiryCycleType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExpiryCycleType {

    /**
     * Daily
     */
    DAILY((short) 1, "Daily"),

    /**
     * Weekly
     */
    WEEKLY((short) 2, "Weekly"),

    /**
     * Monthly
     */
    MONTHLY((short) 3, "Monthly"),

    /**
     * Quarterly
     */
    QUARTERLY((short) 4, "Quarterly"),

    /**
     * Half_Yearly
     */
    HALF_YEARLY((short) 5, "Half_Yearly"),

    /**
     * Yearly
     */
    YEARLY((short) 6, "Yearly"),

    /**
     * expiryCycleType
     */
    NO_VALUE((short) 255, "expiryCycleType");

    private final short wire;

    private final String description;

    ExpiryCycleType(short wire, String description) {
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
    public static Optional<ExpiryCycleType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(DAILY);
            case 2 -> Optional.of(WEEKLY);
            case 3 -> Optional.of(MONTHLY);
            case 4 -> Optional.of(QUARTERLY);
            case 5 -> Optional.of(HALF_YEARLY);
            case 6 -> Optional.of(YEARLY);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
