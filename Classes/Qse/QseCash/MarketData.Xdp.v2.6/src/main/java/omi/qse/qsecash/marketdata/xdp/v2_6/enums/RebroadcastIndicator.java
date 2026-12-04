package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * On occasion the 542 message carrying the closing level of the previous day is rebroadcast at the beginning of the trading day
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RebroadcastIndicator {

    /**
     * Current Day
     */
    CURRENT_DAY('0', "Current Day"),

    /**
     * Previous Day
     */
    PREVIOUS_DAY('1', "Previous Day");

    private final char wire;

    private final String description;

    RebroadcastIndicator(char wire, String description) {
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
    public static Optional<RebroadcastIndicator> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(CURRENT_DAY);
            case '1' -> Optional.of(PREVIOUS_DAY);
            default -> Optional.empty();
        };
    }
}
