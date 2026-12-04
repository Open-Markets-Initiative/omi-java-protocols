package omi.hkex.hkexderivatives.fulltickrefresh.omd.v2_0.enums;

import java.util.Optional;

/**
 * Indicates the level which a state applies to
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StateLevel {

    /**
     * Exchange
     */
    EXCHANGE('E', "Exchange"),

    /**
     * Market
     */
    MARKET('M', "Market"),

    /**
     * Instrument Type
     */
    INSTRUMENT_TYPE('T', "Instrument Type"),

    /**
     * Combo Type
     */
    COMBO_TYPE('t', "Combo Type"),

    /**
     * Instrument Class
     */
    INSTRUMENT_CLASS('C', "Instrument Class"),

    /**
     * Combo Class
     */
    COMBO_CLASS('c', "Combo Class");

    private final char wire;

    private final String description;

    StateLevel(char wire, String description) {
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
    public static Optional<StateLevel> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(EXCHANGE);
            case 'M' -> Optional.of(MARKET);
            case 'T' -> Optional.of(INSTRUMENT_TYPE);
            case 't' -> Optional.of(COMBO_TYPE);
            case 'C' -> Optional.of(INSTRUMENT_CLASS);
            case 'c' -> Optional.of(COMBO_CLASS);
            default -> Optional.empty();
        };
    }
}
