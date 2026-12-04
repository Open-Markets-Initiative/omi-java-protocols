package omi.bmv.bmvmarketdata.product11.intra.v1_1.enums;

import java.util.Optional;

/**
 * See the table of Concertation Type Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ConcertationType {

    /**
     * Crossing Operation
     */
    CROSSING_OPERATION('C', "Crossing Operation"),

    /**
     * Order Closing
     */
    ORDER_CLOSING('O', "Order Closing"),

    /**
     * Operation At Closing Price
     */
    OPERATION_AT_CLOSING_PRICE('H', "Operation At Closing Price"),

    /**
     * Operation After Closing
     */
    OPERATION_AFTER_CLOSING('D', "Operation After Closing"),

    /**
     * Operation At Medium Price
     */
    OPERATION_AT_MEDIUM_PRICE('M', "Operation At Medium Price"),

    /**
     * Operation At Average Price For The Day
     */
    OPERATION_AT_AVERAGE_PRICE_FOR_THE_DAY('P', "Operation At Average Price For The Day"),

    /**
     * Block Operations By Exception
     */
    BLOCK_OPERATIONS_BY_EXCEPTION('X', "Block Operations By Exception"),

    /**
     * Vwap Operations By Exception
     */
    VWAP_OPERATIONS_BY_EXCEPTION('v', "Vwap Operations By Exception"),

    /**
     * Twap Operations By Exception
     */
    TWAP_OPERATIONS_BY_EXCEPTION('w', "Twap Operations By Exception"),

    /**
     * Basket Trading
     */
    BASKET_TRADING('%', "Basket Trading"),

    /**
     * Otc Recent Operations
     */
    OTC_RECENT_OPERATIONS('x', "Otc Recent Operations"),

    /**
     * Otc Agreed Operations
     */
    OTC_AGREED_OPERATIONS('y', "Otc Agreed Operations"),

    /**
     * Buy Auto Entry
     */
    BUY_AUTO_ENTRY('A', "Buy Auto Entry"),

    /**
     * Sell Auto Entry
     */
    SELL_AUTO_ENTRY('B', "Sell Auto Entry"),

    /**
     * Block Trade
     */
    BLOCK_TRADE('E', "Block Trade"),

    /**
     * Leg Of Blocktrade For Chain Of Forwards
     */
    LEG_OF_BLOCKTRADE_FOR_CHAIN_OF_FORWARDS('F', "Leg Of Blocktrade For Chain Of Forwards"),

    /**
     * Leg Of Chain Of Forwards
     */
    LEG_OF_CHAIN_OF_FORWARDS('G', "Leg Of Chain Of Forwards"),

    /**
     * Leg Of Crossing Of Foreign Currency Strategy
     */
    LEG_OF_CROSSING_OF_FOREIGN_CURRENCY_STRATEGY('J', "Leg Of Crossing Of Foreign Currency Strategy"),

    /**
     * Sell Leg Auto Entry Of Foreign Currency Strategy
     */
    SELL_LEG_AUTO_ENTRY_OF_FOREIGN_CURRENCY_STRATEGY('K', "Sell Leg Auto Entry Of Foreign Currency Strategy"),

    /**
     * Buy Leg Auto Entry Of Foreign Currency Strategy
     */
    BUY_LEG_AUTO_ENTRY_OF_FOREIGN_CURRENCY_STRATEGY('L', "Buy Leg Auto Entry Of Foreign Currency Strategy"),

    /**
     * Leg Of Foreign Currency Strategy
     */
    LEG_OF_FOREIGN_CURRENCY_STRATEGY('N', "Leg Of Foreign Currency Strategy"),

    /**
     * Leg Of Foreign Currency Strategy
     */
    LEG_OF_ROUND_OF_FOREIGN_CURRENCY_STRATEGY('Q', "Leg Of Foreign Currency Strategy"),

    /**
     * Leg Of Crossing Of Chain Of Forwards
     */
    LEG_OF_CROSSING_OF_CHAIN_OF_FORWARDS('R', "Leg Of Crossing Of Chain Of Forwards"),

    /**
     * Sell Leg Auto Entry Of Chain Of Forwards
     */
    SELL_LEG_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS('S', "Sell Leg Auto Entry Of Chain Of Forwards"),

    /**
     * Buy Leg Auto Entry Of Chain Of Forwards
     */
    BUY_LEG_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS('T', "Buy Leg Auto Entry Of Chain Of Forwards"),

    /**
     * Leg Of Auction Of Chain Of Forwards
     */
    LEG_OF_AUCTION_OF_CHAIN_OF_FORWARDS('U', "Leg Of Auction Of Chain Of Forwards"),

    /**
     * Leg Of Round Of Chain Of Forwards
     */
    LEG_OF_ROUND_OF_CHAIN_OF_FORWARDS('V', "Leg Of Round Of Chain Of Forwards"),

    /**
     * Chains Of Forwards
     */
    CHAINS_OF_FORWARDS('W', "Chains Of Forwards"),

    /**
     * Leg Of Rollover Crossing
     */
    LEG_OF_ROLLOVER_CROSSING('Y', "Leg Of Rollover Crossing"),

    /**
     * Sell Leg Auto Entry Of Rollover
     */
    SELL_LEG_AUTO_ENTRY_OF_ROLLOVER('Z', "Sell Leg Auto Entry Of Rollover"),

    /**
     * Buy Leg Auto Entry Of Rollover
     */
    BUY_LEG_AUTO_ENTRY_OF_ROLLOVER('a', "Buy Leg Auto Entry Of Rollover"),

    /**
     * Leg Of Round Of Rollover
     */
    LEG_OF_ROUND_OF_ROLLOVER('b', "Leg Of Round Of Rollover"),

    /**
     * Depth Of Round Of Chain Of Forwards
     */
    DEPTH_OF_ROUND_OF_CHAIN_OF_FORWARDS('c', "Depth Of Round Of Chain Of Forwards"),

    /**
     * Trading Of Chain Of Forwards
     */
    AUCTION_OF_CHAIN_OF_FORWARDS('d', "Trading Of Chain Of Forwards"),

    /**
     * Depth Of Round
     */
    DEPTH_OF_ROUND('e', "Depth Of Round"),

    /**
     * Round Of Chain Of Forwards
     */
    ROUND_OF_CHAIN_OF_FORWARDS('f', "Round Of Chain Of Forwards"),

    /**
     * Rollover Sentra
     */
    ROLLOVER_SENTRA('g', "Rollover Sentra"),

    /**
     * Type Round
     */
    TYPE_ROUND('h', "Type Round"),

    /**
     * Auctions
     */
    AUCTIONS('i', "Auctions"),

    /**
     * Leg Of Block Trade Of Rollover
     */
    LEG_OF_BLOCK_TRADE_OF_ROLLOVER('j', "Leg Of Block Trade Of Rollover"),

    /**
     * Leg Of Block Trade Of Foreign Currency Strategy
     */
    LEG_OF_BLOCK_TRADE_OF_FOREIGN_CURRENCY_STRATEGY('k', "Leg Of Block Trade Of Foreign Currency Strategy"),

    /**
     * Block Trade Of Foreign Currency Strategy
     */
    BLOCK_TRADE_OF_FOREIGN_CURRENCY_STRATEGY('l', "Block Trade Of Foreign Currency Strategy"),

    /**
     * Block Trade Of Chain Of Forwards
     */
    BLOCK_TRADE_OF_CHAIN_OF_FORWARDS('m', "Block Trade Of Chain Of Forwards"),

    /**
     * Blocktrade Of Rollover
     */
    BLOCKTRADE_OF_ROLLOVER('n', "Blocktrade Of Rollover"),

    /**
     * Crossing Of Chain Of Forwards
     */
    CROSSING_OF_CHAIN_OF_FORWARDS('o', "Crossing Of Chain Of Forwards"),

    /**
     * Sell Auto Entry Of Chain Of Forwards
     */
    SELL_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS('p', "Sell Auto Entry Of Chain Of Forwards"),

    /**
     * Buy Auto Entry Of Chain Of Forwards
     */
    BUY_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS('q', "Buy Auto Entry Of Chain Of Forwards"),

    /**
     * Swap Block Trade
     */
    SWAP_BLOCK_TRADE('r', "Swap Block Trade"),

    /**
     * Swap Block Trade With Continuous Coupon
     */
    SWAP_BLOCK_TRADE_WITH_CONTINUOUS_COUPON('s', "Swap Block Trade With Continuous Coupon"),

    /**
     * Block Trade Of Unwind
     */
    BLOCK_TRADE_OF_UNWIND('t', "Block Trade Of Unwind"),

    /**
     * Block Trade Of Substitution
     */
    BLOCK_TRADE_OF_SUBSTITUTION('u', "Block Trade Of Substitution"),

    /**
     * Voice Over
     */
    VOICE_OVER('z', "Voice Over"),

    /**
     * Firm Order
     */
    FIRM_ORDER('#', "Firm Order"),

    /**
     * Ipo Cross
     */
    IPO_CROSS('I', "Ipo Cross"),

    /**
     * Unintentional Self Cross
     */
    UNINTENTIONAL_SELF_CROSS('+', "Unintentional Self Cross"),

    /**
     * Without Concertation
     */
    WITHOUT_CONCERTATION('&', "Without Concertation"),

    /**
     * Inav To Closing Price Trading
     */
    INAV_TO_CLOSING_PRICE_TRADING('(', "Inav To Closing Price Trading"),

    /**
     * Inav After Closing
     */
    INAV_AFTER_CLOSING(')', "Inav After Closing");

    private final char wire;

    private final String description;

    ConcertationType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ConcertationType> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CROSSING_OPERATION);
            case 'O' -> Optional.of(ORDER_CLOSING);
            case 'H' -> Optional.of(OPERATION_AT_CLOSING_PRICE);
            case 'D' -> Optional.of(OPERATION_AFTER_CLOSING);
            case 'M' -> Optional.of(OPERATION_AT_MEDIUM_PRICE);
            case 'P' -> Optional.of(OPERATION_AT_AVERAGE_PRICE_FOR_THE_DAY);
            case 'X' -> Optional.of(BLOCK_OPERATIONS_BY_EXCEPTION);
            case 'v' -> Optional.of(VWAP_OPERATIONS_BY_EXCEPTION);
            case 'w' -> Optional.of(TWAP_OPERATIONS_BY_EXCEPTION);
            case '%' -> Optional.of(BASKET_TRADING);
            case 'x' -> Optional.of(OTC_RECENT_OPERATIONS);
            case 'y' -> Optional.of(OTC_AGREED_OPERATIONS);
            case 'A' -> Optional.of(BUY_AUTO_ENTRY);
            case 'B' -> Optional.of(SELL_AUTO_ENTRY);
            case 'E' -> Optional.of(BLOCK_TRADE);
            case 'F' -> Optional.of(LEG_OF_BLOCKTRADE_FOR_CHAIN_OF_FORWARDS);
            case 'G' -> Optional.of(LEG_OF_CHAIN_OF_FORWARDS);
            case 'J' -> Optional.of(LEG_OF_CROSSING_OF_FOREIGN_CURRENCY_STRATEGY);
            case 'K' -> Optional.of(SELL_LEG_AUTO_ENTRY_OF_FOREIGN_CURRENCY_STRATEGY);
            case 'L' -> Optional.of(BUY_LEG_AUTO_ENTRY_OF_FOREIGN_CURRENCY_STRATEGY);
            case 'N' -> Optional.of(LEG_OF_FOREIGN_CURRENCY_STRATEGY);
            case 'Q' -> Optional.of(LEG_OF_ROUND_OF_FOREIGN_CURRENCY_STRATEGY);
            case 'R' -> Optional.of(LEG_OF_CROSSING_OF_CHAIN_OF_FORWARDS);
            case 'S' -> Optional.of(SELL_LEG_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS);
            case 'T' -> Optional.of(BUY_LEG_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS);
            case 'U' -> Optional.of(LEG_OF_AUCTION_OF_CHAIN_OF_FORWARDS);
            case 'V' -> Optional.of(LEG_OF_ROUND_OF_CHAIN_OF_FORWARDS);
            case 'W' -> Optional.of(CHAINS_OF_FORWARDS);
            case 'Y' -> Optional.of(LEG_OF_ROLLOVER_CROSSING);
            case 'Z' -> Optional.of(SELL_LEG_AUTO_ENTRY_OF_ROLLOVER);
            case 'a' -> Optional.of(BUY_LEG_AUTO_ENTRY_OF_ROLLOVER);
            case 'b' -> Optional.of(LEG_OF_ROUND_OF_ROLLOVER);
            case 'c' -> Optional.of(DEPTH_OF_ROUND_OF_CHAIN_OF_FORWARDS);
            case 'd' -> Optional.of(AUCTION_OF_CHAIN_OF_FORWARDS);
            case 'e' -> Optional.of(DEPTH_OF_ROUND);
            case 'f' -> Optional.of(ROUND_OF_CHAIN_OF_FORWARDS);
            case 'g' -> Optional.of(ROLLOVER_SENTRA);
            case 'h' -> Optional.of(TYPE_ROUND);
            case 'i' -> Optional.of(AUCTIONS);
            case 'j' -> Optional.of(LEG_OF_BLOCK_TRADE_OF_ROLLOVER);
            case 'k' -> Optional.of(LEG_OF_BLOCK_TRADE_OF_FOREIGN_CURRENCY_STRATEGY);
            case 'l' -> Optional.of(BLOCK_TRADE_OF_FOREIGN_CURRENCY_STRATEGY);
            case 'm' -> Optional.of(BLOCK_TRADE_OF_CHAIN_OF_FORWARDS);
            case 'n' -> Optional.of(BLOCKTRADE_OF_ROLLOVER);
            case 'o' -> Optional.of(CROSSING_OF_CHAIN_OF_FORWARDS);
            case 'p' -> Optional.of(SELL_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS);
            case 'q' -> Optional.of(BUY_AUTO_ENTRY_OF_CHAIN_OF_FORWARDS);
            case 'r' -> Optional.of(SWAP_BLOCK_TRADE);
            case 's' -> Optional.of(SWAP_BLOCK_TRADE_WITH_CONTINUOUS_COUPON);
            case 't' -> Optional.of(BLOCK_TRADE_OF_UNWIND);
            case 'u' -> Optional.of(BLOCK_TRADE_OF_SUBSTITUTION);
            case 'z' -> Optional.of(VOICE_OVER);
            case '#' -> Optional.of(FIRM_ORDER);
            case 'I' -> Optional.of(IPO_CROSS);
            case '+' -> Optional.of(UNINTENTIONAL_SELF_CROSS);
            case '&' -> Optional.of(WITHOUT_CONCERTATION);
            case '(' -> Optional.of(INAV_TO_CLOSING_PRICE_TRADING);
            case ')' -> Optional.of(INAV_AFTER_CLOSING);
            default -> Optional.empty();
        };
    }
}
