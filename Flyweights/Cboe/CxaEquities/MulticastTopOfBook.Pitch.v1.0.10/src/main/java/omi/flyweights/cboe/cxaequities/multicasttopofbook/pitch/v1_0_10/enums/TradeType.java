package omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.enums;

/**
 * Trade type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Broker Preferred Trade
     */
    BROKER_PREFERRED_TRADE('B'),

    /**
     * Trade Resulting From Normal Matching Logic
     */
    TRADE_RESULTING_FROM_NORMAL_MATCHING_LOGIC('N'),

    /**
     * Opening Auction Trade Or Intraday Auction Trade
     */
    OPENING_AUCTION_TRADE_OR_INTRADAY_AUCTION_TRADE('O'),

    /**
     * Closing Auction Trade
     */
    CLOSING_AUCTION_TRADE('C'),

    /**
     * Halt Auction Re Opening
     */
    HALT_AUCTION_RE_OPENING('H'),

    /**
     * Off Exchange Trade Report
     */
    OFF_EXCHANGE_TRADE_REPORT(' ');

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
