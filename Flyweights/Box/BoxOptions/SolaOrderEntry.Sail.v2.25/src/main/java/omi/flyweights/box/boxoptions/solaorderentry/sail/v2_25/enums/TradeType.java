package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * Identifies the origin of the trade A: Traded during a Guaranteed Auction B: Solicitation Auction C: Facilitation Auction F: Traded during Continuous Trading following FIFO algorithm M: Trade entered by Market Operations O: Traded during Opening
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Traded During A Guaranteed Auction
     */
    TRADED_DURING_A_GUARANTEED_AUCTION('A'),

    /**
     * Solicitation Auction
     */
    SOLICITATION_AUCTION('B'),

    /**
     * Facilitation Auction
     */
    FACILITATION_AUCTION('C'),

    /**
     * Traded During Continuous Trading Following Fifo Algorithm
     */
    TRADED_DURING_CONTINUOUS_TRADING_FOLLOWING_FIFO_ALGORITHM('F'),

    /**
     * Trade Entered By Market Operations
     */
    TRADE_ENTERED_BY_MARKET_OPERATIONS('M'),

    /**
     * Traded During Opening
     */
    TRADED_DURING_OPENING('O');

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeType(char wire) {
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
    public static TradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
