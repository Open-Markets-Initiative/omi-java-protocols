package omi.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

import java.util.Optional;

/**
 * 1st character: PID Filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PidFilter {

    /**
     * No filtering by PID is performed
     */
    NO_FILTERING_BY_PID('A', "No filtering by PID is performed"),

    /**
     * All orders that were sent under the PID specified in TradingParticipantID will be cancelled
     */
    SPECIFIED_TRADING_PARTICIPANT_ID('F', "All orders that were sent under the PID specified in TradingParticipantID will be cancelled");

    private final char wire;

    private final String description;

    PidFilter(char wire, String description) {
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
    public static Optional<PidFilter> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(NO_FILTERING_BY_PID);
            case 'F' -> Optional.of(SPECIFIED_TRADING_PARTICIPANT_ID);
            default -> Optional.empty();
        };
    }
}
