package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: 360 Days, 2: 365 Days, 3: 366 Days
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BondOddLotDaysBaseInterestTypeCode {

    /**
     * 360 Days
     */
    DAYS_360('1', "360 Days"),

    /**
     * 365 Days
     */
    DAYS_365('2', "365 Days"),

    /**
     * 366 Days
     */
    DAYS_366('3', "366 Days");

    private final char wire;

    private final String description;

    BondOddLotDaysBaseInterestTypeCode(char wire, String description) {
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
    public static Optional<BondOddLotDaysBaseInterestTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(DAYS_360);
            case '2' -> Optional.of(DAYS_365);
            case '3' -> Optional.of(DAYS_366);
            default -> Optional.empty();
        };
    }
}
