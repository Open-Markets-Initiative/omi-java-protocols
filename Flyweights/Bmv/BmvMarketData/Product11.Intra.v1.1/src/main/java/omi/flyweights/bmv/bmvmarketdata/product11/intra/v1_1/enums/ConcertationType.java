package omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.enums;

/**
 * See the table of Concertation Type Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ConcertationType {

    /**
     * Crossing Operation
     */
    CROSSING_OPERATION('C'),

    /**
     * Order Closing
     */
    ORDER_CLOSING('O'),

    /**
     * Operation At Closing Price
     */
    OPERATION_AT_CLOSING_PRICE('H'),

    /**
     * Operation After Closing
     */
    OPERATION_AFTER_CLOSING('D'),

    /**
     * Operation At Medium Price
     */
    OPERATION_AT_MEDIUM_PRICE('M'),

    /**
     * Operation At Average Price For The Day
     */
    OPERATION_AT_AVERAGE_PRICE_FOR_THE_DAY('P'),

    /**
     * Block Operations By Exception
     */
    BLOCK_OPERATIONS_BY_EXCEPTION('X'),

    /**
     * Vwap Operations By Exception
     */
    VWAP_OPERATIONS_BY_EXCEPTION('v'),

    /**
     * Twap Operations By Exception
     */
    TWAP_OPERATIONS_BY_EXCEPTION('w'),

    /**
     * Basket Trading
     */
    BASKET_TRADING('%'),

    /**
     * Otc Recent Operations
     */
    OTC_RECENT_OPERATIONS('x'),

    /**
     * Otc Agreed Operations
     */
    OTC_AGREED_OPERATIONS('y'),

    /**
     * Buy Auto Entry
     */
    BUY_AUTO_ENTRY('A'),

    /**
     * Sell Auto Entry
     */
    SELL_AUTO_ENTRY('B'),

    /**
     * Block Trade
     */
    BLOCK_TRADE('E'),

    /**
     * Leg Of Blocktrade For Chain Of Forwards
     */
    LEG_OF_BLOCKTRADE_FOR_CHAIN_OF_FORWARDS('F'),

    /**
     * Leg Of Chain Of Forwards
     */
    LEG_OF_CHAIN_OF_FORWARDS('G'),

    /**
     * Leg Of Crossing Of Foreign Currency Strategy
     */
    LEG_OF_CROSSING_OF_FOREIGN_CURRENCY_STRATEGY('J'),

    /**
     * Sell Leg Auto Entry Of Foreign Currency Strategy
     */
    SELL_LEG_AUTO_ENTRY_OF_FOREIGN_CURRENCY_STRATEGY('K'),

    /**
     * Buy Leg Auto Entry Of Foreign Currency Strategy
     */
    BUY_LEG_AUTO_ENTRY_OF_FOREIGN_CURRENCY_STRATEGY('L'),

    /**
     * Leg Of Foreign Currency Strategy
     */
    LEG_OF_FOREIGN_CURRENCY_STRATEGY('N'),

    /**
     * Leg Of Foreign Currency Strategy
     */
    LEG_OF_ROUND_OF_FOREIGN_CURRENCY_STRATEGY('Q'),

    /**
     * Leg Of Crossing Of Chain Of Forwards
     */
    LEG_OF_CROSSING_OF_CHAIN_OF_FORWARDS('R'),

    /**
     * Sell Leg Auto Entry Of Chain Of Forwards
     */
    SELL_LEG_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS('S'),

    /**
     * Buy Leg Auto Entry Of Chain Of Forwards
     */
    BUY_LEG_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS('T'),

    /**
     * Leg Of Auction Of Chain Of Forwards
     */
    LEG_OF_AUCTION_OF_CHAIN_OF_FORWARDS('U'),

    /**
     * Leg Of Round Of Chain Of Forwards
     */
    LEG_OF_ROUND_OF_CHAIN_OF_FORWARDS('V'),

    /**
     * Chains Of Forwards
     */
    CHAINS_OF_FORWARDS('W'),

    /**
     * Leg Of Rollover Crossing
     */
    LEG_OF_ROLLOVER_CROSSING('Y'),

    /**
     * Sell Leg Auto Entry Of Rollover
     */
    SELL_LEG_AUTO_ENTRY_OF_ROLLOVER('Z'),

    /**
     * Buy Leg Auto Entry Of Rollover
     */
    BUY_LEG_AUTO_ENTRY_OF_ROLLOVER('a'),

    /**
     * Leg Of Round Of Rollover
     */
    LEG_OF_ROUND_OF_ROLLOVER('b'),

    /**
     * Depth Of Round Of Chain Of Forwards
     */
    DEPTH_OF_ROUND_OF_CHAIN_OF_FORWARDS('c'),

    /**
     * Trading Of Chain Of Forwards
     */
    AUCTION_OF_CHAIN_OF_FORWARDS('d'),

    /**
     * Depth Of Round
     */
    DEPTH_OF_ROUND('e'),

    /**
     * Round Of Chain Of Forwards
     */
    ROUND_OF_CHAIN_OF_FORWARDS('f'),

    /**
     * Rollover Sentra
     */
    ROLLOVER_SENTRA('g'),

    /**
     * Type Round
     */
    TYPE_ROUND('h'),

    /**
     * Auctions
     */
    AUCTIONS('i'),

    /**
     * Leg Of Block Trade Of Rollover
     */
    LEG_OF_BLOCK_TRADE_OF_ROLLOVER('j'),

    /**
     * Leg Of Block Trade Of Foreign Currency Strategy
     */
    LEG_OF_BLOCK_TRADE_OF_FOREIGN_CURRENCY_STRATEGY('k'),

    /**
     * Block Trade Of Foreign Currency Strategy
     */
    BLOCK_TRADE_OF_FOREIGN_CURRENCY_STRATEGY('l'),

    /**
     * Block Trade Of Chain Of Forwards
     */
    BLOCK_TRADE_OF_CHAIN_OF_FORWARDS('m'),

    /**
     * Blocktrade Of Rollover
     */
    BLOCKTRADE_OF_ROLLOVER('n'),

    /**
     * Crossing Of Chain Of Forwards
     */
    CROSSING_OF_CHAIN_OF_FORWARDS('o'),

    /**
     * Sell Auto Entry Of Chain Of Forwards
     */
    SELL_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS('p'),

    /**
     * Buy Auto Entry Of Chain Of Forwards
     */
    BUY_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS('q'),

    /**
     * Swap Block Trade
     */
    SWAP_BLOCK_TRADE('r'),

    /**
     * Swap Block Trade With Continuous Coupon
     */
    SWAP_BLOCK_TRADE_WITH_CONTINUOUS_COUPON('s'),

    /**
     * Block Trade Of Unwind
     */
    BLOCK_TRADE_OF_UNWIND('t'),

    /**
     * Block Trade Of Substitution
     */
    BLOCK_TRADE_OF_SUBSTITUTION('u'),

    /**
     * Voice Over
     */
    VOICE_OVER('z'),

    /**
     * Firm Order
     */
    FIRM_ORDER('#'),

    /**
     * Ipo Cross
     */
    IPO_CROSS('I'),

    /**
     * Unintentional Self Cross
     */
    UNINTENTIONAL_SELF_CROSS('+'),

    /**
     * Without Concertation
     */
    WITHOUT_CONCERTATION('&'),

    /**
     * Inav To Closing Price Trading
     */
    INAV_TO_CLOSING_PRICE_TRADING('('),

    /**
     * Inav After Closing
     */
    INAV_AFTER_CLOSING(')');

    private static final ConcertationType[] BY_WIRE = new ConcertationType[256];

    static {
        for (ConcertationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ConcertationType(char wire) {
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
    public static ConcertationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
