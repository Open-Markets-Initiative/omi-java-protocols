package omi.moex.spectra.orderentry.twime.v9_12_0.enums;

import java.util.Optional;

/**
 * ComplianceID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplianceId {

    /**
     * NotAvailable
     */
    NOT_AVAILABLE(' ', "NotAvailable"),

    /**
     * Manual
     */
    MANUAL('M', "Manual"),

    /**
     * StopLoss
     */
    STOP_LOSS('S', "StopLoss"),

    /**
     * Algorithm
     */
    ALGORITHM('R', "Algorithm"),

    /**
     * Autofollow
     */
    AUTOFOLLOW('A', "Autofollow"),

    /**
     * MarginCall
     */
    MARGIN_CALL('D', "MarginCall");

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
            case ' ' -> Optional.of(NOT_AVAILABLE);
            case 'M' -> Optional.of(MANUAL);
            case 'S' -> Optional.of(STOP_LOSS);
            case 'R' -> Optional.of(ALGORITHM);
            case 'A' -> Optional.of(AUTOFOLLOW);
            case 'D' -> Optional.of(MARGIN_CALL);
            default -> Optional.empty();
        };
    }
}
