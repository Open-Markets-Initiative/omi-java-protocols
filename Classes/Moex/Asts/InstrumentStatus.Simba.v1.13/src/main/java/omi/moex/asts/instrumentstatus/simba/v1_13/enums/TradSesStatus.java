package omi.moex.asts.instrumentstatus.simba.v1_13.enums;

import java.util.Optional;

/**
 * TradSesStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradSesStatus {

    /**
     * Connection to trading system established
     */
    CONNECTED((short) 100, "Connection to trading system established"),

    /**
     * Connection to trading system lost
     */
    DISCONNECTED((short) 101, "Connection to trading system lost"),

    /**
     * Connection to trading system restored. Trading system dont restarted.
     */
    RESTORED((short) 102, "Connection to trading system restored. Trading system dont restarted."),

    /**
     * Connection to trading system restored. Trading system restarted.
     */
    RECONNECTED((short) 103, "Connection to trading system restored. Trading system restarted."),

    /**
     * Start main trading session
     */
    START_MAIN((short) 105, "Start main trading session"),

    /**
     * Stop main trading session
     */
    STOP_MAIN((short) 106, "Stop main trading session"),

    /**
     * Start additional trading session
     */
    START_ADDITIONAL((short) 107, "Start additional trading session"),

    /**
     * Stop additional trading session
     */
    STOP_ADDITIONAL((short) 108, "Stop additional trading session"),

    /**
     * End of trading day
     */
    CLOSED((short) 109, "End of trading day"),

    /**
     * Other event
     */
    OTHER((short) 110, "Other event"),

    /**
     * Start morning trading session
     */
    START_MORNING((short) 111, "Start morning trading session"),

    /**
     * Stop morning trading session
     */
    STOP_MORNING((short) 112, "Stop morning trading session");

    private final short wire;

    private final String description;

    TradSesStatus(short wire, String description) {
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
    public static Optional<TradSesStatus> fromWire(short wire) {
        return switch (wire) {
            case 100 -> Optional.of(CONNECTED);
            case 101 -> Optional.of(DISCONNECTED);
            case 102 -> Optional.of(RESTORED);
            case 103 -> Optional.of(RECONNECTED);
            case 105 -> Optional.of(START_MAIN);
            case 106 -> Optional.of(STOP_MAIN);
            case 107 -> Optional.of(START_ADDITIONAL);
            case 108 -> Optional.of(STOP_ADDITIONAL);
            case 109 -> Optional.of(CLOSED);
            case 110 -> Optional.of(OTHER);
            case 111 -> Optional.of(START_MORNING);
            case 112 -> Optional.of(STOP_MORNING);
            default -> Optional.empty();
        };
    }
}
