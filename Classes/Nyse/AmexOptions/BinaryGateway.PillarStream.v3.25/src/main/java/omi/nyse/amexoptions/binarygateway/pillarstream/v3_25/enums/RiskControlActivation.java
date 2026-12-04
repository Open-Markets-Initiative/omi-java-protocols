package omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums;

import java.util.Optional;

/**
 * Indicates whether the risk control is enabled or disabled
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControlActivation {

    /**
     * Risk control turned off
     */
    OFF((short) 0, "Risk control turned off"),

    /**
     * Risk control turned on
     */
    ON((short) 1, "Risk control turned on");

    private final short wire;

    private final String description;

    RiskControlActivation(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<RiskControlActivation> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(OFF);
            case 1 -> Optional.of(ON);
            default -> Optional.empty();
        };
    }
}
