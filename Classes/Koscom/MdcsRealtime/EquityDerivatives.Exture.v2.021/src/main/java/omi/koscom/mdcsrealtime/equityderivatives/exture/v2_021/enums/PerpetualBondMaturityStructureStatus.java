package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Perpetual Bond_Maturity Structure Status Y: Applicable N: Not Applicable.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PerpetualBondMaturityStructureStatus {

    /**
     * Applicable
     */
    APPLICABLE('Y', "Applicable"),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N', "Not Applicable");

    private final char wire;

    private final String description;

    PerpetualBondMaturityStructureStatus(char wire, String description) {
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
    public static Optional<PerpetualBondMaturityStructureStatus> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(APPLICABLE);
            case 'N' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
