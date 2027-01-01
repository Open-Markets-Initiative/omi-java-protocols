package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums;

/**
 * updateType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UpdateType {

    /**
     * Best_Bid
     */
    BEST_BID((short) 1),

    /**
     * Best_Offer
     */
    BEST_OFFER((short) 2),

    /**
     * New_Bid
     */
    NEW_BID((short) 3),

    /**
     * New_Offer
     */
    NEW_OFFER((short) 4),

    /**
     * Updated_Bid
     */
    UPDATED_BID((short) 5),

    /**
     * Updated_Offer
     */
    UPDATED_OFFER((short) 6),

    /**
     * Total_Traded_Volume
     */
    TOTAL_TRADED_VOLUME((short) 7),

    /**
     * Implied_Bid
     */
    IMPLIED_BID((short) 8),

    /**
     * Implied_Offer
     */
    IMPLIED_OFFER((short) 9),

    /**
     * Request_for_Quote
     */
    REQUEST_FOR_QUOTE((short) 10),

    /**
     * Request_for_Quote_Bid
     */
    REQUEST_FOR_QUOTE_BID((short) 11),

    /**
     * Request_for_Size
     */
    REQUEST_FOR_SIZE((short) 12),

    /**
     * Request_for_Quote_Offer
     */
    REQUEST_FOR_QUOTE_OFFER((short) 13),

    /**
     * High_Dynamic_Collar
     */
    HIGH_DYNAMIC_COLLAR((short) 14),

    /**
     * Low_Dynamic_Collar
     */
    LOW_DYNAMIC_COLLAR((short) 15),

    /**
     * New_Bid_RLP
     */
    NEW_BID_RLP((short) 16),

    /**
     * New_Offer_RLP
     */
    NEW_OFFER_RLP((short) 17),

    /**
     * Updated_Bid_RLP
     */
    UPDATED_BID_RLP((short) 18),

    /**
     * Updated_Offer_RLP
     */
    UPDATED_OFFER_RLP((short) 19),

    /**
     * AVD_Trade
     */
    AVD_TRADE((short) 20),

    /**
     * Conventional_Trade
     */
    CONVENTIONAL_TRADE((short) 24),

    /**
     * Request_for_Cross_RFC_Queued
     */
    REQUEST_FOR_CROSS_RFC_QUEUED((short) 25),

    /**
     * Request_for_Cross_RFC
     */
    REQUEST_FOR_CROSS_RFC((short) 26),

    /**
     * Large_in_Scale_LiS_Trade
     */
    LARGE_IN_SCALE_LIS_TRADE((short) 27),

    /**
     * Basis_Trade
     */
    BASIS_TRADE((short) 28),

    /**
     * Large_in_Scale_LiS_Package_Trade
     */
    LARGE_IN_SCALE_LIS_PACKAGE_TRADE((short) 29),

    /**
     * Guaranteed_Cross_Trade
     */
    GUARANTEED_CROSS_TRADE((short) 30),

    /**
     * Against_Actual_Trade
     */
    AGAINST_ACTUAL_TRADE((short) 31),

    /**
     * Asset_Allocation_Trade
     */
    ASSET_ALLOCATION_TRADE((short) 32),

    /**
     * Exchange_for_Swap_Trade
     */
    EXCHANGE_FOR_SWAP_TRADE((short) 34),

    /**
     * Dark_Trade
     */
    DARK_TRADE((short) 35),

    /**
     * Exchange_for_Physical_Trade_Cash_Leg
     */
    EXCHANGE_FOR_PHYSICAL_TRADE_CASH_LEG((short) 36),

    /**
     * Strategy_Leg_Conventional_Trade
     */
    STRATEGY_LEG_CONVENTIONAL_TRADE((short) 37),

    /**
     * Strategy_Leg_Large_in_Scale_LiS_Trade
     */
    STRATEGY_LEG_LARGE_IN_SCALE_LIS_TRADE((short) 38),

    /**
     * Strategy_Leg_Basis_Trade
     */
    STRATEGY_LEG_BASIS_TRADE((short) 39),

    /**
     * Strategy_Leg_Guaranteed_Cross_Trade
     */
    STRATEGY_LEG_GUARANTEED_CROSS_TRADE((short) 40),

    /**
     * Strategy_Leg_Against_Actual_Trade
     */
    STRATEGY_LEG_AGAINST_ACTUAL_TRADE((short) 41),

    /**
     * Strategy_Leg_Asset_Allocation_Trade
     */
    STRATEGY_LEG_ASSET_ALLOCATION_TRADE((short) 42),

    /**
     * Strategy_Leg_Exchange_For_Swap_Trade
     */
    STRATEGY_LEG_EXCHANGE_FOR_SWAP_TRADE((short) 44),

    /**
     * Strategy_Leg_Exchange_For_Physical_Trade
     */
    STRATEGY_LEG_EXCHANGE_FOR_PHYSICAL_TRADE((short) 45),

    /**
     * BoB_Trade
     */
    BO_B_TRADE((short) 46),

    /**
     * AtomX_Trade
     */
    ATOM_X_TRADE((short) 48),

    /**
     * Trade_Cancellation
     */
    TRADE_CANCELLATION((short) 50),

    /**
     * Out_of_Market_Trade
     */
    OUT_OF_MARKET_TRADE((short) 51),

    /**
     * Delta_Neutral_Trade_Underlying_Cash_Leg
     */
    DELTA_NEUTRAL_TRADE_UNDERLYING_CASH_LEG((short) 52),

    /**
     * Delta_Neutral_Trade_Underlying_Future_Leg
     */
    DELTA_NEUTRAL_TRADE_UNDERLYING_FUTURE_LEG((short) 53),

    /**
     * Euronext_Fund_Service_Trade
     */
    EURONEXT_FUND_SERVICE_TRADE((short) 54),

    /**
     * Secondary_Listing_Trade
     */
    SECONDARY_LISTING_TRADE((short) 55),

    /**
     * Request_for_Cross_Trade
     */
    REQUEST_FOR_CROSS_TRADE((short) 56),

    /**
     * Request_for_Cross_Strategy_Leg_Trade
     */
    REQUEST_FOR_CROSS_STRATEGY_LEG_TRADE((short) 57),

    /**
     * New_Bid_With_Liquidity_Provider
     */
    NEW_BID_WITH_LIQUIDITY_PROVIDER((short) 58),

    /**
     * New_Offer_With_Liquidity_Provider
     */
    NEW_OFFER_WITH_LIQUIDITY_PROVIDER((short) 59),

    /**
     * Updated_Bid_With_Liquidity_Provider
     */
    UPDATED_BID_WITH_LIQUIDITY_PROVIDER((short) 60),

    /**
     * Updated_Offer_With_Liquidity_Provider
     */
    UPDATED_OFFER_WITH_LIQUIDITY_PROVIDER((short) 61),

    /**
     * Low_Static_Collar
     */
    LOW_STATIC_COLLAR((short) 63),

    /**
     * High_Static_Collar
     */
    HIGH_STATIC_COLLAR((short) 64),

    /**
     * Market_VWAP_Operation_Trade
     */
    MARKET_VWAP_OPERATION_TRADE((short) 65),

    /**
     * Request_for_Size_Bid
     */
    REQUEST_FOR_SIZE_BID((short) 66),

    /**
     * Request_for_Size_Offer
     */
    REQUEST_FOR_SIZE_OFFER((short) 67),

    /**
     * Low_LP_Collar
     */
    LOW_LP_COLLAR((short) 70),

    /**
     * High_LP_Collar
     */
    HIGH_LP_COLLAR((short) 71),

    /**
     * ETF_MTF_NAV_Trade_price_in_bp
     */
    ETF_MTF_NAV_TRADE_PRICE_IN_BP((short) 72),

    /**
     * ETF_MTF_NAV_Dark_Trade_price_in_bp
     */
    ETF_MTF_NAV_DARK_TRADE_PRICE_IN_BP((short) 73),

    /**
     * New_Bid_on_Wholesale_RFC
     */
    NEW_BID_ON_WHOLESALE_RFC((short) 74),

    /**
     * New_Offer_on_Wholesale_RFC
     */
    NEW_OFFER_ON_WHOLESALE_RFC((short) 75),

    /**
     * Updated_Bid_on_Wholesale_RFC
     */
    UPDATED_BID_ON_WHOLESALE_RFC((short) 76),

    /**
     * Updated_Offer_on_Wholesale_RFC
     */
    UPDATED_OFFER_ON_WHOLESALE_RFC((short) 77),

    /**
     * Clear_Wholesale_RFC
     */
    CLEAR_WHOLESALE_RFC((short) 78),

    /**
     * Guaranteed_Cross_Negotiated_deal_NLIQ
     */
    GUARANTEED_CROSS_NEGOTIATED_DEAL_NLIQ((short) 79),

    /**
     * Guaranteed_Cross_Negotiated_deal_OILQ
     */
    GUARANTEED_CROSS_NEGOTIATED_DEAL_OILQ((short) 80),

    /**
     * Large_in_Scale_Trade
     */
    LARGE_IN_SCALE_TRADE((short) 81),

    /**
     * Large_in_Scale_Trade_in_basis_points
     */
    LARGE_IN_SCALE_TRADE_IN_BASIS_POINTS((short) 82),

    /**
     * Large_in_Scale_Package_Trade_in_basis_points
     */
    LARGE_IN_SCALE_PACKAGE_TRADE_IN_BASIS_POINTS((short) 83),

    /**
     * Strategy_Leg_Large_in_Scale_Trade_in_basis_points
     */
    STRATEGY_LEG_LARGE_IN_SCALE_TRADE_IN_BASIS_POINTS((short) 84),

    /**
     * New_Bid_RFQ_Answer
     */
    NEW_BID_RFQ_ANSWER((short) 86),

    /**
     * New_Offer_RFQ_Answer
     */
    NEW_OFFER_RFQ_ANSWER((short) 87),

    /**
     * Updated_Bid_RFQ_Answer
     */
    UPDATED_BID_RFQ_ANSWER((short) 88),

    /**
     * Updated_Offer_RFQ_Answer
     */
    UPDATED_OFFER_RFQ_ANSWER((short) 89),

    /**
     * Bid_Execution_Summary
     */
    BID_EXECUTION_SUMMARY((short) 90),

    /**
     * AQS_Expansion_Factor
     */
    AQS_EXPANSION_FACTOR((short) 91),

    /**
     * Collars_Expansion_Factor
     */
    COLLARS_EXPANSION_FACTOR((short) 92),

    /**
     * Collars_Enabled
     */
    COLLARS_ENABLED((short) 93),

    /**
     * Collars_Disabled
     */
    COLLARS_DISABLED((short) 94),

    /**
     * DCRP_Inter_Month_Spread
     */
    DCRP_INTER_MONTH_SPREAD((short) 95),

    /**
     * FSP_Reference_Price_
     */
    FSP_REFERENCE_PRICE((short) 96),

    /**
     * Offer_Execution_Summary
     */
    OFFER_EXECUTION_SUMMARY((short) 97),

    /**
     * FSP_Triggered
     */
    FSP_TRIGGERED((short) 98),

    /**
     * MidPoint_BBO
     */
    MID_POINT_BBO((short) 99),

    /**
     * Conventional_Trade___Provisional_price
     */
    CONVENTIONAL_TRADE_PROVISIONAL_PRICE((short) 100),

    /**
     * High_Order_Price_Control_Collar
     */
    HIGH_ORDER_PRICE_CONTROL_COLLAR((short) 101),

    /**
     * Low_Order_Price_Control_Collar
     */
    LOW_ORDER_PRICE_CONTROL_COLLAR((short) 102),

    /**
     * Order_Price_Control_Collar_Reference_Price
     */
    ORDER_PRICE_CONTROL_COLLAR_REFERENCE_PRICE((short) 103),

    /**
     * Issuing_Or_Tender_Offer_Trade
     */
    ISSUING_OR_TENDER_OFFER_TRADE((short) 104),

    /**
     * RFQ_Trade
     */
    RFQ_TRADE((short) 105),

    /**
     * FLIP_Spread
     */
    FLIP_SPREAD((short) 106),

    /**
     * FLIP_Reference_Price
     */
    FLIP_REFERENCE_PRICE((short) 107),

    /**
     * Strategy_Leg_Conventional_Trade___Provisional_price
     */
    STRATEGY_LEG_CONVENTIONAL_TRADE_PROVISIONAL_PRICE((short) 108),

    /**
     * Block_Standard_Trade
     */
    BLOCK_STANDARD_TRADE((short) 109),

    /**
     * Block_NFC_Auction_Trade
     */
    BLOCK_NFC_AUCTION_TRADE((short) 110),

    /**
     * Block_Historical_Trade
     */
    BLOCK_HISTORICAL_TRADE((short) 111),

    /**
     * Large_in_Scale_Package_Trade
     */
    LARGE_IN_SCALE_PACKAGE_TRADE((short) 112),

    /**
     * Static_Collar_Reference_Price
     */
    STATIC_COLLAR_REFERENCE_PRICE((short) 252),

    /**
     * Dynamic_Collar_Reference_Price
     */
    DYNAMIC_COLLAR_REFERENCE_PRICE((short) 253),

    /**
     * Clear_Book
     */
    CLEAR_BOOK((short) 254);

    private static final UpdateType[] BY_WIRE = new UpdateType[256];

    static {
        for (UpdateType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UpdateType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static UpdateType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
