package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.enums;

/**
 * See System Event Codes below.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Outside of time stamp messages, the start of day message is the first message sent in any trading day.
     */
    START_OF_MESSAGES('O'),

    /**
     * This message indicates that NASDAQ is open and ready to start accepting orders.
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
     * It indicates that NASDAQ is now closed and will not accept any new orders today. It is still possible to receive Broken Trade messages and Order Delete messages after the End of Day.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * This is always the last message sent in any trading day.
     */
    END_OF_MESSAGES('C'),

    /**
     * This message is sent to inform NASDAQ market participants that the EMC is in effect. No trading is allowed during the EMC.
     */
    EMERGENCY_MARKET_CONDITION_HALT('A'),

    /**
     * This message is sent to inform NASDAQ market participants that the EMC quotation only period is in effect.
     */
    EMERGENCY_MARKET_CONDITION_QUOTE_ONLY_PERIOD('R'),

    /**
     * This message is sent to inform NASDAQ market participants that EMC is no longer in effect.
     */
    EMERGENCY_MARKET_CONDITION_RESUMPTION('B');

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
