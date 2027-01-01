package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * TradeThruTime
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeThruTime {

    /**
     * Order to the closing auction
     */
    CLOSING_AUCTION('C'),

    /**
     * Order with activation time
     */
    ACTIVATION_TIME('T'),

    /**
     * TradeThruTime
     */
    NO_VALUE('0');

    private static final TradeThruTime[] BY_WIRE = new TradeThruTime[256];

    static {
        for (TradeThruTime value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeThruTime(char wire) {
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
    public static TradeThruTime get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
