package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * F: Farther month contract(Time spread) N: Nearby month contract(Time spread H: High Price Contract (Money Spread) L: Low Price Contract (Money Spread) C: Short-term contract(Intercommodity spread).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpreadTypeCode {

    /**
     * Farther month contract(Time spread)
     */
    FARTHER_MONTH_CONTRACT('F', "Farther month contract(Time spread)"),

    /**
     * Nearby month contract(Time spread)
     */
    NEARBY_MONTH_CONTRACT('N', "Nearby month contract(Time spread)"),

    /**
     * High Price Contract (Money Spread)
     */
    HIGH_PRICE_CONTRACT('H', "High Price Contract (Money Spread)"),

    /**
     * Low Price Contract (Money Spread)
     */
    LOW_PRICE_CONTRACT('L', "Low Price Contract (Money Spread)"),

    /**
     * Short-term contract(Intercommodity spread)
     */
    SHORT_TERM_CONTRACT('C', "Short-term contract(Intercommodity spread)");

    private final char wire;

    private final String description;

    SpreadTypeCode(char wire, String description) {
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
    public static Optional<SpreadTypeCode> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(FARTHER_MONTH_CONTRACT);
            case 'N' -> Optional.of(NEARBY_MONTH_CONTRACT);
            case 'H' -> Optional.of(HIGH_PRICE_CONTRACT);
            case 'L' -> Optional.of(LOW_PRICE_CONTRACT);
            case 'C' -> Optional.of(SHORT_TERM_CONTRACT);
            default -> Optional.empty();
        };
    }
}
