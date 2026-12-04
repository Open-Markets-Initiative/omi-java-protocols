package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Free Trading Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FreeTradingCondition {

    /**
     * Regular
     */
    REGULAR('1', "Regular"),

    /**
     * Abbo Uncrossed
     */
    ABBO_UNCROSSED('2', "Abbo Uncrossed"),

    /**
     * ‘ ‘ (space) = Not applicable
     */
    NOT_APPLICABLE(' ', "\u2018 \u2018 (space) = Not applicable"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    FreeTradingCondition(char wire, String description) {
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
    public static Optional<FreeTradingCondition> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(REGULAR);
            case '2' -> Optional.of(ABBO_UNCROSSED);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
