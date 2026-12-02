package omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.enums;

/**
 * Effective 11/02/26. Always 0 for BYX/EDGA.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastTradeDayIndicator {

    /**
     * Last Trade Time Follows Time Reference Milliseconds Since Todays Midnight
     */
    LAST_TRADE_TIME_FOLLOWS_TIME_REFERENCE_MILLISECONDS_SINCE_TODAYS_MIDNIGHT('0'),

    /**
     * Last Trade Time Is Milliseconds Since Yesterdays Midnight
     */
    LAST_TRADE_TIME_IS_MILLISECONDS_SINCE_YESTERDAYS_MIDNIGHT('1');

    private static final LastTradeDayIndicator[] BY_WIRE = new LastTradeDayIndicator[256];

    static {
        for (LastTradeDayIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LastTradeDayIndicator(char wire) {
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
    public static LastTradeDayIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
