package omi.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

import java.util.Optional;

/**
 * Mass cancel scope
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelScope {

    /**
     * Cancel all open Simple Binary Orders (AR and Standard Binary DAY) and block all subsequent Simple and Complex Binary Orders (including immediate orders)
     */
    STANDARD_MASS_CANCEL('A', "Cancel all open Simple Binary Orders (AR and Standard Binary DAY) and block all subsequent Simple and Complex Binary Orders (including immediate orders)"),

    /**
     * Cancel all open Simple Binary Orders. All subsequent Simple Binary Orders will be blocked, however immediate orders (Standard and Complex Binary) will not be blocked
     */
    HYBRID_MASS_CANCEL('D', "Cancel all open Simple Binary Orders. All subsequent Simple Binary Orders will be blocked, however immediate orders (Standard and Complex Binary) will not be blocked"),

    /**
     * Selective Liquidity Auto Purge Slap
     */
    SELECTIVE_LIQUIDITY_AUTO_PURGE_SLAP('S', "Selective Liquidity Auto Purge Slap");

    private final char wire;

    private final String description;

    MassCancelScope(char wire, String description) {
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
    public static Optional<MassCancelScope> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(STANDARD_MASS_CANCEL);
            case 'D' -> Optional.of(HYBRID_MASS_CANCEL);
            case 'S' -> Optional.of(SELECTIVE_LIQUIDITY_AUTO_PURGE_SLAP);
            default -> Optional.empty();
        };
    }
}
