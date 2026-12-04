package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_70.enums;

/**
 * Trading Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Trading
     */
    TRADING('T'),

    /**
     * Off Book Reporting
     */
    OFF_BOOK_REPORTING('R'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Suspension
     */
    SUSPENSION('S'),

    /**
     * No Reference Price
     */
    NO_REFERENCE_PRICE('N'),

    /**
     * Volatility Interruption
     */
    VOLATILITY_INTERRUPTION('V'),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('E'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Market Order Imbalance Extension
     */
    MARKET_ORDER_IMBALANCE_EXTENSION('M'),

    /**
     * Price Monitoring Extension
     */
    PRICE_MONITORING_EXTENSION('P'),

    /**
     * Cboe Closing Cross
     */
    CBOE_CLOSING_CROSS('U'),

    /**
     * Volatility Auction
     */
    VOLATILITY_AUCTION('I'),

    /**
     * Halt Auction
     */
    HALT_AUCTION('Y');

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
