package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StripBondTypeCode {

    /**
     * General Bond
     */
    GENERAL_BOND('1', "General Bond"),

    /**
     * Separation Of Principal
     */
    SEPARATION_OF_PRINCIPAL('2', "Separation Of Principal"),

    /**
     * Separation Of Interest
     */
    SEPARATION_OF_INTEREST('3', "Separation Of Interest"),

    /**
     * Strip Bond Type Code null sentinel
     */
    NO_VALUE(' ', "Strip Bond Type Code null sentinel");

    private final char wire;

    private final String description;

    StripBondTypeCode(char wire, String description) {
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
    public static Optional<StripBondTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(GENERAL_BOND);
            case '2' -> Optional.of(SEPARATION_OF_PRINCIPAL);
            case '3' -> Optional.of(SEPARATION_OF_INTEREST);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
