package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * The Execution Style
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptionStyle {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0, "Not Applicable"),

    /**
     * American
     */
    AMERICAN((short) 1, "American"),

    /**
     * European
     */
    EUROPEAN((short) 2, "European"),

    /**
     * Asian
     */
    ASIAN((short) 3, "Asian");

    private final short wire;

    private final String description;

    OptionStyle(short wire, String description) {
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
    public static Optional<OptionStyle> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(AMERICAN);
            case 2 -> Optional.of(EUROPEAN);
            case 3 -> Optional.of(ASIAN);
            default -> Optional.empty();
        };
    }
}
