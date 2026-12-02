package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * systemEvent
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemEvent {

    /**
     * StartOfMessages
     */
    START_OF_MESSAGES('O'),

    /**
     * StartOfSystemHours
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * StartOfRegularMarketHoursITCH
     */
    START_OF_REGULAR_MARKET_HOURS_ITCH('Q'),

    /**
     * StartOfRegularMarketHoursIEX
     */
    START_OF_REGULAR_MARKET_HOURS_IEX('R'),

    /**
     * EndOfRegularMarketHours
     */
    END_OF_REGULAR_MARKET_HOURS('M'),

    /**
     * EndOfSystemHours
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * EndOfMessages
     */
    END_OF_MESSAGES('C'),

    /**
     * Not set: no source has given a value.
     */
    UNSET('U');

    private static final SystemEvent[] BY_WIRE = new SystemEvent[256];

    static {
        for (SystemEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SystemEvent(char wire) {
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
    public static SystemEvent get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
