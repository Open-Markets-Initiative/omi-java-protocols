package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: General REITs 2: CRV REITs.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReiTsTypeCode {

    /**
     * General Rei Ts
     */
    GENERAL_REI_TS('1', "General Rei Ts"),

    /**
     * Crv Rei Ts
     */
    CRV_REI_TS('2', "Crv Rei Ts");

    private final char wire;

    private final String description;

    ReiTsTypeCode(char wire, String description) {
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
    public static Optional<ReiTsTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(GENERAL_REI_TS);
            case '2' -> Optional.of(CRV_REI_TS);
            default -> Optional.empty();
        };
    }
}
