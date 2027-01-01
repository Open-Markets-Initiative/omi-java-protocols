package omi.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums;

import java.util.Optional;

/**
 * One lockout to release; codes may be combined, in any order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LockoutReset {

    /**
     * ClearingFirm lockout
     */
    CLEARING_FIRM('F', "ClearingFirm lockout"),

    /**
     * Symbol lockout
     */
    SYMBOL('S', "Symbol lockout"),

    /**
     * RiskGroupID lockout
     */
    RISK_GROUP_ID('C', "RiskGroupID lockout");

    private final char wire;

    private final String description;

    LockoutReset(char wire, String description) {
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
    public static Optional<LockoutReset> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(CLEARING_FIRM);
            case 'S' -> Optional.of(SYMBOL);
            case 'C' -> Optional.of(RISK_GROUP_ID);
            default -> Optional.empty();
        };
    }
}
