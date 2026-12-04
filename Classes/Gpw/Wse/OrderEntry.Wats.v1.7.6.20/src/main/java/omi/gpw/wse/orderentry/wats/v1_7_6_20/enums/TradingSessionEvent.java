package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Identifies an event related to the trading status of a trading session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionEvent {

    /**
     * Previous day restate start
     */
    PREVIOUS_DAY_RESTATE_START((short) 1, "Previous day restate start"),

    /**
     * Previous day restate end
     */
    PREVIOUS_DAY_RESTATE_END((short) 2, "Previous day restate end"),

    /**
     * Start of trading session MIC
     */
    START_OF_TRADING_SESSION_MIC((short) 3, "Start of trading session MIC"),

    /**
     * End of trading session MIC
     */
    END_OF_TRADING_SESSION_MIC((short) 4, "End of trading session MIC");

    private final short wire;

    private final String description;

    TradingSessionEvent(short wire, String description) {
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
    public static Optional<TradingSessionEvent> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PREVIOUS_DAY_RESTATE_START);
            case 2 -> Optional.of(PREVIOUS_DAY_RESTATE_END);
            case 3 -> Optional.of(START_OF_TRADING_SESSION_MIC);
            case 4 -> Optional.of(END_OF_TRADING_SESSION_MIC);
            default -> Optional.empty();
        };
    }
}
