package omi.gpw.bondspot.indices.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Index Level Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexLevelCode {

    /**
     * First Value Of The Index At The Session
     */
    FIRST_VALUE_OF_THE_INDEX_AT_THE_SESSION('1', "First Value Of The Index At The Session"),

    /**
     * Current Index
     */
    CURRENT_INDEX('2', "Current Index"),

    /**
     * Theoretical Value Of The Index Before Its Opening
     */
    THEORETICAL_VALUE_OF_THE_INDEX_BEFORE_ITS_OPENING('3', "Theoretical Value Of The Index Before Its Opening"),

    /**
     * Closing Index From Previous Session Reference Index
     */
    CLOSING_INDEX_FROM_PREVIOUS_SESSION_REFERENCE_INDEX('5', "Closing Index From Previous Session Reference Index"),

    /**
     * Theoretical Opening Index Before Opening The Session
     */
    THEORETICAL_OPENING_INDEX_BEFORE_OPENING_THE_SESSION('8', "Theoretical Opening Index Before Opening The Session"),

    /**
     * Index Without Opening
     */
    INDEX_WITHOUT_OPENING('9', "Index Without Opening"),

    /**
     * Preliminary Opening Index
     */
    PRELIMINARY_OPENING_INDEX('A', "Preliminary Opening Index"),

    /**
     * Synthetic Opening Index 100%
     */
    SYNTHETIC_OPENING_INDEX_100('B', "Synthetic Opening Index 100%"),

    /**
     * Final Opening Index
     */
    FINAL_OPENING_INDEX('C', "Final Opening Index"),

    /**
     * Average Weighted Index
     */
    AVERAGE_WEIGHTED_INDEX('R', "Average Weighted Index"),

    /**
     * Cancellation Of The Current Values Of The Index
     */
    CANCELLATION_OF_THE_CURRENT_VALUES_OF_THE_INDEX('X', "Cancellation Of The Current Values Of The Index"),

    /**
     * Recalculated Current Values Of The Index
     */
    RECALCULATED_CURRENT_VALUES_OF_THE_INDEX('Y', "Recalculated Current Values Of The Index");

    private final char wire;

    private final String description;

    IndexLevelCode(char wire, String description) {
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
    public static Optional<IndexLevelCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(FIRST_VALUE_OF_THE_INDEX_AT_THE_SESSION);
            case '2' -> Optional.of(CURRENT_INDEX);
            case '3' -> Optional.of(THEORETICAL_VALUE_OF_THE_INDEX_BEFORE_ITS_OPENING);
            case '5' -> Optional.of(CLOSING_INDEX_FROM_PREVIOUS_SESSION_REFERENCE_INDEX);
            case '8' -> Optional.of(THEORETICAL_OPENING_INDEX_BEFORE_OPENING_THE_SESSION);
            case '9' -> Optional.of(INDEX_WITHOUT_OPENING);
            case 'A' -> Optional.of(PRELIMINARY_OPENING_INDEX);
            case 'B' -> Optional.of(SYNTHETIC_OPENING_INDEX_100);
            case 'C' -> Optional.of(FINAL_OPENING_INDEX);
            case 'R' -> Optional.of(AVERAGE_WEIGHTED_INDEX);
            case 'X' -> Optional.of(CANCELLATION_OF_THE_CURRENT_VALUES_OF_THE_INDEX);
            case 'Y' -> Optional.of(RECALCULATED_CURRENT_VALUES_OF_THE_INDEX);
            default -> Optional.empty();
        };
    }
}
