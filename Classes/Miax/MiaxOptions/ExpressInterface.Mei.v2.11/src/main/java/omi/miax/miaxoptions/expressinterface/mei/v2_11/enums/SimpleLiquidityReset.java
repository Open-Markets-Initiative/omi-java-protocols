package omi.miax.miaxoptions.expressinterface.mei.v2_11.enums;

import java.util.Optional;

/**
 * Request to reset simple liquidities protection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleLiquidityReset {

    /**
     * Standard Hybrid Mass Cancel Reset
     */
    STANDARD_HYBRID_MASS_CANCEL_RESET('Y', "Standard Hybrid Mass Cancel Reset"),

    /**
     * No
     */
    NO('N', "No"),

    /**
     * SLAP reset. When used, Complex Liquidity Reset must be N.
     */
    SLAP_RESET('S', "SLAP reset. When used, Complex Liquidity Reset must be N.");

    private final char wire;

    private final String description;

    SimpleLiquidityReset(char wire, String description) {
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
    public static Optional<SimpleLiquidityReset> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(STANDARD_HYBRID_MASS_CANCEL_RESET);
            case 'N' -> Optional.of(NO);
            case 'S' -> Optional.of(SLAP_RESET);
            default -> Optional.empty();
        };
    }
}
