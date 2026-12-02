package omi.flyweights.nasdaq.psxequities.bbo.asciiitch.v1_1_2013_2.enums;

/**
 * Denotes the type of event for which the message is being generated.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Denotes that PSX BBO has started its daily transmission schedule.
     */
    START_OF_TRANSMISSIONS('O'),

    /**
     * This message indicates that PSX is open and ready to start accepting orders.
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
     * It indicates that PSX is now closed and will not accept any new orders today.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * Denotes that PSX BBO has completed its daily transmission schedule.
     */
    END_OF_TRANSMISSIONS('C'),

    /**
     * This message is sent to inform PSX market participants that the EMC is in effect. No trading is allowed during the EMC.
     */
    EMERGENCY_MARKET_CONDITION_HALT('A'),

    /**
     * This message is sent to inform PSX market participants that the EMC quotation only period is in effect.
     */
    EMERGENCY_MARKET_CONDITION_QUOTE_ONLY_PERIOD('R'),

    /**
     * This message is sent to inform PSX market participants that EMC is no longer in effect.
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
