package omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_64.enums;

/**
 * See Options Trade Condition Codes for details.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Single Leg Auction Non Iso Cboe Auction Types Include Aim Sam
     */
    SINGLE_LEG_AUCTION_NON_ISO_CBOE_AUCTION_TYPES_INCLUDE_AIM_SAM('a'),

    /**
     * Single Leg Auction Iso Cboe Auction Types Include Aim Iso Sam Iso
     */
    SINGLE_LEG_AUCTION_ISO_CBOE_AUCTION_TYPES_INCLUDE_AIM_ISO_SAM_ISO('b'),

    /**
     * Single Leg Cross Non Iso Cboe Auction Types Include Cust To Cust Aim Qcc
     */
    SINGLE_LEG_CROSS_NON_ISO_CBOE_AUCTION_TYPES_INCLUDE_CUST_TO_CUST_AIM_QCC('c'),

    /**
     * Single Leg Cross Iso Cboe Order Type Is Cust To Cust Aim Iso
     */
    SINGLE_LEG_CROSS_ISO_CBOE_ORDER_TYPE_IS_CUST_TO_CUST_AIM_ISO('d'),

    /**
     * Single Leg Floor Trade
     */
    SINGLE_LEG_FLOOR_TRADE('e'),

    /**
     * Complex To Complex Electronic Trade Cboe Auction Type Is Coa
     */
    COMPLEX_TO_COMPLEX_ELECTRONIC_TRADE_CBOE_AUCTION_TYPE_IS_COA('f'),

    /**
     * Complex Auction Trade Cboe Order Types Include C Aim C Sam
     */
    COMPLEX_AUCTION_TRADE_CBOE_ORDER_TYPES_INCLUDE_C_AIM_C_SAM('g'),

    /**
     * Complex Cross Cboe Auction Types Include Cust To Cust C Aim C Qcc
     */
    COMPLEX_CROSS_CBOE_AUCTION_TYPES_INCLUDE_CUST_TO_CUST_C_AIM_C_QCC('h'),

    /**
     * Complex Floor Trade Deprecated All Complex Floor Executions Are Reported As Condition M
     */
    COMPLEX_FLOOR_TRADE_DEPRECATED_ALL_COMPLEX_FLOOR_EXECUTIONS_ARE_REPORTED_AS_CONDITION_M('i'),

    /**
     * Complex Electronic Trade Against Single Legs
     */
    COMPLEX_ELECTRONIC_TRADE_AGAINST_SINGLE_LEGS('j'),

    /**
     * Complex With Stock Options Auction Trade Cboe Auction Types Include C Aim W Stock C Sam W Stock
     */
    COMPLEX_WITH_STOCK_OPTIONS_AUCTION_TRADE_CBOE_AUCTION_TYPES_INCLUDE_C_AIM_W_STOCK_C_SAM_W_STOCK('k'),

    /**
     * Complex Floor Trade Against Single Legs All Complex Floor Executions Are Reported As Condition M
     */
    COMPLEX_FLOOR_TRADE_AGAINST_SINGLE_LEGS_ALL_COMPLEX_FLOOR_EXECUTIONS_ARE_REPORTED_AS_CONDITION_M('m'),

    /**
     * Complex With Stock Electronic Trade Includes Coa Auctions Done Electronically
     */
    COMPLEX_WITH_STOCK_ELECTRONIC_TRADE_INCLUDES_COA_AUCTIONS_DONE_ELECTRONICALLY('n'),

    /**
     * Complex With Stock Cross Cboe Auction Types Include C Qcc W Stock
     */
    COMPLEX_WITH_STOCK_CROSS_CBOE_AUCTION_TYPES_INCLUDE_C_QCC_W_STOCK('o'),

    /**
     * Complex With Stock Floor Trade
     */
    COMPLEX_WITH_STOCK_FLOOR_TRADE('p'),

    /**
     * Complex Floor Trade Of Proprietary Products Marked As Combo Order
     */
    COMPLEX_FLOOR_TRADE_OF_PROPRIETARY_PRODUCTS_MARKED_AS_COMBO_ORDER('t'),

    /**
     * Multilateral Compression Trade Of Proprietary Products
     */
    MULTILATERAL_COMPRESSION_TRADE_OF_PROPRIETARY_PRODUCTS('u'),

    /**
     * Extended Hours Trade Transaction Represents A Trade Executed During The Curb Session
     */
    EXTENDED_HOURS_TRADE_TRANSACTION_REPRESENTS_A_TRADE_EXECUTED_DURING_THE_CURB_SESSION('v'),

    /**
     * Electronic Trade
     */
    ELECTRONIC_TRADE('I'),

    /**
     * Cabinet Order
     */
    CABINET_ORDER('K'),

    /**
     * Future Options Auction Trade Electronic Execution Of A Multi Leg Futureoptions Order Traded In A Two Sided Auction
     */
    FUTURE_OPTIONS_AUCTION_TRADE_ELECTRONIC_EXECUTION_OF_A_MULTI_LEG_FUTUREOPTIONS_ORDER_TRADED_IN_A_TWO_SIDED_AUCTION('M'),

    /**
     * Future Options Auto Electronic Trade Electronic Execution Of A Multi Leg Futureoptions Order Traded On The Complex Book Future Options Auto Electronic Trade Electronic Execution Of A Multi Leg Futureoptions Order Traded On The Complex Book Or In A Coa
     */
    FUTURE_OPTIONS_AUTO_ELECTRONIC_TRADE_ELECTRONIC_EXECUTION_OF_A_MULTI_LEG_FUTUREOPTIONS_ORDER_TRADED_ON_THE_COMPLEX_BOOK_FUTURE_OPTIONS_AUTO_ELECTRONIC_TRADE_ELECTRONIC_EXECUTION_OF_A_MULTI_LEG_FUTUREOPTIONS_ORDER_TRADED_ON_THE_COMPLEX_BOOK_OR_IN_A_COA('N'),

    /**
     * Opening Trade
     */
    OPENING_TRADE('O'),

    /**
     * Future Options Cross Electronic Execution Of A Multi Leg Futureoptions Order Traded In A Two Sided Crossing Mechanism That Does Not Go Through An Exposure Period
     */
    FUTURE_OPTIONS_CROSS_ELECTRONIC_EXECUTION_OF_A_MULTI_LEG_FUTUREOPTIONS_ORDER_TRADED_IN_A_TWO_SIDED_CROSSING_MECHANISM_THAT_DOES_NOT_GO_THROUGH_AN_EXPOSURE_PERIOD('P'),

    /**
     * Iso
     */
    ISO('S'),

    /**
     * Trade Break
     */
    TRADE_BREAK('X');

    private static final TradeCondition[] BY_WIRE = new TradeCondition[256];

    static {
        for (TradeCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCondition(char wire) {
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
    public static TradeCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
