package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums;

/**
 * Current trading state for symbol (see Trading Action).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Normal Trading
     */
    NORMAL_TRADING('N'),

    /**
     * Suspend Trading
     */
    SUSPEND_TRADING('V'),

    /**
     * Halt
     */
    HALT('H'),

    /**
     * Delayed Open
     */
    DELAYED_OPEN('D'),

    /**
     * Closing Delayed
     */
    CLOSING_DELAYED('E');

    private static final TradingState[] BY_WIRE = new TradingState[256];

    static {
        for (TradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingState(char wire) {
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
    public static TradingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
