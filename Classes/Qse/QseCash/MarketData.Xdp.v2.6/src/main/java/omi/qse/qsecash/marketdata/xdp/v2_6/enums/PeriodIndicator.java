package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Indicates for which day the characteristics of the instrument will be effective
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PeriodIndicator {

    /**
     * Morning Effective For The Current Day
     */
    MORNING_EFFECTIVE_FOR_THE_CURRENT_DAY('M', "Morning Effective For The Current Day"),

    /**
     * Evening Effective For The Next Trading Day
     */
    EVENING_EFFECTIVE_FOR_THE_NEXT_TRADING_DAY('E', "Evening Effective For The Next Trading Day");

    private final char wire;

    private final String description;

    PeriodIndicator(char wire, String description) {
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
    public static Optional<PeriodIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'M' -> Optional.of(MORNING_EFFECTIVE_FOR_THE_CURRENT_DAY);
            case 'E' -> Optional.of(EVENING_EFFECTIVE_FOR_THE_NEXT_TRADING_DAY);
            default -> Optional.empty();
        };
    }
}
