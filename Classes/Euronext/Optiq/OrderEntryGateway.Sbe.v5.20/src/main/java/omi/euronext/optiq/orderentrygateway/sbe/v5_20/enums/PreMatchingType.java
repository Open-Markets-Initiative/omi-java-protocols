package omi.euronext.optiq.orderentrygateway.sbe.v5_20.enums;

import java.util.Optional;

/**
 * preMatchingType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PreMatchingType {

    /**
     * Not_prematched
     */
    NOT_PREMATCHED((short) 1, "Not_prematched"),

    /**
     * Prematched_for_the_next_fixing
     */
    PREMATCHED_FOR_THE_NEXT_FIXING((short) 2, "Prematched_for_the_next_fixing"),

    /**
     * Prematched_for_the_second_next_fixing
     */
    PREMATCHED_FOR_THE_SECOND_NEXT_FIXING((short) 3, "Prematched_for_the_second_next_fixing"),

    /**
     * Prematched_for_the_third_next_fixing
     */
    PREMATCHED_FOR_THE_THIRD_NEXT_FIXING((short) 4, "Prematched_for_the_third_next_fixing"),

    /**
     * Prematched_for_the_fourth_next_fixing
     */
    PREMATCHED_FOR_THE_FOURTH_NEXT_FIXING((short) 5, "Prematched_for_the_fourth_next_fixing"),

    /**
     * Prematched_for_the_fifth_next_fixing
     */
    PREMATCHED_FOR_THE_FIFTH_NEXT_FIXING((short) 6, "Prematched_for_the_fifth_next_fixing"),

    /**
     * preMatchingType
     */
    NO_VALUE((short) 255, "preMatchingType");

    private final short wire;

    private final String description;

    PreMatchingType(short wire, String description) {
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
    public static Optional<PreMatchingType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NOT_PREMATCHED);
            case 2 -> Optional.of(PREMATCHED_FOR_THE_NEXT_FIXING);
            case 3 -> Optional.of(PREMATCHED_FOR_THE_SECOND_NEXT_FIXING);
            case 4 -> Optional.of(PREMATCHED_FOR_THE_THIRD_NEXT_FIXING);
            case 5 -> Optional.of(PREMATCHED_FOR_THE_FOURTH_NEXT_FIXING);
            case 6 -> Optional.of(PREMATCHED_FOR_THE_FIFTH_NEXT_FIXING);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
