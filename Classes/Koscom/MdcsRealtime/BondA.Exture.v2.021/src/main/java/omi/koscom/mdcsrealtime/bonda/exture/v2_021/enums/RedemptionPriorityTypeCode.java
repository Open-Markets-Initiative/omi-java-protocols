package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * Redemption Priority_Type Code 1:Senior(default) 2:Sub-Senior 3:Subordinated 4:Equity-like
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RedemptionPriorityTypeCode {

    /**
     * Senior(default)
     */
    SENIOR('1', "Senior(default)"),

    /**
     * Sub Senior
     */
    SUB_SENIOR('2', "Sub Senior"),

    /**
     * Subordinated
     */
    SUBORDINATED('3', "Subordinated"),

    /**
     * Equity Like
     */
    EQUITY_LIKE('4', "Equity Like"),

    /**
     * Redemption Priority Type Code null sentinel
     */
    NO_VALUE(' ', "Redemption Priority Type Code null sentinel");

    private final char wire;

    private final String description;

    RedemptionPriorityTypeCode(char wire, String description) {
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
    public static Optional<RedemptionPriorityTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(SENIOR);
            case '2' -> Optional.of(SUB_SENIOR);
            case '3' -> Optional.of(SUBORDINATED);
            case '4' -> Optional.of(EQUITY_LIKE);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
