package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The system the trade came from
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeSource {

    /**
     * Trading Platform
     */
    TRADING_PLATFORM('T'),

    /**
     * Clearing System
     */
    CLEARING_SYSTEM('C');

    private static final TradeSource[] BY_WIRE = new TradeSource[256];

    static {
        for (TradeSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeSource(char wire) {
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
    public static TradeSource get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
