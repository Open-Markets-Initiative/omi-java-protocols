package omi.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums;

import java.util.Optional;

/**
 * &lt;space&gt; = Ignored; exceeds 1 reset per second Y = Success F = Rejected; exceeds firm reset limit C = Rejected; exceeds Custom Group ID limit E = Rejected; empty ResetRisk field I = Rejected; Incorrect data center S = Rejected; exceeds product level reset limit U = Rejected; invalid RiskRoot c = Rejected; invalid EFID/ClearingFirm
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskResetResult {

    /**
     * Ignored; exceeds 1 reset per second
     */
    IGNORED(' ', "Ignored; exceeds 1 reset per second"),

    /**
     * Success
     */
    SUCCESS('Y', "Success"),

    /**
     * Rejected; exceeds firm reset limit
     */
    REJECTED_EXCEEDS_FIRM_RESET_LIMIT('F', "Rejected; exceeds firm reset limit"),

    /**
     * Rejected; exceeds Custom Group ID limit
     */
    REJECTED_EXCEEDS_CUSTOM_GROUP_ID_LIMIT('C', "Rejected; exceeds Custom Group ID limit"),

    /**
     * Rejected; empty ResetRisk field
     */
    REJECTED_EMPTY_RESETRISK_FIELD('E', "Rejected; empty ResetRisk field"),

    /**
     * Rejected; Incorrect data center
     */
    REJECTED_INCORRECT_DATA_CENTER('I', "Rejected; Incorrect data center"),

    /**
     * Rejected; exceeds product level reset limit
     */
    REJECTED_EXCEEDS_PRODUCT_LEVEL_RESET_LIMIT('S', "Rejected; exceeds product level reset limit"),

    /**
     * Rejected; invalid RiskRoot
     */
    REJECTED_INVALID_RISKROOT('U', "Rejected; invalid RiskRoot"),

    /**
     * Rejected; invalid EFID/ClearingFirm
     */
    REJECTED_INVALID_EFID_OR_CLEARINGFIRM('c', "Rejected; invalid EFID/ClearingFirm"),

    /**
     * Rejected; in replay
     */
    REJECTED_IN_REPLAY('y', "Rejected; in replay");

    private final char wire;

    private final String description;

    RiskResetResult(char wire, String description) {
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
    public static Optional<RiskResetResult> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(IGNORED);
            case 'Y' -> Optional.of(SUCCESS);
            case 'F' -> Optional.of(REJECTED_EXCEEDS_FIRM_RESET_LIMIT);
            case 'C' -> Optional.of(REJECTED_EXCEEDS_CUSTOM_GROUP_ID_LIMIT);
            case 'E' -> Optional.of(REJECTED_EMPTY_RESETRISK_FIELD);
            case 'I' -> Optional.of(REJECTED_INCORRECT_DATA_CENTER);
            case 'S' -> Optional.of(REJECTED_EXCEEDS_PRODUCT_LEVEL_RESET_LIMIT);
            case 'U' -> Optional.of(REJECTED_INVALID_RISKROOT);
            case 'c' -> Optional.of(REJECTED_INVALID_EFID_OR_CLEARINGFIRM);
            case 'y' -> Optional.of(REJECTED_IN_REPLAY);
            default -> Optional.empty();
        };
    }
}
