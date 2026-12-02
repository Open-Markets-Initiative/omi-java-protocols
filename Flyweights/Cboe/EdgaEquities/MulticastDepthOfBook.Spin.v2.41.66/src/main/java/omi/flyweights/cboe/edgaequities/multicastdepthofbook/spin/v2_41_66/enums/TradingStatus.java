package omi.flyweights.cboe.edgaequities.multicastdepthofbook.spin.v2_41_66.enums;

/**
 * A = Accepting Orders for Queuing (Equities only), H = Halted, Q = Quote-Only, S = Exchange Specific Suspension, T = Trading.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Accepting Orders For Queuing Equities Only
     */
    ACCEPTING_ORDERS_FOR_QUEUING_EQUITIES_ONLY('A'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Quote Only
     */
    QUOTE_ONLY('Q'),

    /**
     * Exchange Specific Suspension
     */
    EXCHANGE_SPECIFIC_SUSPENSION('S'),

    /**
     * Trading
     */
    TRADING('T');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
