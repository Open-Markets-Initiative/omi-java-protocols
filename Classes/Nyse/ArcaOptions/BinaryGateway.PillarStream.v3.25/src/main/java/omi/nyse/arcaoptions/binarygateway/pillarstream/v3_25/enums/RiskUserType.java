package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.enums;

import java.util.Optional;

/**
 * Type of firm that owns the risk control
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskUserType {

    /**
     * Entering firm owns the risk control
     */
    ENTERING_FIRM('E', "Entering firm owns the risk control"),

    /**
     * Clearing firm owns the risk control
     */
    CLEARING_FIRM('C', "Clearing firm owns the risk control"),

    /**
     * Options market maker firm owns the risk control
     */
    OPTIONS_MARKET_MAKER_FIRM('O', "Options market maker firm owns the risk control");

    private final char wire;

    private final String description;

    RiskUserType(char wire, String description) {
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
    public static Optional<RiskUserType> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(ENTERING_FIRM);
            case 'C' -> Optional.of(CLEARING_FIRM);
            case 'O' -> Optional.of(OPTIONS_MARKET_MAKER_FIRM);
            default -> Optional.empty();
        };
    }
}
