package omi.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums;

import java.util.Optional;

/**
 * Criteria-Relation Code between Early Redemption Base Index 1 and Early Redemption Base Index 2 In case of multiple criteria, the constraint is Base Index 1 &lt; Base Index 2 ▦▦Code Values▦▦ 1:Single Crit.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EarlyRedemptionCriteriaCode {

    /**
     * Single Criterion More Than Base Index 1
     */
    SINGLE_CRITERION_MORE_THAN_BASE_INDEX_1('1', "Single Criterion More Than Base Index 1"),

    /**
     * Single Criterion Less Than Base Index 1
     */
    SINGLE_CRITERION_LESS_THAN_BASE_INDEX_1('2', "Single Criterion Less Than Base Index 1"),

    /**
     * Multiple Criteria Less Than Base Index 1 More Than Base Index 2
     */
    MULTIPLE_CRITERIA_LESS_THAN_BASE_INDEX_1_MORE_THAN_BASE_INDEX_2('3', "Multiple Criteria Less Than Base Index 1 More Than Base Index 2"),

    /**
     * Multiple Criteria More Than Base Index 1 Less Than Base Index 2
     */
    MULTIPLE_CRITERIA_MORE_THAN_BASE_INDEX_1_LESS_THAN_BASE_INDEX_2('4', "Multiple Criteria More Than Base Index 1 Less Than Base Index 2");

    private final char wire;

    private final String description;

    EarlyRedemptionCriteriaCode(char wire, String description) {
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
    public static Optional<EarlyRedemptionCriteriaCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(SINGLE_CRITERION_MORE_THAN_BASE_INDEX_1);
            case '2' -> Optional.of(SINGLE_CRITERION_LESS_THAN_BASE_INDEX_1);
            case '3' -> Optional.of(MULTIPLE_CRITERIA_LESS_THAN_BASE_INDEX_1_MORE_THAN_BASE_INDEX_2);
            case '4' -> Optional.of(MULTIPLE_CRITERIA_MORE_THAN_BASE_INDEX_1_LESS_THAN_BASE_INDEX_2);
            default -> Optional.empty();
        };
    }
}
