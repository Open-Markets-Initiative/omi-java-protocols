package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BondGuaranteedTypeCode {

    /**
     * Guaranteed
     */
    GUARANTEED('1', "Guaranteed"),

    /**
     * Partial Guaranteed
     */
    PARTIAL_GUARANTEED('2', "Partial Guaranteed"),

    /**
     * Collateral Backed
     */
    COLLATERAL_BACKED('3', "Collateral Backed"),

    /**
     * Non Guaranteed
     */
    NON_GUARANTEED('4', "Non Guaranteed"),

    /**
     * Government Guaranteed
     */
    GOVERNMENT_GUARANTEED('5', "Government Guaranteed"),

    /**
     * Covered Bond
     */
    COVERED_BOND('6', "Covered Bond"),

    /**
     * Bond Guaranteed Type Code null sentinel
     */
    NO_VALUE(' ', "Bond Guaranteed Type Code null sentinel");

    private final char wire;

    private final String description;

    BondGuaranteedTypeCode(char wire, String description) {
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
    public static Optional<BondGuaranteedTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(GUARANTEED);
            case '2' -> Optional.of(PARTIAL_GUARANTEED);
            case '3' -> Optional.of(COLLATERAL_BACKED);
            case '4' -> Optional.of(NON_GUARANTEED);
            case '5' -> Optional.of(GOVERNMENT_GUARANTEED);
            case '6' -> Optional.of(COVERED_BOND);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
