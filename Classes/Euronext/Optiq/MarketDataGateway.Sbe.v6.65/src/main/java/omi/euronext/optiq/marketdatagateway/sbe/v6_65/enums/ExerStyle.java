package omi.euronext.optiq.marketdatagateway.sbe.v6_65.enums;

import java.util.Optional;

/**
 * exerStyle
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExerStyle {

    /**
     * European
     */
    EUROPEAN((short) 0, "European"),

    /**
     * American
     */
    AMERICAN((short) 1, "American"),

    /**
     * Asian
     */
    ASIAN((short) 2, "Asian"),

    /**
     * Bermudan
     */
    BERMUDAN((short) 3, "Bermudan"),

    /**
     * Other
     */
    OTHER((short) 4, "Other"),

    /**
     * Periodic
     */
    PERIODIC((short) 5, "Periodic"),

    /**
     * exerStyle
     */
    NO_VALUE((short) 255, "exerStyle");

    private final short wire;

    private final String description;

    ExerStyle(short wire, String description) {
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
    public static Optional<ExerStyle> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(EUROPEAN);
            case 1 -> Optional.of(AMERICAN);
            case 2 -> Optional.of(ASIAN);
            case 3 -> Optional.of(BERMUDAN);
            case 4 -> Optional.of(OTHER);
            case 5 -> Optional.of(PERIODIC);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
