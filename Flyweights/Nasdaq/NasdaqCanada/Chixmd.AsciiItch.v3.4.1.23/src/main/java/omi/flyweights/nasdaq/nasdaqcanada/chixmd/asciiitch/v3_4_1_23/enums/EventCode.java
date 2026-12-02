package omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.enums;

/**
 * System event code, see Event Code values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * First message of the day
     */
    START_OF_MESSAGES('O'),

    /**
     * Start of Nasdaq Canada Trading Session
     */
    START_OF_NASDAQ_CANADA_TRADING_SESSION('S'),

    /**
     * Start of Primary Market Trading Session
     */
    START_OF_PRIMARY_MARKET_TRADING_SESSION('Q'),

    /**
     * End of Primary Market Trading Session. Indicates that Pegged orders are no longer available for execution.
     */
    END_OF_PRIMARY_MARKET_TRADING_SESSION('M'),

    /**
     * End of System Hours. Nasdaq Canada is closed and not accepting orders. It is still possible to receive Broken Trade messages and Order Cancel Messages.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * End of Messages. Last message of the day.
     */
    END_OF_MESSAGES('C'),

    /**
     * Trading Halted due to Market-Wide Circuit Breaker
     */
    MARKET_WIDE_CIRCUIT_BREAKER_HALT('W'),

    /**
     * Trading Resumed following Market-Wide Circuit Breaker
     */
    MARKET_WIDE_CIRCUIT_BREAKER_RESUMPTION('R');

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
