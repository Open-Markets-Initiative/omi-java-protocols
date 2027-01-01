package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums;

/**
 * Criteria-Relation Code between Early Redemption Base Index 1 and Early Redemption Base Index 2 In case of multiple criteria, the constraint is Base Index 1 &lt; Base Index 2 ▦▦Code Values▦▦ 1:Single Crit.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EarlyRedemptionCriteriaCode {

    /**
     * Single Criterion More Than Base Index 1
     */
    SINGLE_CRITERION_MORE_THAN_BASE_INDEX_1('1'),

    /**
     * Single Criterion Less Than Base Index 1
     */
    SINGLE_CRITERION_LESS_THAN_BASE_INDEX_1('2'),

    /**
     * Multiple Criteria Less Than Base Index 1 More Than Base Index 2
     */
    MULTIPLE_CRITERIA_LESS_THAN_BASE_INDEX_1_MORE_THAN_BASE_INDEX_2('3'),

    /**
     * Multiple Criteria More Than Base Index 1 Less Than Base Index 2
     */
    MULTIPLE_CRITERIA_MORE_THAN_BASE_INDEX_1_LESS_THAN_BASE_INDEX_2('4');

    private static final EarlyRedemptionCriteriaCode[] BY_WIRE = new EarlyRedemptionCriteriaCode[256];

    static {
        for (EarlyRedemptionCriteriaCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EarlyRedemptionCriteriaCode(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EarlyRedemptionCriteriaCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
