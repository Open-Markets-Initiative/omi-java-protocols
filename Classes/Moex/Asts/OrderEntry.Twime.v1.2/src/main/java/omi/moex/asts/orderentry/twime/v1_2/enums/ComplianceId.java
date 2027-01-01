package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * ComplianceID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplianceId {

    /**
     * ComplianceID
     */
    NO_VALUE(' ', "ComplianceID"),

    /**
     * because of auto-following algorithm
     */
    AUTO_FOLLOWING_ALGORITHM('A', "because of auto-following algorithm"),

    /**
     * by algorithmic code
     */
    ALGORITHMIC_CODE('R', "by algorithmic code"),

    /**
     * Stop Loss/Take Profit
     */
    STOP_LOSS_TAKE_PROFIT('S', "Stop Loss/Take Profit"),

    /**
     * Position closing due to not executed Margin Call
     */
    POSITION_CLOSING_MARGIN_CALL('D', "Position closing due to not executed Margin Call"),

    /**
     * manual entry
     */
    MANUAL_ENTRY('M', "manual entry");

    private final char wire;

    private final String description;

    ComplianceId(char wire, String description) {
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
    public static Optional<ComplianceId> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NO_VALUE);
            case 'A' -> Optional.of(AUTO_FOLLOWING_ALGORITHM);
            case 'R' -> Optional.of(ALGORITHMIC_CODE);
            case 'S' -> Optional.of(STOP_LOSS_TAKE_PROFIT);
            case 'D' -> Optional.of(POSITION_CLOSING_MARGIN_CALL);
            case 'M' -> Optional.of(MANUAL_ENTRY);
            default -> Optional.empty();
        };
    }
}
