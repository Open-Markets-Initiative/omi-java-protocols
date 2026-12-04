package omi.hkex.hkexderivatives.standardretrans.omd.v2_3.enums;

import java.util.Optional;

/**
 * Indicate whether Volatility Control Mechanism (VCM) is applicable
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum VcmFlag {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0, "Not Applicable"),

    /**
     * Applicable
     */
    APPLICABLE((short) 1, "Applicable");

    private final short wire;

    private final String description;

    VcmFlag(short wire, String description) {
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
    public static Optional<VcmFlag> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(APPLICABLE);
            default -> Optional.empty();
        };
    }
}
