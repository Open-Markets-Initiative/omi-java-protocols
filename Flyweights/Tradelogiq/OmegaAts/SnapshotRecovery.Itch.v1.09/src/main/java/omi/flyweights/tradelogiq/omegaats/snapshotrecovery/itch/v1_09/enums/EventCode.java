package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums;

/**
 * Start-Of-Messages opens the spin and End-Of-Messages closes it
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start-Of-Messages event, the first message of the spin
     */
    START_OF_MESSAGES('O'),

    /**
     * This message indicates that Tradelogiq is open and ready to start accepting orders.
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * This message is intended to indicate that Market Hours orders are available for execution.
     */
    START_OF_MARKET_HOURS('Q'),

    /**
     * This message is intended to indicate that Market Hours orders are no longer available for execution.
     */
    END_OF_MARKET_HOURS('M'),

    /**
     * It indicates that Tradelogiq is now closed and will not accept any new orders.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * End-Of-Messages event, after which the Reallocation Server disconnects
     */
    END_OF_MESSAGES('C'),

    /**
     * Trading Halted due to Market-Wide Circuit Breaker
     */
    TRADING_HALTED('B'),

    /**
     * Trading Resumed following Market-Wide Circuit Breaker
     */
    TRADING_RESUMED('R');

    private static final EventCode[] BY_WIRE = new EventCode[256];

    static {
        for (EventCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventCode(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EventCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
