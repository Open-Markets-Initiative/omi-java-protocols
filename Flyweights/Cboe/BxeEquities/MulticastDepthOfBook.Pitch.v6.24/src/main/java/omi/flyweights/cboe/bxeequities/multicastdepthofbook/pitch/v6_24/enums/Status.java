package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums;

/**
 * T = Trading R = Off-Book Reporting C = Closed S = Suspension N = No Reference Price V = Volatility Interruption O = Opening Auction E = Closing Auction H = Halt M = Market Order Imbalance Extension P = Price Monitoring Extension
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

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
     * Halt
     */
    HALT('H'),

    /**
     * Market Order Imbalance Extension
     */
    MARKET_ORDER_IMBALANCE_EXTENSION('M'),

    /**
     * Price Monitoring Extension
     */
    PRICE_MONITORING_EXTENSION('P');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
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
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
