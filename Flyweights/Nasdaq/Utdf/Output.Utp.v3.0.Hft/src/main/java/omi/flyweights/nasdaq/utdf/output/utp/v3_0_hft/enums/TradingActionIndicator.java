package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums;

/**
 * Trading Action Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingActionIndicator {

    /**
     * Trading Halt In Effect
     */
    TRADING_HALT_IN_EFFECT('H'),

    /**
     * Regular Trading In Effect
     */
    REGULAR_TRADING_IN_EFFECT(' ');

    private static final TradingActionIndicator[] BY_WIRE = new TradingActionIndicator[256];

    static {
        for (TradingActionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingActionIndicator(char wire) {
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
    public static TradingActionIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
