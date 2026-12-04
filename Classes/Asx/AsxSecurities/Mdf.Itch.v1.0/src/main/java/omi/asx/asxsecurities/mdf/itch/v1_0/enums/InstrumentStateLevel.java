package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Instrument state level
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentStateLevel {

    /**
     * Market
     */
    MARKET((short) 1, "Market"),

    /**
     * Instrument Type
     */
    INSTRUMENT_TYPE((short) 2, "Instrument Type"),

    /**
     * Instrument series
     */
    INSTRUMENT_SERIES((short) 4, "Instrument series"),

    /**
     * Underlying
     */
    UNDERLYING((short) 5, "Underlying");

    private final short wire;

    private final String description;

    InstrumentStateLevel(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<InstrumentStateLevel> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(MARKET);
            case 2 -> Optional.of(INSTRUMENT_TYPE);
            case 4 -> Optional.of(INSTRUMENT_SERIES);
            case 5 -> Optional.of(UNDERLYING);
            default -> Optional.empty();
        };
    }
}
