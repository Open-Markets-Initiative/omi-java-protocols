package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Execution type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecType {

    /**
     * New
     */
    NEW('0', "New"),

    /**
     * Cancel
     */
    CANCEL('4', "Cancel"),

    /**
     * Decrease
     */
    DECREASE('5', "Decrease"),

    /**
     * New And Execution Report
     */
    NEW_AND_EXECUTION_REPORT('6', "New And Execution Report"),

    /**
     * Execution Report
     */
    EXECUTION_REPORT('F', "Execution Report"),

    /**
     * Query
     */
    QUERY('I', "Query"),

    /**
     * Modify Price Replying To The Modifying Line
     */
    MODIFY_PRICE_REPLYING_TO_THE_MODIFYING_LINE('M', "Modify Price Replying To The Modifying Line"),

    /**
     * Modify Price Replying To The Original Line
     */
    MODIFY_PRICE_REPLYING_TO_THE_ORIGINAL_LINE('m', "Modify Price Replying To The Original Line");

    private final char wire;

    private final String description;

    ExecType(char wire, String description) {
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
    public static Optional<ExecType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NEW);
            case '4' -> Optional.of(CANCEL);
            case '5' -> Optional.of(DECREASE);
            case '6' -> Optional.of(NEW_AND_EXECUTION_REPORT);
            case 'F' -> Optional.of(EXECUTION_REPORT);
            case 'I' -> Optional.of(QUERY);
            case 'M' -> Optional.of(MODIFY_PRICE_REPLYING_TO_THE_MODIFYING_LINE);
            case 'm' -> Optional.of(MODIFY_PRICE_REPLYING_TO_THE_ORIGINAL_LINE);
            default -> Optional.empty();
        };
    }
}
