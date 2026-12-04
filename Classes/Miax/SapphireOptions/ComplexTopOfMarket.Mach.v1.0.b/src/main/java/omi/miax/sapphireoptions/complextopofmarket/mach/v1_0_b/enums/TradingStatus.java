package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums;

import java.util.Optional;

/**
 * Trading Status value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Sapphire has halted trading for this Underlying Symbol
     */
    HALTED('H', "Sapphire has halted trading for this Underlying Symbol"),

    /**
     * Sapphire will resume trading (reopen) for this Underlying Symbol
     */
    RESUMED('R', "Sapphire will resume trading (reopen) for this Underlying Symbol"),

    /**
     * Sapphire will open trading for this Underlying Symbol
     */
    OPENED('O', "Sapphire will open trading for this Underlying Symbol"),

    /**
     * Sapphire has closed trading for this Underlying Symbol
     */
    CLOSED('C', "Sapphire has closed trading for this Underlying Symbol");

    private final char wire;

    private final String description;

    TradingStatus(char wire, String description) {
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
    public static Optional<TradingStatus> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(HALTED);
            case 'R' -> Optional.of(RESUMED);
            case 'O' -> Optional.of(OPENED);
            case 'C' -> Optional.of(CLOSED);
            default -> Optional.empty();
        };
    }
}
