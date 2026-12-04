package omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums;

import java.util.Optional;

/**
 * Indicates the level which a state applies
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum StateLevel {

    /**
     * Market
     */
    MARKET(1, "Market"),

    /**
     * Instrument Type
     */
    INSTRUMENT_TYPE(2, "Instrument Type"),

    /**
     * Instrument Class
     */
    INSTRUMENT_CLASS(3, "Instrument Class"),

    /**
     * Instrument Series
     */
    INSTRUMENT_SERIES(4, "Instrument Series"),

    /**
     * Underlying
     */
    UNDERLYING(5, "Underlying"),

    /**
     * End Of Business Day
     */
    END_OF_BUSINESS_DAY(99, "End Of Business Day");

    private final int wire;

    private final String description;

    StateLevel(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<StateLevel> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(MARKET);
            case 2 -> Optional.of(INSTRUMENT_TYPE);
            case 3 -> Optional.of(INSTRUMENT_CLASS);
            case 4 -> Optional.of(INSTRUMENT_SERIES);
            case 5 -> Optional.of(UNDERLYING);
            case 99 -> Optional.of(END_OF_BUSINESS_DAY);
            default -> Optional.empty();
        };
    }
}
