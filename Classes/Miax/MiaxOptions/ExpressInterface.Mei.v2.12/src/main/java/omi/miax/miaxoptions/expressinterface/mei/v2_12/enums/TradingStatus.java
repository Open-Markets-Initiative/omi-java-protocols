package omi.miax.miaxoptions.expressinterface.mei.v2_12.enums;

import java.util.Optional;

/**
 * Trading Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * MIAX has halted trading for this Product ID / Underlying Symbol
     */
    HALTED('H', "MIAX has halted trading for this Product ID / Underlying Symbol"),

    /**
     * MIAX has initiated Closing rotation for this Product ID / MIAX has closed trading for this Underlying Symbol
     */
    CLOSING('C', "MIAX has initiated Closing rotation for this Product ID / MIAX has closed trading for this Underlying Symbol"),

    /**
     * MIAX will resume trading (reopen) for this Product ID / Underlying Symbol
     */
    RESUME('R', "MIAX will resume trading (reopen) for this Product ID / Underlying Symbol"),

    /**
     * MIAX will open trading for this Underlying Symbol
     */
    OPEN('O', "MIAX will open trading for this Underlying Symbol");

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
            case 'C' -> Optional.of(CLOSING);
            case 'R' -> Optional.of(RESUME);
            case 'O' -> Optional.of(OPEN);
            default -> Optional.empty();
        };
    }
}
