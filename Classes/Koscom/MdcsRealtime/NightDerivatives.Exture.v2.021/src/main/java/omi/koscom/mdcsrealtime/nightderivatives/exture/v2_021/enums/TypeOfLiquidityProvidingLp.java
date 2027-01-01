package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 0: An issue which is not designated as a subject to the LP until the effective date. 1: An issues which is designated as a subject to the LP on the effective date 2: An issues which had been designate.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfLiquidityProvidingLp {

    /**
     * An issue which is not designated as a subject to the LP until the effective date.
     */
    NOT_DESIGNATED('0', "An issue which is not designated as a subject to the LP until the effective date."),

    /**
     * An issues which is designated as a subject to the LP on the effective date
     */
    DESIGNATED('1', "An issues which is designated as a subject to the LP on the effective date"),

    /**
     * An issues which had been designated as a subject to the LP in the past.
     */
    DESIGNATED_IN_THE_PAST('2', "An issues which had been designated as a subject to the LP in the past.");

    private final char wire;

    private final String description;

    TypeOfLiquidityProvidingLp(char wire, String description) {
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
    public static Optional<TypeOfLiquidityProvidingLp> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_DESIGNATED);
            case '1' -> Optional.of(DESIGNATED);
            case '2' -> Optional.of(DESIGNATED_IN_THE_PAST);
            default -> Optional.empty();
        };
    }
}
