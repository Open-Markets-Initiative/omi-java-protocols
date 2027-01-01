package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_69.enums;

/**
 * tradeType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * Conventional_Trade
     */
    CONVENTIONAL_TRADE((short) 1),

    /**
     * Large_in_Scale_LiS_Trade
     */
    LARGE_IN_SCALE_LIS_TRADE((short) 2),

    /**
     * Basis_Trade
     */
    BASIS_TRADE((short) 3),

    /**
     * Large_in_Scale_LiS_Package_Trade
     */
    LARGE_IN_SCALE_LIS_PACKAGE_TRADE((short) 4),

    /**
     * Guaranteed_Cross_Trade
     */
    GUARANTEED_CROSS_TRADE((short) 5),

    /**
     * Against_Actual_Trade
     */
    AGAINST_ACTUAL_TRADE((short) 6),

    /**
     * Asset_Allocation_Trade
     */
    ASSET_ALLOCATION_TRADE((short) 7),

    /**
     * Exchange_for_Swap_Trade
     */
    EXCHANGE_FOR_SWAP_TRADE((short) 9),

    /**
     * Exchange_for_Physical_Trade_Cash_Leg
     */
    EXCHANGE_FOR_PHYSICAL_TRADE_CASH_LEG((short) 10),

    /**
     * Strategy_Leg_Conventional_Trade
     */
    STRATEGY_LEG_CONVENTIONAL_TRADE((short) 11),

    /**
     * Strategy_Leg_Large_in_Scale_LiS_Trade
     */
    STRATEGY_LEG_LARGE_IN_SCALE_LIS_TRADE((short) 12),

    /**
     * Strategy_Leg_Basis_Trade
     */
    STRATEGY_LEG_BASIS_TRADE((short) 13),

    /**
     * Strategy_Leg_Guaranteed_Cross_Trade
     */
    STRATEGY_LEG_GUARANTEED_CROSS_TRADE((short) 14),

    /**
     * Strategy_Leg_Against_Actual_Trade
     */
    STRATEGY_LEG_AGAINST_ACTUAL_TRADE((short) 15),

    /**
     * Strategy_Leg_Asset_Allocation_Trade
     */
    STRATEGY_LEG_ASSET_ALLOCATION_TRADE((short) 16),

    /**
     * Strategy_Leg_Exchange_For_Swap_Trade
     */
    STRATEGY_LEG_EXCHANGE_FOR_SWAP_TRADE((short) 18),

    /**
     * Strategy_Leg_Exchange_For_Physical_Trade
     */
    STRATEGY_LEG_EXCHANGE_FOR_PHYSICAL_TRADE((short) 19),

    /**
     * BoB_Trade
     */
    BO_B_TRADE((short) 20),

    /**
     * AtomX_Trade
     */
    ATOM_X_TRADE((short) 22),

    /**
     * Trade_Cancellation
     */
    TRADE_CANCELLATION((short) 24),

    /**
     * Out_of_Market_Trade
     */
    OUT_OF_MARKET_TRADE((short) 25),

    /**
     * Delta_Neutral_Trade_Underlying_Cash_Leg
     */
    DELTA_NEUTRAL_TRADE_UNDERLYING_CASH_LEG((short) 26),

    /**
     * Market_VWAP_Operation_Trade
     */
    MARKET_VWAP_OPERATION_TRADE((short) 27),

    /**
     * Euronext_Fund_Service_Trade
     */
    EURONEXT_FUND_SERVICE_TRADE((short) 28),

    /**
     * Secondary_Listing_Trade
     */
    SECONDARY_LISTING_TRADE((short) 29),

    /**
     * Request_for_Cross_Trade
     */
    REQUEST_FOR_CROSS_TRADE((short) 30),

    /**
     * Request_for_cross_strategy_Leg_Trade
     */
    REQUEST_FOR_CROSS_STRATEGY_LEG_TRADE((short) 31),

    /**
     * Trade_Publication
     */
    TRADE_PUBLICATION((short) 32),

    /**
     * Dark_Trade
     */
    DARK_TRADE((short) 33),

    /**
     * Delta_Neutral_Trade_Underlying_Future_Leg
     */
    DELTA_NEUTRAL_TRADE_UNDERLYING_FUTURE_LEG((short) 34),

    /**
     * Total_Traded_Volume
     */
    TOTAL_TRADED_VOLUME((short) 36),

    /**
     * ETF_MTF_NAV_Trade_price_in_bp
     */
    ETF_MTF_NAV_TRADE_PRICE_IN_BP((short) 37),

    /**
     * ETF_MTF_NAV_Dark_Trade_price_in_bp
     */
    ETF_MTF_NAV_DARK_TRADE_PRICE_IN_BP((short) 38),

    /**
     * Guaranteed_Cross_Negotiated_deal_NLIQ
     */
    GUARANTEED_CROSS_NEGOTIATED_DEAL_NLIQ((short) 39),

    /**
     * Guaranteed_Cross_Negotiated_deal_OILQ
     */
    GUARANTEED_CROSS_NEGOTIATED_DEAL_OILQ((short) 40),

    /**
     * Large_in_Scale_Trade
     */
    LARGE_IN_SCALE_TRADE((short) 41),

    /**
     * Large_in_Scale_Trade_in_basis_points
     */
    LARGE_IN_SCALE_TRADE_IN_BASIS_POINTS((short) 42),

    /**
     * Large_in_Scale_Package_Trade_in_basis_points
     */
    LARGE_IN_SCALE_PACKAGE_TRADE_IN_BASIS_POINTS((short) 43),

    /**
     * Strategy_Leg_Large_in_Scale_Trade_in_basis_points
     */
    STRATEGY_LEG_LARGE_IN_SCALE_TRADE_IN_BASIS_POINTS((short) 44),

    /**
     * Trade_Reversal
     */
    TRADE_REVERSAL((short) 45),

    /**
     * Non_Standard_Settlement
     */
    NON_STANDARD_SETTLEMENT((short) 46),

    /**
     * Repurchase_Agreement___Repo
     */
    REPURCHASE_AGREEMENT_REPO((short) 47),

    /**
     * Exchange_Granted_Trade
     */
    EXCHANGE_GRANTED_TRADE((short) 48),

    /**
     * Other
     */
    OTHER((short) 49),

    /**
     * Odd_Lot
     */
    ODD_LOT((short) 50),

    /**
     * Conventional_Trade___Provisional_price
     */
    CONVENTIONAL_TRADE_PROVISIONAL_PRICE((short) 100),

    /**
     * Large_in_Scale__LiS__Trade___Provisional_price
     */
    LARGE_IN_SCALE_LIS_TRADE_PROVISIONAL_PRICE((short) 101),

    /**
     * Large_in_Scale__LiS__Package_Trade___Provisional_price
     */
    LARGE_IN_SCALE_LIS_PACKAGE_TRADE_PROVISIONAL_PRICE((short) 102),

    /**
     * Issuing_Or_Tender_Offer_Trade
     */
    ISSUING_OR_TENDER_OFFER_TRADE((short) 103),

    /**
     * RFQ_Trade
     */
    RFQ_TRADE((short) 104),

    /**
     * AVD_Trade
     */
    AVD_TRADE((short) 105),

    /**
     * Strategy_Leg_Conventional_Trade___Provisional_price
     */
    STRATEGY_LEG_CONVENTIONAL_TRADE_PROVISIONAL_PRICE((short) 106),

    /**
     * Block_Standard_Trade
     */
    BLOCK_STANDARD_TRADE((short) 107),

    /**
     * Block_NFC_Auction_Trade
     */
    BLOCK_NFC_AUCTION_TRADE((short) 108),

    /**
     * Block_Historical_Trade
     */
    BLOCK_HISTORICAL_TRADE((short) 109),

    /**
     * tradeType
     */
    NO_VALUE((short) 255);

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeType(short wire) {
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
    public static TradeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
