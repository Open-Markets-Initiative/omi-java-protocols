package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Day Count Convention
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DayCountConvention {

    /**
     * Blank
     */
    BLANK((short) 0, "Blank"),

    /**
     * ACTACT
     */
    ACTACT((short) 1, "ACTACT"),

    /**
     * ACTAFB
     */
    ACTAFB((short) 2, "ACTAFB"),

    /**
     * EU30360
     */
    EU_30360((short) 3, "EU30360"),

    /**
     * US30360
     */
    US_30360((short) 4, "US30360"),

    /**
     * ACT365
     */
    ACT_365((short) 5, "ACT365"),

    /**
     * ACT360
     */
    ACT_360((short) 6, "ACT360");

    private final short wire;

    private final String description;

    DayCountConvention(short wire, String description) {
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
    public static Optional<DayCountConvention> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(BLANK);
            case 1 -> Optional.of(ACTACT);
            case 2 -> Optional.of(ACTAFB);
            case 3 -> Optional.of(EU_30360);
            case 4 -> Optional.of(US_30360);
            case 5 -> Optional.of(ACT_365);
            case 6 -> Optional.of(ACT_360);
            default -> Optional.empty();
        };
    }
}
