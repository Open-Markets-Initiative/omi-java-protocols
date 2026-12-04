package omi.bmv.bmvmarketdata.product18.intra.v1_1.enums;

import java.util.Optional;

/**
 * See the table of Settlement Type Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Settlement {

    /**
     * Same Day
     */
    SAME_DAY('M', "Same Day"),

    /**
     * 24 hours
     */
    TWENTY_FOUR_HOURS('2', "24 hours"),

    /**
     * 48 hours
     */
    FORTY_EIGHT_HOURS('4', "48 hours"),

    /**
     * 72 hours
     */
    SEVENTY_TWO_HOURS('7', "72 hours"),

    /**
     * 96 hours
     */
    NINETY_SIX_HOURS('9', "96 hours"),

    /**
     * 120 hours
     */
    ONE_HUNDRED_TWENTY_HOURS('1', "120 hours");

    private final char wire;

    private final String description;

    Settlement(char wire, String description) {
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
    public static Optional<Settlement> fromWire(char wire) {
        return switch (wire) {
            case 'M' -> Optional.of(SAME_DAY);
            case '2' -> Optional.of(TWENTY_FOUR_HOURS);
            case '4' -> Optional.of(FORTY_EIGHT_HOURS);
            case '7' -> Optional.of(SEVENTY_TWO_HOURS);
            case '9' -> Optional.of(NINETY_SIX_HOURS);
            case '1' -> Optional.of(ONE_HUNDRED_TWENTY_HOURS);
            default -> Optional.empty();
        };
    }
}
