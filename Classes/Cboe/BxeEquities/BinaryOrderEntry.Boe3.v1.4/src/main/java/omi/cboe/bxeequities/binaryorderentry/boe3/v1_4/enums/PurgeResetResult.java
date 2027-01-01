package omi.cboe.bxeequities.binaryorderentry.boe3.v1_4.enums;

import java.util.Optional;

/**
 * Result of a Purge Reset request
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PurgeResetResult {

    /**
     * Sent to the matching units; it does not mean a lockout was in place
     */
    SENT('Y', "Sent to the matching units; it does not mean a lockout was in place"),

    /**
     * No release was requested (no F or S, or C without a RiskGroupID), an identical request within one second, or the order handler is not ready
     */
    NOT_SENT(' ', "No release was requested (no F or S, or C without a RiskGroupID), an identical request within one second, or the order handler is not ready"),

    /**
     * PurgeReset is empty
     */
    EMPTY_RESET('E', "PurgeReset is empty"),

    /**
     * Invalid ClearingFirm
     */
    INVALID_CLEARING_FIRM('c', "Invalid ClearingFirm"),

    /**
     * Missing or unknown Symbol
     */
    MISSING_OR_UNKNOWN_SYMBOL('U', "Missing or unknown Symbol"),

    /**
     * Invalid TargetMatchingUnit, or TargetMatchingUnit sent with S
     */
    INVALID_MATCHING_UNIT('M', "Invalid TargetMatchingUnit, or TargetMatchingUnit sent with S"),

    /**
     * ClearingFirm reset rate exceeded
     */
    CLEARING_FIRM_RESET_RATE_EXCEEDED('F', "ClearingFirm reset rate exceeded"),

    /**
     * Symbol reset rate exceeded
     */
    SYMBOL_RESET_RATE_EXCEEDED('S', "Symbol reset rate exceeded"),

    /**
     * RiskGroupID reset rate exceeded
     */
    RISK_GROUP_ID_RESET_RATE_EXCEEDED('C', "RiskGroupID reset rate exceeded"),

    /**
     * Data centre inactive
     */
    DATA_CENTRE_INACTIVE('I', "Data centre inactive"),

    /**
     * Rejected during replay
     */
    REJECTED_DURING_REPLAY('y', "Rejected during replay");

    private final char wire;

    private final String description;

    PurgeResetResult(char wire, String description) {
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
    public static Optional<PurgeResetResult> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(SENT);
            case ' ' -> Optional.of(NOT_SENT);
            case 'E' -> Optional.of(EMPTY_RESET);
            case 'c' -> Optional.of(INVALID_CLEARING_FIRM);
            case 'U' -> Optional.of(MISSING_OR_UNKNOWN_SYMBOL);
            case 'M' -> Optional.of(INVALID_MATCHING_UNIT);
            case 'F' -> Optional.of(CLEARING_FIRM_RESET_RATE_EXCEEDED);
            case 'S' -> Optional.of(SYMBOL_RESET_RATE_EXCEEDED);
            case 'C' -> Optional.of(RISK_GROUP_ID_RESET_RATE_EXCEEDED);
            case 'I' -> Optional.of(DATA_CENTRE_INACTIVE);
            case 'y' -> Optional.of(REJECTED_DURING_REPLAY);
            default -> Optional.empty();
        };
    }
}
