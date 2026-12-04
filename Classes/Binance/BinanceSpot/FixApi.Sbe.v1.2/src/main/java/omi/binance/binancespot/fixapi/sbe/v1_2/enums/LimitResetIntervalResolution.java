package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * LimitResetIntervalResolution
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitResetIntervalResolution {

    /**
     * Second
     */
    SECOND('s', "Second"),

    /**
     * Minute
     */
    MINUTE('m', "Minute"),

    /**
     * Hour
     */
    HOUR('h', "Hour"),

    /**
     * Day
     */
    DAY('d', "Day"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable"),

    /**
     * LimitResetIntervalResolution
     */
    NO_VALUE('0', "LimitResetIntervalResolution");

    private final char wire;

    private final String description;

    LimitResetIntervalResolution(char wire, String description) {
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
    public static Optional<LimitResetIntervalResolution> fromWire(char wire) {
        return switch (wire) {
            case 's' -> Optional.of(SECOND);
            case 'm' -> Optional.of(MINUTE);
            case 'h' -> Optional.of(HOUR);
            case 'd' -> Optional.of(DAY);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
