package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Trend indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TrendIndicator {

    /**
     * No Change
     */
    NO_CHANGE('N', "No Change"),

    /**
     * Up
     */
    UP('U', "Up"),

    /**
     * Down
     */
    DOWN('D', "Down"),

    /**
     * Unset/No trend available
     */
    NO_TREND_AVAILABLE(' ', "Unset/No trend available");

    private final char wire;

    private final String description;

    TrendIndicator(char wire, String description) {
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
    public static Optional<TrendIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NO_CHANGE);
            case 'U' -> Optional.of(UP);
            case 'D' -> Optional.of(DOWN);
            case ' ' -> Optional.of(NO_TREND_AVAILABLE);
            default -> Optional.empty();
        };
    }
}
