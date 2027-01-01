package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * R: Price Ratio Y: Yield Ratio T: Tick.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BidAskSpreadUnitCode {

    /**
     * Price Ratio
     */
    PRICE_RATIO('R', "Price Ratio"),

    /**
     * Yield Ratio
     */
    YIELD_RATIO('Y', "Yield Ratio"),

    /**
     * Tick
     */
    TICK('T', "Tick"),

    /**
     * Absolute Value (Bond)
     */
    ABSOLUTE_VALUE('A', "Absolute Value (Bond)");

    private final char wire;

    private final String description;

    BidAskSpreadUnitCode(char wire, String description) {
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
    public static Optional<BidAskSpreadUnitCode> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(PRICE_RATIO);
            case 'Y' -> Optional.of(YIELD_RATIO);
            case 'T' -> Optional.of(TICK);
            case 'A' -> Optional.of(ABSOLUTE_VALUE);
            default -> Optional.empty();
        };
    }
}
