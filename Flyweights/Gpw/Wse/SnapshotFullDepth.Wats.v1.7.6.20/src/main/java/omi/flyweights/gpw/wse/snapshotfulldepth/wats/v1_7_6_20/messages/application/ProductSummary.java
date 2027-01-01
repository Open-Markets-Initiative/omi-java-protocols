package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.AdjustedClosingPriceReason;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ClosingPriceType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.Currency;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MarkerPriceChange;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MarketModelType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ProductIdentificationType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.QuotationSystem;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.Status;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the ProductSummary message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Session day product summary
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ProductSummary extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Product Summary";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 629;

    /**
     * Where {@link #clobInstrumentInstrumentId()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #clobInstrumentMarketModelType()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_MARKET_MODEL_TYPE_OFFSET = 4;

    /**
     * Where {@link #clobInstrumentLastTradedPrice()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_LAST_TRADED_PRICE_OFFSET = 5;

    /**
     * The decimal places of {@link #clobInstrumentLastTradedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_LAST_TRADED_PRICE_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentClosingPrice()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_CLOSING_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #clobInstrumentClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentClosingPriceType()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_CLOSING_PRICE_TYPE_OFFSET = 21;

    /**
     * Where {@link #clobInstrumentAdjustedClosingPrice()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_ADJUSTED_CLOSING_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #clobInstrumentAdjustedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_ADJUSTED_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentAdjustedClosingPriceReason()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_ADJUSTED_CLOSING_PRICE_REASON_OFFSET = 30;

    /**
     * Where {@link #clobInstrumentPctChange()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_PCT_CHANGE_OFFSET = 31;

    /**
     * The decimal places of {@link #clobInstrumentPctChange()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_PCT_CHANGE_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentVwap()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_VWAP_OFFSET = 39;

    /**
     * The decimal places of {@link #clobInstrumentVwap()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_VWAP_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentNoTrades()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_NO_TRADES_OFFSET = 47;

    /**
     * Where {@link #clobInstrumentTotalVolume()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_TOTAL_VOLUME_OFFSET = 55;

    /**
     * Where {@link #clobInstrumentTotalValue()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_TOTAL_VALUE_OFFSET = 63;

    /**
     * The decimal places of {@link #clobInstrumentTotalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_TOTAL_VALUE_DECIMALS = 2;

    /**
     * Where {@link #clobInstrumentOpeningPrice()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_OPENING_PRICE_OFFSET = 71;

    /**
     * The decimal places of {@link #clobInstrumentOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_OPENING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentMaxPrice()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_MAX_PRICE_OFFSET = 79;

    /**
     * The decimal places of {@link #clobInstrumentMaxPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_MAX_PRICE_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentMinPrice()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_MIN_PRICE_OFFSET = 87;

    /**
     * The decimal places of {@link #clobInstrumentMinPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_MIN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentSettlementPrice()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_SETTLEMENT_PRICE_OFFSET = 95;

    /**
     * The decimal places of {@link #clobInstrumentSettlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_SETTLEMENT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentSettlementValue()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_SETTLEMENT_VALUE_OFFSET = 103;

    /**
     * The decimal places of {@link #clobInstrumentSettlementValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOB_INSTRUMENT_SETTLEMENT_VALUE_DECIMALS = 8;

    /**
     * Where {@link #clobInstrumentEndTradingDate()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_END_TRADING_DATE_OFFSET = 111;

    /**
     * Where {@link #clobInstrumentLastTradeDate()} starts, from the message's start.
     */
    public static final int CLOB_INSTRUMENT_LAST_TRADE_DATE_OFFSET = 115;

    /**
     * Where {@link #crossInstrumentInstrumentId()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_INSTRUMENT_ID_OFFSET = 119;

    /**
     * Where {@link #crossInstrumentMarketModelType()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_MARKET_MODEL_TYPE_OFFSET = 123;

    /**
     * Where {@link #crossInstrumentLastTradedPrice()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_LAST_TRADED_PRICE_OFFSET = 124;

    /**
     * The decimal places of {@link #crossInstrumentLastTradedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_LAST_TRADED_PRICE_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentClosingPrice()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_CLOSING_PRICE_OFFSET = 132;

    /**
     * The decimal places of {@link #crossInstrumentClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentClosingPriceType()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_CLOSING_PRICE_TYPE_OFFSET = 140;

    /**
     * Where {@link #crossInstrumentAdjustedClosingPrice()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_ADJUSTED_CLOSING_PRICE_OFFSET = 141;

    /**
     * The decimal places of {@link #crossInstrumentAdjustedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_ADJUSTED_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentAdjustedClosingPriceReason()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_ADJUSTED_CLOSING_PRICE_REASON_OFFSET = 149;

    /**
     * Where {@link #crossInstrumentPctChange()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_PCT_CHANGE_OFFSET = 150;

    /**
     * The decimal places of {@link #crossInstrumentPctChange()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_PCT_CHANGE_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentVwap()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_VWAP_OFFSET = 158;

    /**
     * The decimal places of {@link #crossInstrumentVwap()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_VWAP_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentNoTrades()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_NO_TRADES_OFFSET = 166;

    /**
     * Where {@link #crossInstrumentTotalVolume()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_TOTAL_VOLUME_OFFSET = 174;

    /**
     * Where {@link #crossInstrumentTotalValue()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_TOTAL_VALUE_OFFSET = 182;

    /**
     * The decimal places of {@link #crossInstrumentTotalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_TOTAL_VALUE_DECIMALS = 2;

    /**
     * Where {@link #crossInstrumentOpeningPrice()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_OPENING_PRICE_OFFSET = 190;

    /**
     * The decimal places of {@link #crossInstrumentOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_OPENING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentMaxPrice()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_MAX_PRICE_OFFSET = 198;

    /**
     * The decimal places of {@link #crossInstrumentMaxPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_MAX_PRICE_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentMinPrice()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_MIN_PRICE_OFFSET = 206;

    /**
     * The decimal places of {@link #crossInstrumentMinPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_MIN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentSettlementPrice()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_SETTLEMENT_PRICE_OFFSET = 214;

    /**
     * The decimal places of {@link #crossInstrumentSettlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_SETTLEMENT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentSettlementValue()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_SETTLEMENT_VALUE_OFFSET = 222;

    /**
     * The decimal places of {@link #crossInstrumentSettlementValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_INSTRUMENT_SETTLEMENT_VALUE_DECIMALS = 8;

    /**
     * Where {@link #crossInstrumentEndTradingDate()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_END_TRADING_DATE_OFFSET = 230;

    /**
     * Where {@link #crossInstrumentLastTradeDate()} starts, from the message's start.
     */
    public static final int CROSS_INSTRUMENT_LAST_TRADE_DATE_OFFSET = 234;

    /**
     * Where {@link #blockInstrumentInstrumentId()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_INSTRUMENT_ID_OFFSET = 238;

    /**
     * Where {@link #blockInstrumentMarketModelType()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_MARKET_MODEL_TYPE_OFFSET = 242;

    /**
     * Where {@link #blockInstrumentLastTradedPrice()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_LAST_TRADED_PRICE_OFFSET = 243;

    /**
     * The decimal places of {@link #blockInstrumentLastTradedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_LAST_TRADED_PRICE_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentClosingPrice()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_CLOSING_PRICE_OFFSET = 251;

    /**
     * The decimal places of {@link #blockInstrumentClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentClosingPriceType()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_CLOSING_PRICE_TYPE_OFFSET = 259;

    /**
     * Where {@link #blockInstrumentAdjustedClosingPrice()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_ADJUSTED_CLOSING_PRICE_OFFSET = 260;

    /**
     * The decimal places of {@link #blockInstrumentAdjustedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_ADJUSTED_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentAdjustedClosingPriceReason()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_ADJUSTED_CLOSING_PRICE_REASON_OFFSET = 268;

    /**
     * Where {@link #blockInstrumentPctChange()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_PCT_CHANGE_OFFSET = 269;

    /**
     * The decimal places of {@link #blockInstrumentPctChange()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_PCT_CHANGE_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentVwap()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_VWAP_OFFSET = 277;

    /**
     * The decimal places of {@link #blockInstrumentVwap()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_VWAP_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentNoTrades()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_NO_TRADES_OFFSET = 285;

    /**
     * Where {@link #blockInstrumentTotalVolume()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_TOTAL_VOLUME_OFFSET = 293;

    /**
     * Where {@link #blockInstrumentTotalValue()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_TOTAL_VALUE_OFFSET = 301;

    /**
     * The decimal places of {@link #blockInstrumentTotalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_TOTAL_VALUE_DECIMALS = 2;

    /**
     * Where {@link #blockInstrumentOpeningPrice()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_OPENING_PRICE_OFFSET = 309;

    /**
     * The decimal places of {@link #blockInstrumentOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_OPENING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentMaxPrice()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_MAX_PRICE_OFFSET = 317;

    /**
     * The decimal places of {@link #blockInstrumentMaxPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_MAX_PRICE_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentMinPrice()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_MIN_PRICE_OFFSET = 325;

    /**
     * The decimal places of {@link #blockInstrumentMinPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_MIN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentSettlementPrice()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_SETTLEMENT_PRICE_OFFSET = 333;

    /**
     * The decimal places of {@link #blockInstrumentSettlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_SETTLEMENT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentSettlementValue()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_SETTLEMENT_VALUE_OFFSET = 341;

    /**
     * The decimal places of {@link #blockInstrumentSettlementValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_INSTRUMENT_SETTLEMENT_VALUE_DECIMALS = 8;

    /**
     * Where {@link #blockInstrumentEndTradingDate()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_END_TRADING_DATE_OFFSET = 349;

    /**
     * Where {@link #blockInstrumentLastTradeDate()} starts, from the message's start.
     */
    public static final int BLOCK_INSTRUMENT_LAST_TRADE_DATE_OFFSET = 353;

    /**
     * Where {@link #hybridInstrumentInstrumentId()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_INSTRUMENT_ID_OFFSET = 357;

    /**
     * Where {@link #hybridInstrumentMarketModelType()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_MARKET_MODEL_TYPE_OFFSET = 361;

    /**
     * Where {@link #hybridInstrumentLastTradedPrice()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_LAST_TRADED_PRICE_OFFSET = 362;

    /**
     * The decimal places of {@link #hybridInstrumentLastTradedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_LAST_TRADED_PRICE_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentClosingPrice()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_CLOSING_PRICE_OFFSET = 370;

    /**
     * The decimal places of {@link #hybridInstrumentClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentClosingPriceType()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_CLOSING_PRICE_TYPE_OFFSET = 378;

    /**
     * Where {@link #hybridInstrumentAdjustedClosingPrice()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_ADJUSTED_CLOSING_PRICE_OFFSET = 379;

    /**
     * The decimal places of {@link #hybridInstrumentAdjustedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_ADJUSTED_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentAdjustedClosingPriceReason()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_ADJUSTED_CLOSING_PRICE_REASON_OFFSET = 387;

    /**
     * Where {@link #hybridInstrumentPctChange()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_PCT_CHANGE_OFFSET = 388;

    /**
     * The decimal places of {@link #hybridInstrumentPctChange()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_PCT_CHANGE_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentVwap()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_VWAP_OFFSET = 396;

    /**
     * The decimal places of {@link #hybridInstrumentVwap()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_VWAP_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentNoTrades()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_NO_TRADES_OFFSET = 404;

    /**
     * Where {@link #hybridInstrumentTotalVolume()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_TOTAL_VOLUME_OFFSET = 412;

    /**
     * Where {@link #hybridInstrumentTotalValue()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_TOTAL_VALUE_OFFSET = 420;

    /**
     * The decimal places of {@link #hybridInstrumentTotalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_TOTAL_VALUE_DECIMALS = 2;

    /**
     * Where {@link #hybridInstrumentOpeningPrice()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_OPENING_PRICE_OFFSET = 428;

    /**
     * The decimal places of {@link #hybridInstrumentOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_OPENING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentMaxPrice()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_MAX_PRICE_OFFSET = 436;

    /**
     * The decimal places of {@link #hybridInstrumentMaxPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_MAX_PRICE_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentMinPrice()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_MIN_PRICE_OFFSET = 444;

    /**
     * The decimal places of {@link #hybridInstrumentMinPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_MIN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentSettlementPrice()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_SETTLEMENT_PRICE_OFFSET = 452;

    /**
     * The decimal places of {@link #hybridInstrumentSettlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_SETTLEMENT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentSettlementValue()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_SETTLEMENT_VALUE_OFFSET = 460;

    /**
     * The decimal places of {@link #hybridInstrumentSettlementValue()}: its raw integer is the value times ten to this power.
     */
    public static final int HYBRID_INSTRUMENT_SETTLEMENT_VALUE_DECIMALS = 8;

    /**
     * Where {@link #hybridInstrumentEndTradingDate()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_END_TRADING_DATE_OFFSET = 468;

    /**
     * Where {@link #hybridInstrumentLastTradeDate()} starts, from the message's start.
     */
    public static final int HYBRID_INSTRUMENT_LAST_TRADE_DATE_OFFSET = 472;

    /**
     * Where {@link #productIdentificationType()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_TYPE_OFFSET = 476;

    /**
     * Where {@link #productIdentification()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_OFFSET = 477;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 507;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 511;

    /**
     * Where {@link #accumulatedInterest()} starts, from the message's start.
     */
    public static final int ACCUMULATED_INTEREST_OFFSET = 515;

    /**
     * The decimal places of {@link #accumulatedInterest()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_INTEREST_DECIMALS = 8;

    /**
     * Where {@link #interestRate()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_OFFSET = 523;

    /**
     * The decimal places of {@link #interestRate()}: its raw integer is the value times ten to this power.
     */
    public static final int INTEREST_RATE_DECIMALS = 8;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 531;

    /**
     * Where {@link #sessionDate()} starts, from the message's start.
     */
    public static final int SESSION_DATE_OFFSET = 533;

    /**
     * Where {@link #tradingValueCurrency()} starts, from the message's start.
     */
    public static final int TRADING_VALUE_CURRENCY_OFFSET = 537;

    /**
     * The decimal places of {@link #tradingValueCurrency()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADING_VALUE_CURRENCY_DECIMALS = 2;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 545;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 546;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 548;

    /**
     * Where {@link #markerPriceChange()} starts, from the message's start.
     */
    public static final int MARKER_PRICE_CHANGE_OFFSET = 549;

    /**
     * Where {@link #lowerLiquidity()} starts, from the message's start.
     */
    public static final int LOWER_LIQUIDITY_OFFSET = 550;

    /**
     * Where {@link #productSummaryMultiplier()} starts, from the message's start.
     */
    public static final int PRODUCT_SUMMARY_MULTIPLIER_OFFSET = 551;

    /**
     * The decimal places of {@link #productSummaryMultiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int PRODUCT_SUMMARY_MULTIPLIER_DECIMALS = 8;

    /**
     * Where {@link #dividendRate()} starts, from the message's start.
     */
    public static final int DIVIDEND_RATE_OFFSET = 559;

    /**
     * The decimal places of {@link #dividendRate()}: its raw integer is the value times ten to this power.
     */
    public static final int DIVIDEND_RATE_DECIMALS = 8;

    /**
     * Where {@link #delta()} starts, from the message's start.
     */
    public static final int DELTA_OFFSET = 567;

    /**
     * The decimal places of {@link #delta()}: its raw integer is the value times ten to this power.
     */
    public static final int DELTA_DECIMALS = 8;

    /**
     * Where {@link #gamma()} starts, from the message's start.
     */
    public static final int GAMMA_OFFSET = 575;

    /**
     * The decimal places of {@link #gamma()}: its raw integer is the value times ten to this power.
     */
    public static final int GAMMA_DECIMALS = 8;

    /**
     * Where {@link #rho()} starts, from the message's start.
     */
    public static final int RHO_OFFSET = 583;

    /**
     * The decimal places of {@link #rho()}: its raw integer is the value times ten to this power.
     */
    public static final int RHO_DECIMALS = 8;

    /**
     * Where {@link #theta()} starts, from the message's start.
     */
    public static final int THETA_OFFSET = 591;

    /**
     * The decimal places of {@link #theta()}: its raw integer is the value times ten to this power.
     */
    public static final int THETA_DECIMALS = 8;

    /**
     * Where {@link #vega()} starts, from the message's start.
     */
    public static final int VEGA_OFFSET = 599;

    /**
     * The decimal places of {@link #vega()}: its raw integer is the value times ten to this power.
     */
    public static final int VEGA_DECIMALS = 8;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 607;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 8;

    /**
     * Where {@link #optionsStrikePrice()} starts, from the message's start.
     */
    public static final int OPTIONS_STRIKE_PRICE_OFFSET = 615;

    /**
     * The decimal places of {@link #optionsStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPTIONS_STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #dividend()} starts, from the message's start.
     */
    public static final int DIVIDEND_OFFSET = 623;

    /**
     * Where {@link #subscriptionRight()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_RIGHT_OFFSET = 624;

    /**
     * Where {@link #interimDividendRight()} starts, from the message's start.
     */
    public static final int INTERIM_DIVIDEND_RIGHT_OFFSET = 625;

    /**
     * Where {@link #split()} starts, from the message's start.
     */
    public static final int SPLIT_OFFSET = 626;

    /**
     * Where {@link #quotationSystem()} starts, from the message's start.
     */
    public static final int QUOTATION_SYSTEM_OFFSET = 627;

    /**
     * Where {@link #liquiditySupportPge()} starts, from the message's start.
     */
    public static final int LIQUIDITY_SUPPORT_PGE_OFFSET = 628;

    private final TextView productIdentificationView = new TextView(30, (byte) ' ', false, true);

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ProductSummary() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * ID of financial instrument
     *
     * @return the value
     */
    public long clobInstrumentInstrumentId() {
        return Codec.getIntLE(buffer, offset + CLOB_INSTRUMENT_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market model type
     *
     * @return the value, or null when the protocol declares none for {@link #clobInstrumentMarketModelTypeRaw()}
     */
    public MarketModelType clobInstrumentMarketModelType() {
        return MarketModelType.get(clobInstrumentMarketModelTypeRaw());
    }

    /**
     * Market model type
     *
     * @return the value as it was sent
     */
    public short clobInstrumentMarketModelTypeRaw() {
        return (short) (buffer.getByte(offset + CLOB_INSTRUMENT_MARKET_MODEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Last Traded Price (LTP)
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_LAST_TRADED_PRICE_DECIMALS
     */
    public long clobInstrumentLastTradedPrice() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_LAST_TRADED_PRICE_OFFSET);
    }

    /**
     * Closing Price (CP)
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_CLOSING_PRICE_DECIMALS
     */
    public long clobInstrumentClosingPrice() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_CLOSING_PRICE_OFFSET);
    }

    /**
     * Closing Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #clobInstrumentClosingPriceTypeRaw()}
     */
    public ClosingPriceType clobInstrumentClosingPriceType() {
        return ClosingPriceType.get(clobInstrumentClosingPriceTypeRaw());
    }

    /**
     * Closing Price Type
     *
     * @return the value as it was sent
     */
    public short clobInstrumentClosingPriceTypeRaw() {
        return (short) (buffer.getByte(offset + CLOB_INSTRUMENT_CLOSING_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Adjusted Closing Price (ACP)
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_ADJUSTED_CLOSING_PRICE_DECIMALS
     */
    public long clobInstrumentAdjustedClosingPrice() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_ADJUSTED_CLOSING_PRICE_OFFSET);
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value, or null when the protocol declares none for {@link #clobInstrumentAdjustedClosingPriceReasonRaw()}
     */
    public AdjustedClosingPriceReason clobInstrumentAdjustedClosingPriceReason() {
        return AdjustedClosingPriceReason.get(clobInstrumentAdjustedClosingPriceReasonRaw());
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value as it was sent
     */
    public short clobInstrumentAdjustedClosingPriceReasonRaw() {
        return (short) (buffer.getByte(offset + CLOB_INSTRUMENT_ADJUSTED_CLOSING_PRICE_REASON_OFFSET) & 0xFF);
    }

    /**
     * Percentage change
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_PCT_CHANGE_DECIMALS
     */
    public long clobInstrumentPctChange() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_PCT_CHANGE_OFFSET);
    }

    /**
     * Volume-weighted average price
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_VWAP_DECIMALS
     */
    public long clobInstrumentVwap() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_VWAP_OFFSET);
    }

    /**
     * Total number of transactions
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clobInstrumentNoTrades() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_NO_TRADES_OFFSET);
    }

    /**
     * Total transaction volume
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clobInstrumentTotalVolume() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Total transaction value
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_TOTAL_VALUE_DECIMALS
     */
    public long clobInstrumentTotalValue() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_TOTAL_VALUE_OFFSET);
    }

    /**
     * The price of the first trade on the current trading day
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_OPENING_PRICE_DECIMALS
     */
    public long clobInstrumentOpeningPrice() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_OPENING_PRICE_OFFSET);
    }

    /**
     * Highest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_MAX_PRICE_DECIMALS
     */
    public long clobInstrumentMaxPrice() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_MAX_PRICE_OFFSET);
    }

    /**
     * Lowest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_MIN_PRICE_DECIMALS
     */
    public long clobInstrumentMinPrice() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_MIN_PRICE_OFFSET);
    }

    /**
     * Settlement price
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_SETTLEMENT_PRICE_DECIMALS
     */
    public long clobInstrumentSettlementPrice() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Settlement value
     *
     * @return the raw integer, the value times ten to the power of CLOB_INSTRUMENT_SETTLEMENT_VALUE_DECIMALS
     */
    public long clobInstrumentSettlementValue() {
        return Codec.getLongLE(buffer, offset + CLOB_INSTRUMENT_SETTLEMENT_VALUE_OFFSET);
    }

    /**
     * End of trading date
     *
     * @return the value
     */
    public long clobInstrumentEndTradingDate() {
        return Codec.getIntLE(buffer, offset + CLOB_INSTRUMENT_END_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The date of execution of the last trade for the given instrument
     *
     * @return the value
     */
    public long clobInstrumentLastTradeDate() {
        return Codec.getIntLE(buffer, offset + CLOB_INSTRUMENT_LAST_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of financial instrument
     *
     * @return the value
     */
    public long crossInstrumentInstrumentId() {
        return Codec.getIntLE(buffer, offset + CROSS_INSTRUMENT_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market model type
     *
     * @return the value, or null when the protocol declares none for {@link #crossInstrumentMarketModelTypeRaw()}
     */
    public MarketModelType crossInstrumentMarketModelType() {
        return MarketModelType.get(crossInstrumentMarketModelTypeRaw());
    }

    /**
     * Market model type
     *
     * @return the value as it was sent
     */
    public short crossInstrumentMarketModelTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_INSTRUMENT_MARKET_MODEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Last Traded Price (LTP)
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_LAST_TRADED_PRICE_DECIMALS
     */
    public long crossInstrumentLastTradedPrice() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_LAST_TRADED_PRICE_OFFSET);
    }

    /**
     * Closing Price (CP)
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_CLOSING_PRICE_DECIMALS
     */
    public long crossInstrumentClosingPrice() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_CLOSING_PRICE_OFFSET);
    }

    /**
     * Closing Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #crossInstrumentClosingPriceTypeRaw()}
     */
    public ClosingPriceType crossInstrumentClosingPriceType() {
        return ClosingPriceType.get(crossInstrumentClosingPriceTypeRaw());
    }

    /**
     * Closing Price Type
     *
     * @return the value as it was sent
     */
    public short crossInstrumentClosingPriceTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_INSTRUMENT_CLOSING_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Adjusted Closing Price (ACP)
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_ADJUSTED_CLOSING_PRICE_DECIMALS
     */
    public long crossInstrumentAdjustedClosingPrice() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_ADJUSTED_CLOSING_PRICE_OFFSET);
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value, or null when the protocol declares none for {@link #crossInstrumentAdjustedClosingPriceReasonRaw()}
     */
    public AdjustedClosingPriceReason crossInstrumentAdjustedClosingPriceReason() {
        return AdjustedClosingPriceReason.get(crossInstrumentAdjustedClosingPriceReasonRaw());
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value as it was sent
     */
    public short crossInstrumentAdjustedClosingPriceReasonRaw() {
        return (short) (buffer.getByte(offset + CROSS_INSTRUMENT_ADJUSTED_CLOSING_PRICE_REASON_OFFSET) & 0xFF);
    }

    /**
     * Percentage change
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_PCT_CHANGE_DECIMALS
     */
    public long crossInstrumentPctChange() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_PCT_CHANGE_OFFSET);
    }

    /**
     * Volume-weighted average price
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_VWAP_DECIMALS
     */
    public long crossInstrumentVwap() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_VWAP_OFFSET);
    }

    /**
     * Total number of transactions
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossInstrumentNoTrades() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_NO_TRADES_OFFSET);
    }

    /**
     * Total transaction volume
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossInstrumentTotalVolume() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Total transaction value
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_TOTAL_VALUE_DECIMALS
     */
    public long crossInstrumentTotalValue() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_TOTAL_VALUE_OFFSET);
    }

    /**
     * The price of the first trade on the current trading day
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_OPENING_PRICE_DECIMALS
     */
    public long crossInstrumentOpeningPrice() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_OPENING_PRICE_OFFSET);
    }

    /**
     * Highest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_MAX_PRICE_DECIMALS
     */
    public long crossInstrumentMaxPrice() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_MAX_PRICE_OFFSET);
    }

    /**
     * Lowest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_MIN_PRICE_DECIMALS
     */
    public long crossInstrumentMinPrice() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_MIN_PRICE_OFFSET);
    }

    /**
     * Settlement price
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_SETTLEMENT_PRICE_DECIMALS
     */
    public long crossInstrumentSettlementPrice() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Settlement value
     *
     * @return the raw integer, the value times ten to the power of CROSS_INSTRUMENT_SETTLEMENT_VALUE_DECIMALS
     */
    public long crossInstrumentSettlementValue() {
        return Codec.getLongLE(buffer, offset + CROSS_INSTRUMENT_SETTLEMENT_VALUE_OFFSET);
    }

    /**
     * End of trading date
     *
     * @return the value
     */
    public long crossInstrumentEndTradingDate() {
        return Codec.getIntLE(buffer, offset + CROSS_INSTRUMENT_END_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The date of execution of the last trade for the given instrument
     *
     * @return the value
     */
    public long crossInstrumentLastTradeDate() {
        return Codec.getIntLE(buffer, offset + CROSS_INSTRUMENT_LAST_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of financial instrument
     *
     * @return the value
     */
    public long blockInstrumentInstrumentId() {
        return Codec.getIntLE(buffer, offset + BLOCK_INSTRUMENT_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market model type
     *
     * @return the value, or null when the protocol declares none for {@link #blockInstrumentMarketModelTypeRaw()}
     */
    public MarketModelType blockInstrumentMarketModelType() {
        return MarketModelType.get(blockInstrumentMarketModelTypeRaw());
    }

    /**
     * Market model type
     *
     * @return the value as it was sent
     */
    public short blockInstrumentMarketModelTypeRaw() {
        return (short) (buffer.getByte(offset + BLOCK_INSTRUMENT_MARKET_MODEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Last Traded Price (LTP)
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_LAST_TRADED_PRICE_DECIMALS
     */
    public long blockInstrumentLastTradedPrice() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_LAST_TRADED_PRICE_OFFSET);
    }

    /**
     * Closing Price (CP)
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_CLOSING_PRICE_DECIMALS
     */
    public long blockInstrumentClosingPrice() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_CLOSING_PRICE_OFFSET);
    }

    /**
     * Closing Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #blockInstrumentClosingPriceTypeRaw()}
     */
    public ClosingPriceType blockInstrumentClosingPriceType() {
        return ClosingPriceType.get(blockInstrumentClosingPriceTypeRaw());
    }

    /**
     * Closing Price Type
     *
     * @return the value as it was sent
     */
    public short blockInstrumentClosingPriceTypeRaw() {
        return (short) (buffer.getByte(offset + BLOCK_INSTRUMENT_CLOSING_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Adjusted Closing Price (ACP)
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_ADJUSTED_CLOSING_PRICE_DECIMALS
     */
    public long blockInstrumentAdjustedClosingPrice() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_ADJUSTED_CLOSING_PRICE_OFFSET);
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value, or null when the protocol declares none for {@link #blockInstrumentAdjustedClosingPriceReasonRaw()}
     */
    public AdjustedClosingPriceReason blockInstrumentAdjustedClosingPriceReason() {
        return AdjustedClosingPriceReason.get(blockInstrumentAdjustedClosingPriceReasonRaw());
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value as it was sent
     */
    public short blockInstrumentAdjustedClosingPriceReasonRaw() {
        return (short) (buffer.getByte(offset + BLOCK_INSTRUMENT_ADJUSTED_CLOSING_PRICE_REASON_OFFSET) & 0xFF);
    }

    /**
     * Percentage change
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_PCT_CHANGE_DECIMALS
     */
    public long blockInstrumentPctChange() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_PCT_CHANGE_OFFSET);
    }

    /**
     * Volume-weighted average price
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_VWAP_DECIMALS
     */
    public long blockInstrumentVwap() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_VWAP_OFFSET);
    }

    /**
     * Total number of transactions
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long blockInstrumentNoTrades() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_NO_TRADES_OFFSET);
    }

    /**
     * Total transaction volume
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long blockInstrumentTotalVolume() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Total transaction value
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_TOTAL_VALUE_DECIMALS
     */
    public long blockInstrumentTotalValue() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_TOTAL_VALUE_OFFSET);
    }

    /**
     * The price of the first trade on the current trading day
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_OPENING_PRICE_DECIMALS
     */
    public long blockInstrumentOpeningPrice() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_OPENING_PRICE_OFFSET);
    }

    /**
     * Highest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_MAX_PRICE_DECIMALS
     */
    public long blockInstrumentMaxPrice() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_MAX_PRICE_OFFSET);
    }

    /**
     * Lowest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_MIN_PRICE_DECIMALS
     */
    public long blockInstrumentMinPrice() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_MIN_PRICE_OFFSET);
    }

    /**
     * Settlement price
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_SETTLEMENT_PRICE_DECIMALS
     */
    public long blockInstrumentSettlementPrice() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Settlement value
     *
     * @return the raw integer, the value times ten to the power of BLOCK_INSTRUMENT_SETTLEMENT_VALUE_DECIMALS
     */
    public long blockInstrumentSettlementValue() {
        return Codec.getLongLE(buffer, offset + BLOCK_INSTRUMENT_SETTLEMENT_VALUE_OFFSET);
    }

    /**
     * End of trading date
     *
     * @return the value
     */
    public long blockInstrumentEndTradingDate() {
        return Codec.getIntLE(buffer, offset + BLOCK_INSTRUMENT_END_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The date of execution of the last trade for the given instrument
     *
     * @return the value
     */
    public long blockInstrumentLastTradeDate() {
        return Codec.getIntLE(buffer, offset + BLOCK_INSTRUMENT_LAST_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of financial instrument
     *
     * @return the value
     */
    public long hybridInstrumentInstrumentId() {
        return Codec.getIntLE(buffer, offset + HYBRID_INSTRUMENT_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market model type
     *
     * @return the value, or null when the protocol declares none for {@link #hybridInstrumentMarketModelTypeRaw()}
     */
    public MarketModelType hybridInstrumentMarketModelType() {
        return MarketModelType.get(hybridInstrumentMarketModelTypeRaw());
    }

    /**
     * Market model type
     *
     * @return the value as it was sent
     */
    public short hybridInstrumentMarketModelTypeRaw() {
        return (short) (buffer.getByte(offset + HYBRID_INSTRUMENT_MARKET_MODEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Last Traded Price (LTP)
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_LAST_TRADED_PRICE_DECIMALS
     */
    public long hybridInstrumentLastTradedPrice() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_LAST_TRADED_PRICE_OFFSET);
    }

    /**
     * Closing Price (CP)
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_CLOSING_PRICE_DECIMALS
     */
    public long hybridInstrumentClosingPrice() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_CLOSING_PRICE_OFFSET);
    }

    /**
     * Closing Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #hybridInstrumentClosingPriceTypeRaw()}
     */
    public ClosingPriceType hybridInstrumentClosingPriceType() {
        return ClosingPriceType.get(hybridInstrumentClosingPriceTypeRaw());
    }

    /**
     * Closing Price Type
     *
     * @return the value as it was sent
     */
    public short hybridInstrumentClosingPriceTypeRaw() {
        return (short) (buffer.getByte(offset + HYBRID_INSTRUMENT_CLOSING_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Adjusted Closing Price (ACP)
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_ADJUSTED_CLOSING_PRICE_DECIMALS
     */
    public long hybridInstrumentAdjustedClosingPrice() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_ADJUSTED_CLOSING_PRICE_OFFSET);
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value, or null when the protocol declares none for {@link #hybridInstrumentAdjustedClosingPriceReasonRaw()}
     */
    public AdjustedClosingPriceReason hybridInstrumentAdjustedClosingPriceReason() {
        return AdjustedClosingPriceReason.get(hybridInstrumentAdjustedClosingPriceReasonRaw());
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value as it was sent
     */
    public short hybridInstrumentAdjustedClosingPriceReasonRaw() {
        return (short) (buffer.getByte(offset + HYBRID_INSTRUMENT_ADJUSTED_CLOSING_PRICE_REASON_OFFSET) & 0xFF);
    }

    /**
     * Percentage change
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_PCT_CHANGE_DECIMALS
     */
    public long hybridInstrumentPctChange() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_PCT_CHANGE_OFFSET);
    }

    /**
     * Volume-weighted average price
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_VWAP_DECIMALS
     */
    public long hybridInstrumentVwap() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_VWAP_OFFSET);
    }

    /**
     * Total number of transactions
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long hybridInstrumentNoTrades() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_NO_TRADES_OFFSET);
    }

    /**
     * Total transaction volume
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long hybridInstrumentTotalVolume() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Total transaction value
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_TOTAL_VALUE_DECIMALS
     */
    public long hybridInstrumentTotalValue() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_TOTAL_VALUE_OFFSET);
    }

    /**
     * The price of the first trade on the current trading day
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_OPENING_PRICE_DECIMALS
     */
    public long hybridInstrumentOpeningPrice() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_OPENING_PRICE_OFFSET);
    }

    /**
     * Highest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_MAX_PRICE_DECIMALS
     */
    public long hybridInstrumentMaxPrice() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_MAX_PRICE_OFFSET);
    }

    /**
     * Lowest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_MIN_PRICE_DECIMALS
     */
    public long hybridInstrumentMinPrice() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_MIN_PRICE_OFFSET);
    }

    /**
     * Settlement price
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_SETTLEMENT_PRICE_DECIMALS
     */
    public long hybridInstrumentSettlementPrice() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Settlement value
     *
     * @return the raw integer, the value times ten to the power of HYBRID_INSTRUMENT_SETTLEMENT_VALUE_DECIMALS
     */
    public long hybridInstrumentSettlementValue() {
        return Codec.getLongLE(buffer, offset + HYBRID_INSTRUMENT_SETTLEMENT_VALUE_OFFSET);
    }

    /**
     * End of trading date
     *
     * @return the value
     */
    public long hybridInstrumentEndTradingDate() {
        return Codec.getIntLE(buffer, offset + HYBRID_INSTRUMENT_END_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The date of execution of the last trade for the given instrument
     *
     * @return the value
     */
    public long hybridInstrumentLastTradeDate() {
        return Codec.getIntLE(buffer, offset + HYBRID_INSTRUMENT_LAST_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Product identification type
     *
     * @return the value, or null when the protocol declares none for {@link #productIdentificationTypeRaw()}
     */
    public ProductIdentificationType productIdentificationType() {
        return ProductIdentificationType.get(productIdentificationTypeRaw());
    }

    /**
     * Product identification type
     *
     * @return the value as it was sent
     */
    public short productIdentificationTypeRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_IDENTIFICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Product identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productIdentification() {
        return productIdentificationView.wrap(buffer, offset + PRODUCT_IDENTIFICATION_OFFSET);
    }

    /**
     * Reference to financial product definition
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Accumulated interest on the bonds or for mortgage-backed bonds on the day of settling the transaction
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_INTEREST_DECIMALS
     */
    public long accumulatedInterest() {
        return Codec.getLongLE(buffer, offset + ACCUMULATED_INTEREST_OFFSET);
    }

    /**
     * Interest rate is determined on the basis of WIBOR/WIBID/WIRON rates for each expiration date of options and futures
     *
     * @return the raw integer, the value times ten to the power of INTEREST_RATE_DECIMALS
     */
    public long interestRate() {
        return Codec.getLongLE(buffer, offset + INTEREST_RATE_OFFSET);
    }

    /**
     * Trading currency (e.g
     *
     * @return the value, or null when the protocol declares none for {@link #currencyRaw()}
     */
    public Currency currency() {
        return Currency.get(currencyRaw());
    }

    /**
     * Trading currency (e.g
     *
     * @return the value as it was sent
     */
    public int currencyRaw() {
        return Codec.getShortLE(buffer, offset + CURRENCY_OFFSET) & 0xFFFF;
    }

    /**
     * Stock Exchange session date
     *
     * @return the value
     */
    public long sessionDate() {
        return Codec.getIntLE(buffer, offset + SESSION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The field comprises the trading value expressed in trading currency
     *
     * @return the raw integer, the value times ten to the power of TRADING_VALUE_CURRENCY_DECIMALS
     */
    public long tradingValueCurrency() {
        return Codec.getLongLE(buffer, offset + TRADING_VALUE_CURRENCY_OFFSET);
    }

    /**
     * Instrument status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Instrument status
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * Defines the sector of the economy that the company belongs to
     *
     * @return the value
     */
    public int sector() {
        return Codec.getShortLE(buffer, offset + SECTOR_OFFSET) & 0xFFFF;
    }

    /**
     * Defines the market the instrument belongs to
     *
     * @return the value
     */
    public short market() {
        return (short) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * The field contains the direction of the percentage change in the instrument closing price from the current session in relation to the reference price
     *
     * @return the value, or null when the protocol declares none for {@link #markerPriceChangeRaw()}
     */
    public MarkerPriceChange markerPriceChange() {
        return MarkerPriceChange.get(markerPriceChangeRaw());
    }

    /**
     * The field contains the direction of the percentage change in the instrument closing price from the current session in relation to the reference price
     *
     * @return the value as it was sent
     */
    public short markerPriceChangeRaw() {
        return (short) (buffer.getByte(offset + MARKER_PRICE_CHANGE_OFFSET) & 0xFF);
    }

    /**
     * The positive field value (true) informs if the company was qualified to Lower Liquidity Space
     *
     * @return the value
     */
    public short lowerLiquidity() {
        return (short) (buffer.getByte(offset + LOWER_LIQUIDITY_OFFSET) & 0xFF);
    }

    /**
     * Instrument multiplier
     *
     * @return the raw integer, the value times ten to the power of PRODUCT_SUMMARY_MULTIPLIER_DECIMALS
     */
    public long productSummaryMultiplier() {
        return Codec.getLongLE(buffer, offset + PRODUCT_SUMMARY_MULTIPLIER_OFFSET);
    }

    /**
     * Dividend rate for the company is given on the basis of dividends paid by companies being the base instrument for futures and options
     *
     * @return the raw integer, the value times ten to the power of DIVIDEND_RATE_DECIMALS
     */
    public long dividendRate() {
        return Codec.getLongLE(buffer, offset + DIVIDEND_RATE_OFFSET);
    }

    /**
     * Value of Delta indicator from the current session
     *
     * @return the raw integer, the value times ten to the power of DELTA_DECIMALS
     */
    public long delta() {
        return Codec.getLongLE(buffer, offset + DELTA_OFFSET);
    }

    /**
     * Value of Gamma indicator from the current session
     *
     * @return the raw integer, the value times ten to the power of GAMMA_DECIMALS
     */
    public long gamma() {
        return Codec.getLongLE(buffer, offset + GAMMA_OFFSET);
    }

    /**
     * Value of Rho indicator from the current session
     *
     * @return the raw integer, the value times ten to the power of RHO_DECIMALS
     */
    public long rho() {
        return Codec.getLongLE(buffer, offset + RHO_OFFSET);
    }

    /**
     * Value of Theta indicator from the current session
     *
     * @return the raw integer, the value times ten to the power of THETA_DECIMALS
     */
    public long theta() {
        return Codec.getLongLE(buffer, offset + THETA_OFFSET);
    }

    /**
     * Value of Vega indicator from the current session
     *
     * @return the raw integer, the value times ten to the power of VEGA_DECIMALS
     */
    public long vega() {
        return Codec.getLongLE(buffer, offset + VEGA_OFFSET);
    }

    /**
     * Volatility is calculated according to algorithm worked out by the WSE
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongLE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * Option product strike price
     *
     * @return the raw integer, the value times ten to the power of OPTIONS_STRIKE_PRICE_DECIMALS
     */
    public long optionsStrikePrice() {
        return Codec.getLongLE(buffer, offset + OPTIONS_STRIKE_PRICE_OFFSET);
    }

    /**
     * The positive field value (true) informs that the instruments are traded the first time after determining the right to dividend
     *
     * @return the value
     */
    public short dividend() {
        return (short) (buffer.getByte(offset + DIVIDEND_OFFSET) & 0xFF);
    }

    /**
     * The positive field value (true) informs that the instruments are traded the first time after determining the subscription right
     *
     * @return the value
     */
    public short subscriptionRight() {
        return (short) (buffer.getByte(offset + SUBSCRIPTION_RIGHT_OFFSET) & 0xFF);
    }

    /**
     * The positive field value (true) informs that the instruments are traded the first time after determining the interim dividend right
     *
     * @return the value
     */
    public short interimDividendRight() {
        return (short) (buffer.getByte(offset + INTERIM_DIVIDEND_RIGHT_OFFSET) & 0xFF);
    }

    /**
     * The positive field value (true) informs that the instruments are traded the first time after the change of the nominal value of shares
     *
     * @return the value
     */
    public short split() {
        return (short) (buffer.getByte(offset + SPLIT_OFFSET) & 0xFF);
    }

    /**
     * The field informing about the system of listing the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #quotationSystemRaw()}
     */
    public QuotationSystem quotationSystem() {
        return QuotationSystem.get(quotationSystemRaw());
    }

    /**
     * The field informing about the system of listing the instrument
     *
     * @return the value as it was sent
     */
    public short quotationSystemRaw() {
        return (short) (buffer.getByte(offset + QUOTATION_SYSTEM_OFFSET) & 0xFF);
    }

    /**
     * The field informs if the company entered to Liquidity Support Programme
     *
     * @return the value
     */
    public short liquiditySupportPge() {
        return (short) (buffer.getByte(offset + LIQUIDITY_SUPPORT_PGE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clobInstrumentInstrumentId=").append(clobInstrumentInstrumentId());
        MarketModelType clobInstrumentMarketModelType = clobInstrumentMarketModelType();
        if (clobInstrumentMarketModelType == null) {
            builder.append(", clobInstrumentMarketModelType=").append(clobInstrumentMarketModelTypeRaw());
        }
        else {
            builder.append(", clobInstrumentMarketModelType=").append(clobInstrumentMarketModelType.name());
        }
        builder.append(", clobInstrumentLastTradedPrice=").append(clobInstrumentLastTradedPrice());
        builder.append(", clobInstrumentClosingPrice=").append(clobInstrumentClosingPrice());
        ClosingPriceType clobInstrumentClosingPriceType = clobInstrumentClosingPriceType();
        if (clobInstrumentClosingPriceType == null) {
            builder.append(", clobInstrumentClosingPriceType=").append(clobInstrumentClosingPriceTypeRaw());
        }
        else {
            builder.append(", clobInstrumentClosingPriceType=").append(clobInstrumentClosingPriceType.name());
        }
        builder.append(", clobInstrumentAdjustedClosingPrice=").append(clobInstrumentAdjustedClosingPrice());
        AdjustedClosingPriceReason clobInstrumentAdjustedClosingPriceReason = clobInstrumentAdjustedClosingPriceReason();
        if (clobInstrumentAdjustedClosingPriceReason == null) {
            builder.append(", clobInstrumentAdjustedClosingPriceReason=").append(clobInstrumentAdjustedClosingPriceReasonRaw());
        }
        else {
            builder.append(", clobInstrumentAdjustedClosingPriceReason=").append(clobInstrumentAdjustedClosingPriceReason.name());
        }
        builder.append(", clobInstrumentPctChange=").append(clobInstrumentPctChange());
        builder.append(", clobInstrumentVwap=").append(clobInstrumentVwap());
        builder.append(", clobInstrumentNoTrades=").append(Long.toUnsignedString(clobInstrumentNoTrades()));
        builder.append(", clobInstrumentTotalVolume=").append(Long.toUnsignedString(clobInstrumentTotalVolume()));
        builder.append(", clobInstrumentTotalValue=").append(clobInstrumentTotalValue());
        builder.append(", clobInstrumentOpeningPrice=").append(clobInstrumentOpeningPrice());
        builder.append(", clobInstrumentMaxPrice=").append(clobInstrumentMaxPrice());
        builder.append(", clobInstrumentMinPrice=").append(clobInstrumentMinPrice());
        builder.append(", clobInstrumentSettlementPrice=").append(clobInstrumentSettlementPrice());
        builder.append(", clobInstrumentSettlementValue=").append(clobInstrumentSettlementValue());
        builder.append(", clobInstrumentEndTradingDate=").append(clobInstrumentEndTradingDate());
        builder.append(", clobInstrumentLastTradeDate=").append(clobInstrumentLastTradeDate());
        builder.append(", crossInstrumentInstrumentId=").append(crossInstrumentInstrumentId());
        MarketModelType crossInstrumentMarketModelType = crossInstrumentMarketModelType();
        if (crossInstrumentMarketModelType == null) {
            builder.append(", crossInstrumentMarketModelType=").append(crossInstrumentMarketModelTypeRaw());
        }
        else {
            builder.append(", crossInstrumentMarketModelType=").append(crossInstrumentMarketModelType.name());
        }
        builder.append(", crossInstrumentLastTradedPrice=").append(crossInstrumentLastTradedPrice());
        builder.append(", crossInstrumentClosingPrice=").append(crossInstrumentClosingPrice());
        ClosingPriceType crossInstrumentClosingPriceType = crossInstrumentClosingPriceType();
        if (crossInstrumentClosingPriceType == null) {
            builder.append(", crossInstrumentClosingPriceType=").append(crossInstrumentClosingPriceTypeRaw());
        }
        else {
            builder.append(", crossInstrumentClosingPriceType=").append(crossInstrumentClosingPriceType.name());
        }
        builder.append(", crossInstrumentAdjustedClosingPrice=").append(crossInstrumentAdjustedClosingPrice());
        AdjustedClosingPriceReason crossInstrumentAdjustedClosingPriceReason = crossInstrumentAdjustedClosingPriceReason();
        if (crossInstrumentAdjustedClosingPriceReason == null) {
            builder.append(", crossInstrumentAdjustedClosingPriceReason=").append(crossInstrumentAdjustedClosingPriceReasonRaw());
        }
        else {
            builder.append(", crossInstrumentAdjustedClosingPriceReason=").append(crossInstrumentAdjustedClosingPriceReason.name());
        }
        builder.append(", crossInstrumentPctChange=").append(crossInstrumentPctChange());
        builder.append(", crossInstrumentVwap=").append(crossInstrumentVwap());
        builder.append(", crossInstrumentNoTrades=").append(Long.toUnsignedString(crossInstrumentNoTrades()));
        builder.append(", crossInstrumentTotalVolume=").append(Long.toUnsignedString(crossInstrumentTotalVolume()));
        builder.append(", crossInstrumentTotalValue=").append(crossInstrumentTotalValue());
        builder.append(", crossInstrumentOpeningPrice=").append(crossInstrumentOpeningPrice());
        builder.append(", crossInstrumentMaxPrice=").append(crossInstrumentMaxPrice());
        builder.append(", crossInstrumentMinPrice=").append(crossInstrumentMinPrice());
        builder.append(", crossInstrumentSettlementPrice=").append(crossInstrumentSettlementPrice());
        builder.append(", crossInstrumentSettlementValue=").append(crossInstrumentSettlementValue());
        builder.append(", crossInstrumentEndTradingDate=").append(crossInstrumentEndTradingDate());
        builder.append(", crossInstrumentLastTradeDate=").append(crossInstrumentLastTradeDate());
        builder.append(", blockInstrumentInstrumentId=").append(blockInstrumentInstrumentId());
        MarketModelType blockInstrumentMarketModelType = blockInstrumentMarketModelType();
        if (blockInstrumentMarketModelType == null) {
            builder.append(", blockInstrumentMarketModelType=").append(blockInstrumentMarketModelTypeRaw());
        }
        else {
            builder.append(", blockInstrumentMarketModelType=").append(blockInstrumentMarketModelType.name());
        }
        builder.append(", blockInstrumentLastTradedPrice=").append(blockInstrumentLastTradedPrice());
        builder.append(", blockInstrumentClosingPrice=").append(blockInstrumentClosingPrice());
        ClosingPriceType blockInstrumentClosingPriceType = blockInstrumentClosingPriceType();
        if (blockInstrumentClosingPriceType == null) {
            builder.append(", blockInstrumentClosingPriceType=").append(blockInstrumentClosingPriceTypeRaw());
        }
        else {
            builder.append(", blockInstrumentClosingPriceType=").append(blockInstrumentClosingPriceType.name());
        }
        builder.append(", blockInstrumentAdjustedClosingPrice=").append(blockInstrumentAdjustedClosingPrice());
        AdjustedClosingPriceReason blockInstrumentAdjustedClosingPriceReason = blockInstrumentAdjustedClosingPriceReason();
        if (blockInstrumentAdjustedClosingPriceReason == null) {
            builder.append(", blockInstrumentAdjustedClosingPriceReason=").append(blockInstrumentAdjustedClosingPriceReasonRaw());
        }
        else {
            builder.append(", blockInstrumentAdjustedClosingPriceReason=").append(blockInstrumentAdjustedClosingPriceReason.name());
        }
        builder.append(", blockInstrumentPctChange=").append(blockInstrumentPctChange());
        builder.append(", blockInstrumentVwap=").append(blockInstrumentVwap());
        builder.append(", blockInstrumentNoTrades=").append(Long.toUnsignedString(blockInstrumentNoTrades()));
        builder.append(", blockInstrumentTotalVolume=").append(Long.toUnsignedString(blockInstrumentTotalVolume()));
        builder.append(", blockInstrumentTotalValue=").append(blockInstrumentTotalValue());
        builder.append(", blockInstrumentOpeningPrice=").append(blockInstrumentOpeningPrice());
        builder.append(", blockInstrumentMaxPrice=").append(blockInstrumentMaxPrice());
        builder.append(", blockInstrumentMinPrice=").append(blockInstrumentMinPrice());
        builder.append(", blockInstrumentSettlementPrice=").append(blockInstrumentSettlementPrice());
        builder.append(", blockInstrumentSettlementValue=").append(blockInstrumentSettlementValue());
        builder.append(", blockInstrumentEndTradingDate=").append(blockInstrumentEndTradingDate());
        builder.append(", blockInstrumentLastTradeDate=").append(blockInstrumentLastTradeDate());
        builder.append(", hybridInstrumentInstrumentId=").append(hybridInstrumentInstrumentId());
        MarketModelType hybridInstrumentMarketModelType = hybridInstrumentMarketModelType();
        if (hybridInstrumentMarketModelType == null) {
            builder.append(", hybridInstrumentMarketModelType=").append(hybridInstrumentMarketModelTypeRaw());
        }
        else {
            builder.append(", hybridInstrumentMarketModelType=").append(hybridInstrumentMarketModelType.name());
        }
        builder.append(", hybridInstrumentLastTradedPrice=").append(hybridInstrumentLastTradedPrice());
        builder.append(", hybridInstrumentClosingPrice=").append(hybridInstrumentClosingPrice());
        ClosingPriceType hybridInstrumentClosingPriceType = hybridInstrumentClosingPriceType();
        if (hybridInstrumentClosingPriceType == null) {
            builder.append(", hybridInstrumentClosingPriceType=").append(hybridInstrumentClosingPriceTypeRaw());
        }
        else {
            builder.append(", hybridInstrumentClosingPriceType=").append(hybridInstrumentClosingPriceType.name());
        }
        builder.append(", hybridInstrumentAdjustedClosingPrice=").append(hybridInstrumentAdjustedClosingPrice());
        AdjustedClosingPriceReason hybridInstrumentAdjustedClosingPriceReason = hybridInstrumentAdjustedClosingPriceReason();
        if (hybridInstrumentAdjustedClosingPriceReason == null) {
            builder.append(", hybridInstrumentAdjustedClosingPriceReason=").append(hybridInstrumentAdjustedClosingPriceReasonRaw());
        }
        else {
            builder.append(", hybridInstrumentAdjustedClosingPriceReason=").append(hybridInstrumentAdjustedClosingPriceReason.name());
        }
        builder.append(", hybridInstrumentPctChange=").append(hybridInstrumentPctChange());
        builder.append(", hybridInstrumentVwap=").append(hybridInstrumentVwap());
        builder.append(", hybridInstrumentNoTrades=").append(Long.toUnsignedString(hybridInstrumentNoTrades()));
        builder.append(", hybridInstrumentTotalVolume=").append(Long.toUnsignedString(hybridInstrumentTotalVolume()));
        builder.append(", hybridInstrumentTotalValue=").append(hybridInstrumentTotalValue());
        builder.append(", hybridInstrumentOpeningPrice=").append(hybridInstrumentOpeningPrice());
        builder.append(", hybridInstrumentMaxPrice=").append(hybridInstrumentMaxPrice());
        builder.append(", hybridInstrumentMinPrice=").append(hybridInstrumentMinPrice());
        builder.append(", hybridInstrumentSettlementPrice=").append(hybridInstrumentSettlementPrice());
        builder.append(", hybridInstrumentSettlementValue=").append(hybridInstrumentSettlementValue());
        builder.append(", hybridInstrumentEndTradingDate=").append(hybridInstrumentEndTradingDate());
        builder.append(", hybridInstrumentLastTradeDate=").append(hybridInstrumentLastTradeDate());
        ProductIdentificationType productIdentificationType = productIdentificationType();
        if (productIdentificationType == null) {
            builder.append(", productIdentificationType=").append(productIdentificationTypeRaw());
        }
        else {
            builder.append(", productIdentificationType=").append(productIdentificationType.name());
        }
        builder.append(", productIdentification=").append(productIdentification());
        builder.append(", productId=").append(productId());
        builder.append(", mic=").append(mic());
        builder.append(", accumulatedInterest=").append(accumulatedInterest());
        builder.append(", interestRate=").append(interestRate());
        Currency currency = currency();
        if (currency == null) {
            builder.append(", currency=").append(currencyRaw());
        }
        else {
            builder.append(", currency=").append(currency.name());
        }
        builder.append(", sessionDate=").append(sessionDate());
        builder.append(", tradingValueCurrency=").append(tradingValueCurrency());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        builder.append(", sector=").append(sector());
        builder.append(", market=").append(market());
        MarkerPriceChange markerPriceChange = markerPriceChange();
        if (markerPriceChange == null) {
            builder.append(", markerPriceChange=").append(markerPriceChangeRaw());
        }
        else {
            builder.append(", markerPriceChange=").append(markerPriceChange.name());
        }
        builder.append(", lowerLiquidity=").append(lowerLiquidity());
        builder.append(", productSummaryMultiplier=").append(productSummaryMultiplier());
        builder.append(", dividendRate=").append(dividendRate());
        builder.append(", delta=").append(delta());
        builder.append(", gamma=").append(gamma());
        builder.append(", rho=").append(rho());
        builder.append(", theta=").append(theta());
        builder.append(", vega=").append(vega());
        builder.append(", volatility=").append(volatility());
        builder.append(", optionsStrikePrice=").append(optionsStrikePrice());
        builder.append(", dividend=").append(dividend());
        builder.append(", subscriptionRight=").append(subscriptionRight());
        builder.append(", interimDividendRight=").append(interimDividendRight());
        builder.append(", split=").append(split());
        QuotationSystem quotationSystem = quotationSystem();
        if (quotationSystem == null) {
            builder.append(", quotationSystem=").append(quotationSystemRaw());
        }
        else {
            builder.append(", quotationSystem=").append(quotationSystem.name());
        }
        builder.append(", liquiditySupportPge=").append(liquiditySupportPge());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
