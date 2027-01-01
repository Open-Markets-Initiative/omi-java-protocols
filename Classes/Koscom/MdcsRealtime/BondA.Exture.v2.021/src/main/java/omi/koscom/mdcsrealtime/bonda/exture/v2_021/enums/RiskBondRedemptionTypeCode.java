package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Maturity, 2: Partially Redeemed, 3: Perpetual Bond
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskBondRedemptionTypeCode {

    /**
     * Maturity
     */
    MATURITY('1', "Maturity"),

    /**
     * Partially Redeemed
     */
    PARTIALLY_REDEEMED('2', "Partially Redeemed"),

    /**
     * Perpetual Bond
     */
    PERPETUAL_BOND('3', "Perpetual Bond");

    private final char wire;

    private final String description;

    RiskBondRedemptionTypeCode(char wire, String description) {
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
    public static Optional<RiskBondRedemptionTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(MATURITY);
            case '2' -> Optional.of(PARTIALLY_REDEEMED);
            case '3' -> Optional.of(PERPETUAL_BOND);
            default -> Optional.empty();
        };
    }
}
