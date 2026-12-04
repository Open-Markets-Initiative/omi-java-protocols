package omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AccumulatedTradingValueLongField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AccumulatedTradingVolumeLongField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel1RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel1YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel2RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel2YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel3RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel3YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel4RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel4YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel5RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskLevel5YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel1RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel1YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel2RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel2YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel3RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel3YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel4RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel4YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel5RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeLevel5YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskPerTypeTotalRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AskTotalRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel1RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel1YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel2RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel2YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel3RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel3YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel4RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel4YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel5RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidLevel5YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel1RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel1YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel2RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel2YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel3RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel3YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel4RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel4YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel5RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeLevel5YieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidPerTypeTotalRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidTotalRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BoardIdField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BondYieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.OpeningPriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.ProcessingTimeOfTradingSystemField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.SessionIdField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.SettlementDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.TodaysHighField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.TodaysLowField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.TradingDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.TradingPriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.TradingValueField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.TradingVolumeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.YieldOpeningPriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.YieldTodaysHighField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.YieldTodaysLowField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.PrintOptions;

/**
 * Represents the BabyBondsOrderFilledPlusQuoteMessage message from the BondA protocol.
 *
 * <p>Baby Bonds Order Filled + Quote (IFMSRPD0030) — Bonds A SMB. Trade + 5-level quote with yields.</p>
 */
public final class BabyBondsOrderFilledPlusQuoteMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1058;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Baby Bonds Order Filled Plus Quote Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     */
    private final SessionIdField sessionId = new SessionIdField();

    /**
     * ISIN Code
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * HHMMSSuuuuuu
     */
    private final ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem = new ProcessingTimeOfTradingSystemField();

    /**
     * The price at which a security is currently selling in the market.
     */
    private final TradingPriceField tradingPrice = new TradingPriceField();

    /**
     * Trading volume
     */
    private final TradingVolumeField tradingVolume = new TradingVolumeField();

    /**
     * Trading date
     */
    private final TradingDateField tradingDate = new TradingDateField();

    /**
     * Trading value = Trading Price * Trading Volume
     */
    private final TradingValueField tradingValue = new TradingValueField();

    /**
     * Bond Yield
     */
    private final BondYieldField bondYield = new BondYieldField();

    /**
     * The first price that a security traded upon the opening of the regular session
     */
    private final OpeningPriceField openingPrice = new OpeningPriceField();

    /**
     * The highest price at which an issue traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
     */
    private final TodaysHighField todaysHigh = new TodaysHighField();

    /**
     * The lowest price or index at which an issue traded during the course of a day, week, month or year.
     */
    private final TodaysLowField todaysLow = new TodaysLowField();

    /**
     * A yield of an opening price
     */
    private final YieldOpeningPriceField yieldOpeningPrice = new YieldOpeningPriceField();

    /**
     * A yield of Today's high price
     */
    private final YieldTodaysHighField yieldTodaysHigh = new YieldTodaysHighField();

    /**
     * A yield of Today's low price
     */
    private final YieldTodaysLowField yieldTodaysLow = new YieldTodaysLowField();

    /**
     * Accumulated Trading Volume
     */
    private final AccumulatedTradingVolumeLongField accumulatedTradingVolumeLong = new AccumulatedTradingVolumeLongField();

    /**
     * Accumulated trading value Trading value=trading amount*trading price
     */
    private final AccumulatedTradingValueLongField accumulatedTradingValueLong = new AccumulatedTradingValueLongField();

    /**
     * The date when the buyer makes payment to the seller while the seller delivers the assets to the buyer.
     */
    private final SettlementDateField settlementDate = new SettlementDateField();

    /**
     * The best ask
     */
    private final AskLevel1PriceField askLevel1Price = new AskLevel1PriceField();

    /**
     * The best bid
     */
    private final BidLevel1PriceField bidLevel1Price = new BidLevel1PriceField();

    /**
     * The lowest ask remaining quantity
     */
    private final AskLevel1RemainingQuantityField askLevel1RemainingQuantity = new AskLevel1RemainingQuantityField();

    /**
     * The highest bid remaining quantity
     */
    private final BidLevel1RemainingQuantityField bidLevel1RemainingQuantity = new BidLevel1RemainingQuantityField();

    /**
     * Ask Level 1 Yield
     */
    private final AskLevel1YieldField askLevel1Yield = new AskLevel1YieldField();

    /**
     * Bid Level 1 Yield
     */
    private final BidLevel1YieldField bidLevel1Yield = new BidLevel1YieldField();

    /**
     * Ask per Type Level 1_price
     */
    private final AskPerTypeLevel1PriceField askPerTypeLevel1Price = new AskPerTypeLevel1PriceField();

    /**
     * Bid per Type Level 1_price
     */
    private final BidPerTypeLevel1PriceField bidPerTypeLevel1Price = new BidPerTypeLevel1PriceField();

    /**
     * Ask per Type Level 1_Remaining Quantity
     */
    private final AskPerTypeLevel1RemainingQuantityField askPerTypeLevel1RemainingQuantity = new AskPerTypeLevel1RemainingQuantityField();

    /**
     * Bid per Type Level1_Remaining Quantity
     */
    private final BidPerTypeLevel1RemainingQuantityField bidPerTypeLevel1RemainingQuantity = new BidPerTypeLevel1RemainingQuantityField();

    /**
     * Ask per Type Level 1_Yield
     */
    private final AskPerTypeLevel1YieldField askPerTypeLevel1Yield = new AskPerTypeLevel1YieldField();

    /**
     * Bid per Type Level 1_Yield
     */
    private final BidPerTypeLevel1YieldField bidPerTypeLevel1Yield = new BidPerTypeLevel1YieldField();

    /**
     * The second highest ask price
     */
    private final AskLevel2PriceField askLevel2Price = new AskLevel2PriceField();

    /**
     * The second lowest bid price
     */
    private final BidLevel2PriceField bidLevel2Price = new BidLevel2PriceField();

    /**
     * The second highest ask remaining quantity
     */
    private final AskLevel2RemainingQuantityField askLevel2RemainingQuantity = new AskLevel2RemainingQuantityField();

    /**
     * The second lowest bid remaining quantity
     */
    private final BidLevel2RemainingQuantityField bidLevel2RemainingQuantity = new BidLevel2RemainingQuantityField();

    /**
     * Ask Level 2 Yield
     */
    private final AskLevel2YieldField askLevel2Yield = new AskLevel2YieldField();

    /**
     * Bid Level 2 Yield
     */
    private final BidLevel2YieldField bidLevel2Yield = new BidLevel2YieldField();

    /**
     * Ask per Type Level 2_price
     */
    private final AskPerTypeLevel2PriceField askPerTypeLevel2Price = new AskPerTypeLevel2PriceField();

    /**
     * Bid per Type Level 2_price
     */
    private final BidPerTypeLevel2PriceField bidPerTypeLevel2Price = new BidPerTypeLevel2PriceField();

    /**
     * Ask per Type Level 2_Remaining Quantity
     */
    private final AskPerTypeLevel2RemainingQuantityField askPerTypeLevel2RemainingQuantity = new AskPerTypeLevel2RemainingQuantityField();

    /**
     * Bid per Type Level 2_Remaining Quantity
     */
    private final BidPerTypeLevel2RemainingQuantityField bidPerTypeLevel2RemainingQuantity = new BidPerTypeLevel2RemainingQuantityField();

    /**
     * Ask per Type Level 2_Yield
     */
    private final AskPerTypeLevel2YieldField askPerTypeLevel2Yield = new AskPerTypeLevel2YieldField();

    /**
     * Bid per Type Level 2_Yield
     */
    private final BidPerTypeLevel2YieldField bidPerTypeLevel2Yield = new BidPerTypeLevel2YieldField();

    /**
     * The third highest ask price
     */
    private final AskLevel3PriceField askLevel3Price = new AskLevel3PriceField();

    /**
     * The third lowest bid price
     */
    private final BidLevel3PriceField bidLevel3Price = new BidLevel3PriceField();

    /**
     * The third highest ask remaining quantity
     */
    private final AskLevel3RemainingQuantityField askLevel3RemainingQuantity = new AskLevel3RemainingQuantityField();

    /**
     * The third lowest bid remaining quantity
     */
    private final BidLevel3RemainingQuantityField bidLevel3RemainingQuantity = new BidLevel3RemainingQuantityField();

    /**
     * Ask Level 3 Yield
     */
    private final AskLevel3YieldField askLevel3Yield = new AskLevel3YieldField();

    /**
     * Bid Level 3 Yield
     */
    private final BidLevel3YieldField bidLevel3Yield = new BidLevel3YieldField();

    /**
     * Ask per Type Level 3_price
     */
    private final AskPerTypeLevel3PriceField askPerTypeLevel3Price = new AskPerTypeLevel3PriceField();

    /**
     * Bid per Type Level 3_price
     */
    private final BidPerTypeLevel3PriceField bidPerTypeLevel3Price = new BidPerTypeLevel3PriceField();

    /**
     * Ask per Type Level 3_Remaining Quantity
     */
    private final AskPerTypeLevel3RemainingQuantityField askPerTypeLevel3RemainingQuantity = new AskPerTypeLevel3RemainingQuantityField();

    /**
     * Bid per Type Level 3_Remaining Quantity
     */
    private final BidPerTypeLevel3RemainingQuantityField bidPerTypeLevel3RemainingQuantity = new BidPerTypeLevel3RemainingQuantityField();

    /**
     * Ask per Type Level 3_Yield
     */
    private final AskPerTypeLevel3YieldField askPerTypeLevel3Yield = new AskPerTypeLevel3YieldField();

    /**
     * Bid per Type Level 3_Yield
     */
    private final BidPerTypeLevel3YieldField bidPerTypeLevel3Yield = new BidPerTypeLevel3YieldField();

    /**
     * The fourth highest ask price
     */
    private final AskLevel4PriceField askLevel4Price = new AskLevel4PriceField();

    /**
     * The fourth lowest bid price
     */
    private final BidLevel4PriceField bidLevel4Price = new BidLevel4PriceField();

    /**
     * The fourth highest ask remaining quantity
     */
    private final AskLevel4RemainingQuantityField askLevel4RemainingQuantity = new AskLevel4RemainingQuantityField();

    /**
     * The fourth lowest bid remaining quantity
     */
    private final BidLevel4RemainingQuantityField bidLevel4RemainingQuantity = new BidLevel4RemainingQuantityField();

    /**
     * Ask Level 4 Yield
     */
    private final AskLevel4YieldField askLevel4Yield = new AskLevel4YieldField();

    /**
     * Bid Level 4 Yield
     */
    private final BidLevel4YieldField bidLevel4Yield = new BidLevel4YieldField();

    /**
     * Ask per Type Level 4_price
     */
    private final AskPerTypeLevel4PriceField askPerTypeLevel4Price = new AskPerTypeLevel4PriceField();

    /**
     * Bid per Type Level 4_price
     */
    private final BidPerTypeLevel4PriceField bidPerTypeLevel4Price = new BidPerTypeLevel4PriceField();

    /**
     * Ask per Type Level 4_Remaining Quantity
     */
    private final AskPerTypeLevel4RemainingQuantityField askPerTypeLevel4RemainingQuantity = new AskPerTypeLevel4RemainingQuantityField();

    /**
     * Bid per Type Level 4_Remaining Quantity
     */
    private final BidPerTypeLevel4RemainingQuantityField bidPerTypeLevel4RemainingQuantity = new BidPerTypeLevel4RemainingQuantityField();

    /**
     * Ask per Type Level 4_Yield
     */
    private final AskPerTypeLevel4YieldField askPerTypeLevel4Yield = new AskPerTypeLevel4YieldField();

    /**
     * Bid per Type Level 4_Yield
     */
    private final BidPerTypeLevel4YieldField bidPerTypeLevel4Yield = new BidPerTypeLevel4YieldField();

    /**
     * The fifth highest ask price
     */
    private final AskLevel5PriceField askLevel5Price = new AskLevel5PriceField();

    /**
     * The fifth lowest bid price
     */
    private final BidLevel5PriceField bidLevel5Price = new BidLevel5PriceField();

    /**
     * The fifth highest ask remaining quantity
     */
    private final AskLevel5RemainingQuantityField askLevel5RemainingQuantity = new AskLevel5RemainingQuantityField();

    /**
     * The fifth lowest bid remaining quantity
     */
    private final BidLevel5RemainingQuantityField bidLevel5RemainingQuantity = new BidLevel5RemainingQuantityField();

    /**
     * Ask Level 5 Yield
     */
    private final AskLevel5YieldField askLevel5Yield = new AskLevel5YieldField();

    /**
     * Bid Level 5 Yield
     */
    private final BidLevel5YieldField bidLevel5Yield = new BidLevel5YieldField();

    /**
     * Ask per Type Level 5_price
     */
    private final AskPerTypeLevel5PriceField askPerTypeLevel5Price = new AskPerTypeLevel5PriceField();

    /**
     * Bid per Type Level 5_price
     */
    private final BidPerTypeLevel5PriceField bidPerTypeLevel5Price = new BidPerTypeLevel5PriceField();

    /**
     * Ask per Type Level 5_Volume
     */
    private final AskPerTypeLevel5RemainingQuantityField askPerTypeLevel5RemainingQuantity = new AskPerTypeLevel5RemainingQuantityField();

    /**
     * Bid per Type Level 5_Volume
     */
    private final BidPerTypeLevel5RemainingQuantityField bidPerTypeLevel5RemainingQuantity = new BidPerTypeLevel5RemainingQuantityField();

    /**
     * Ask per Type Level 5_Yield
     */
    private final AskPerTypeLevel5YieldField askPerTypeLevel5Yield = new AskPerTypeLevel5YieldField();

    /**
     * Bid per Type Level 5_Yield
     */
    private final BidPerTypeLevel5YieldField bidPerTypeLevel5Yield = new BidPerTypeLevel5YieldField();

    /**
     * Ask total remaining quantity
     */
    private final AskTotalRemainingQuantityField askTotalRemainingQuantity = new AskTotalRemainingQuantityField();

    /**
     * Bid total remaining quantity
     */
    private final BidTotalRemainingQuantityField bidTotalRemainingQuantity = new BidTotalRemainingQuantityField();

    /**
     * Ask per Type_Total Remaining Quantity
     */
    private final AskPerTypeTotalRemainingQuantityField askPerTypeTotalRemainingQuantity = new AskPerTypeTotalRemainingQuantityField();

    /**
     * Bid per Type_Total Remaining Quantity
     */
    private final BidPerTypeTotalRemainingQuantityField bidPerTypeTotalRemainingQuantity = new BidPerTypeTotalRemainingQuantityField();

    /**
     * A keyword indicating the end of a message. (%HFF)
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, sessionId, isinCode, processingTimeOfTradingSystem, tradingPrice, tradingVolume, tradingDate, tradingValue, bondYield, openingPrice, todaysHigh, todaysLow, yieldOpeningPrice, yieldTodaysHigh, yieldTodaysLow, accumulatedTradingVolumeLong, accumulatedTradingValueLong, settlementDate, askLevel1Price, bidLevel1Price, askLevel1RemainingQuantity, bidLevel1RemainingQuantity, askLevel1Yield, bidLevel1Yield, askPerTypeLevel1Price, bidPerTypeLevel1Price, askPerTypeLevel1RemainingQuantity, bidPerTypeLevel1RemainingQuantity, askPerTypeLevel1Yield, bidPerTypeLevel1Yield, askLevel2Price, bidLevel2Price, askLevel2RemainingQuantity, bidLevel2RemainingQuantity, askLevel2Yield, bidLevel2Yield, askPerTypeLevel2Price, bidPerTypeLevel2Price, askPerTypeLevel2RemainingQuantity, bidPerTypeLevel2RemainingQuantity, askPerTypeLevel2Yield, bidPerTypeLevel2Yield, askLevel3Price, bidLevel3Price, askLevel3RemainingQuantity, bidLevel3RemainingQuantity, askLevel3Yield, bidLevel3Yield, askPerTypeLevel3Price, bidPerTypeLevel3Price, askPerTypeLevel3RemainingQuantity, bidPerTypeLevel3RemainingQuantity, askPerTypeLevel3Yield, bidPerTypeLevel3Yield, askLevel4Price, bidLevel4Price, askLevel4RemainingQuantity, bidLevel4RemainingQuantity, askLevel4Yield, bidLevel4Yield, askPerTypeLevel4Price, bidPerTypeLevel4Price, askPerTypeLevel4RemainingQuantity, bidPerTypeLevel4RemainingQuantity, askPerTypeLevel4Yield, bidPerTypeLevel4Yield, askLevel5Price, bidLevel5Price, askLevel5RemainingQuantity, bidLevel5RemainingQuantity, askLevel5Yield, bidLevel5Yield, askPerTypeLevel5Price, bidPerTypeLevel5Price, askPerTypeLevel5RemainingQuantity, bidPerTypeLevel5RemainingQuantity, askPerTypeLevel5Yield, bidPerTypeLevel5Yield, askTotalRemainingQuantity, bidTotalRemainingQuantity, askPerTypeTotalRemainingQuantity, bidPerTypeTotalRemainingQuantity, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * @return the BoardId field
     */
    public BoardIdField boardId() {
        return boardId;
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * @return the SessionId field
     */
    public SessionIdField sessionId() {
        return sessionId;
    }

    /**
     * ISIN Code
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * HHMMSSuuuuuu
     *
     * @return the ProcessingTimeOfTradingSystem field
     */
    public ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem() {
        return processingTimeOfTradingSystem;
    }

    /**
     * The price at which a security is currently selling in the market.
     *
     * @return the TradingPrice field
     */
    public TradingPriceField tradingPrice() {
        return tradingPrice;
    }

    /**
     * Trading volume
     *
     * @return the TradingVolume field
     */
    public TradingVolumeField tradingVolume() {
        return tradingVolume;
    }

    /**
     * Trading date
     *
     * @return the TradingDate field
     */
    public TradingDateField tradingDate() {
        return tradingDate;
    }

    /**
     * Trading value = Trading Price * Trading Volume
     *
     * @return the TradingValue field
     */
    public TradingValueField tradingValue() {
        return tradingValue;
    }

    /**
     * Bond Yield
     *
     * @return the BondYield field
     */
    public BondYieldField bondYield() {
        return bondYield;
    }

    /**
     * The first price that a security traded upon the opening of the regular session
     *
     * @return the OpeningPrice field
     */
    public OpeningPriceField openingPrice() {
        return openingPrice;
    }

    /**
     * The highest price at which an issue traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
     *
     * @return the TodaysHigh field
     */
    public TodaysHighField todaysHigh() {
        return todaysHigh;
    }

    /**
     * The lowest price or index at which an issue traded during the course of a day, week, month or year.
     *
     * @return the TodaysLow field
     */
    public TodaysLowField todaysLow() {
        return todaysLow;
    }

    /**
     * A yield of an opening price
     *
     * @return the YieldOpeningPrice field
     */
    public YieldOpeningPriceField yieldOpeningPrice() {
        return yieldOpeningPrice;
    }

    /**
     * A yield of Today's high price
     *
     * @return the YieldTodaysHigh field
     */
    public YieldTodaysHighField yieldTodaysHigh() {
        return yieldTodaysHigh;
    }

    /**
     * A yield of Today's low price
     *
     * @return the YieldTodaysLow field
     */
    public YieldTodaysLowField yieldTodaysLow() {
        return yieldTodaysLow;
    }

    /**
     * Accumulated Trading Volume
     *
     * @return the AccumulatedTradingVolumeLong field
     */
    public AccumulatedTradingVolumeLongField accumulatedTradingVolumeLong() {
        return accumulatedTradingVolumeLong;
    }

    /**
     * Accumulated trading value Trading value=trading amount*trading price
     *
     * @return the AccumulatedTradingValueLong field
     */
    public AccumulatedTradingValueLongField accumulatedTradingValueLong() {
        return accumulatedTradingValueLong;
    }

    /**
     * The date when the buyer makes payment to the seller while the seller delivers the assets to the buyer.
     *
     * @return the SettlementDate field
     */
    public SettlementDateField settlementDate() {
        return settlementDate;
    }

    /**
     * The best ask
     *
     * @return the AskLevel1Price field
     */
    public AskLevel1PriceField askLevel1Price() {
        return askLevel1Price;
    }

    /**
     * The best bid
     *
     * @return the BidLevel1Price field
     */
    public BidLevel1PriceField bidLevel1Price() {
        return bidLevel1Price;
    }

    /**
     * The lowest ask remaining quantity
     *
     * @return the AskLevel1RemainingQuantity field
     */
    public AskLevel1RemainingQuantityField askLevel1RemainingQuantity() {
        return askLevel1RemainingQuantity;
    }

    /**
     * The highest bid remaining quantity
     *
     * @return the BidLevel1RemainingQuantity field
     */
    public BidLevel1RemainingQuantityField bidLevel1RemainingQuantity() {
        return bidLevel1RemainingQuantity;
    }

    /**
     * Ask Level 1 Yield
     *
     * @return the AskLevel1Yield field
     */
    public AskLevel1YieldField askLevel1Yield() {
        return askLevel1Yield;
    }

    /**
     * Bid Level 1 Yield
     *
     * @return the BidLevel1Yield field
     */
    public BidLevel1YieldField bidLevel1Yield() {
        return bidLevel1Yield;
    }

    /**
     * Ask per Type Level 1_price
     *
     * @return the AskPerTypeLevel1Price field
     */
    public AskPerTypeLevel1PriceField askPerTypeLevel1Price() {
        return askPerTypeLevel1Price;
    }

    /**
     * Bid per Type Level 1_price
     *
     * @return the BidPerTypeLevel1Price field
     */
    public BidPerTypeLevel1PriceField bidPerTypeLevel1Price() {
        return bidPerTypeLevel1Price;
    }

    /**
     * Ask per Type Level 1_Remaining Quantity
     *
     * @return the AskPerTypeLevel1RemainingQuantity field
     */
    public AskPerTypeLevel1RemainingQuantityField askPerTypeLevel1RemainingQuantity() {
        return askPerTypeLevel1RemainingQuantity;
    }

    /**
     * Bid per Type Level1_Remaining Quantity
     *
     * @return the BidPerTypeLevel1RemainingQuantity field
     */
    public BidPerTypeLevel1RemainingQuantityField bidPerTypeLevel1RemainingQuantity() {
        return bidPerTypeLevel1RemainingQuantity;
    }

    /**
     * Ask per Type Level 1_Yield
     *
     * @return the AskPerTypeLevel1Yield field
     */
    public AskPerTypeLevel1YieldField askPerTypeLevel1Yield() {
        return askPerTypeLevel1Yield;
    }

    /**
     * Bid per Type Level 1_Yield
     *
     * @return the BidPerTypeLevel1Yield field
     */
    public BidPerTypeLevel1YieldField bidPerTypeLevel1Yield() {
        return bidPerTypeLevel1Yield;
    }

    /**
     * The second highest ask price
     *
     * @return the AskLevel2Price field
     */
    public AskLevel2PriceField askLevel2Price() {
        return askLevel2Price;
    }

    /**
     * The second lowest bid price
     *
     * @return the BidLevel2Price field
     */
    public BidLevel2PriceField bidLevel2Price() {
        return bidLevel2Price;
    }

    /**
     * The second highest ask remaining quantity
     *
     * @return the AskLevel2RemainingQuantity field
     */
    public AskLevel2RemainingQuantityField askLevel2RemainingQuantity() {
        return askLevel2RemainingQuantity;
    }

    /**
     * The second lowest bid remaining quantity
     *
     * @return the BidLevel2RemainingQuantity field
     */
    public BidLevel2RemainingQuantityField bidLevel2RemainingQuantity() {
        return bidLevel2RemainingQuantity;
    }

    /**
     * Ask Level 2 Yield
     *
     * @return the AskLevel2Yield field
     */
    public AskLevel2YieldField askLevel2Yield() {
        return askLevel2Yield;
    }

    /**
     * Bid Level 2 Yield
     *
     * @return the BidLevel2Yield field
     */
    public BidLevel2YieldField bidLevel2Yield() {
        return bidLevel2Yield;
    }

    /**
     * Ask per Type Level 2_price
     *
     * @return the AskPerTypeLevel2Price field
     */
    public AskPerTypeLevel2PriceField askPerTypeLevel2Price() {
        return askPerTypeLevel2Price;
    }

    /**
     * Bid per Type Level 2_price
     *
     * @return the BidPerTypeLevel2Price field
     */
    public BidPerTypeLevel2PriceField bidPerTypeLevel2Price() {
        return bidPerTypeLevel2Price;
    }

    /**
     * Ask per Type Level 2_Remaining Quantity
     *
     * @return the AskPerTypeLevel2RemainingQuantity field
     */
    public AskPerTypeLevel2RemainingQuantityField askPerTypeLevel2RemainingQuantity() {
        return askPerTypeLevel2RemainingQuantity;
    }

    /**
     * Bid per Type Level 2_Remaining Quantity
     *
     * @return the BidPerTypeLevel2RemainingQuantity field
     */
    public BidPerTypeLevel2RemainingQuantityField bidPerTypeLevel2RemainingQuantity() {
        return bidPerTypeLevel2RemainingQuantity;
    }

    /**
     * Ask per Type Level 2_Yield
     *
     * @return the AskPerTypeLevel2Yield field
     */
    public AskPerTypeLevel2YieldField askPerTypeLevel2Yield() {
        return askPerTypeLevel2Yield;
    }

    /**
     * Bid per Type Level 2_Yield
     *
     * @return the BidPerTypeLevel2Yield field
     */
    public BidPerTypeLevel2YieldField bidPerTypeLevel2Yield() {
        return bidPerTypeLevel2Yield;
    }

    /**
     * The third highest ask price
     *
     * @return the AskLevel3Price field
     */
    public AskLevel3PriceField askLevel3Price() {
        return askLevel3Price;
    }

    /**
     * The third lowest bid price
     *
     * @return the BidLevel3Price field
     */
    public BidLevel3PriceField bidLevel3Price() {
        return bidLevel3Price;
    }

    /**
     * The third highest ask remaining quantity
     *
     * @return the AskLevel3RemainingQuantity field
     */
    public AskLevel3RemainingQuantityField askLevel3RemainingQuantity() {
        return askLevel3RemainingQuantity;
    }

    /**
     * The third lowest bid remaining quantity
     *
     * @return the BidLevel3RemainingQuantity field
     */
    public BidLevel3RemainingQuantityField bidLevel3RemainingQuantity() {
        return bidLevel3RemainingQuantity;
    }

    /**
     * Ask Level 3 Yield
     *
     * @return the AskLevel3Yield field
     */
    public AskLevel3YieldField askLevel3Yield() {
        return askLevel3Yield;
    }

    /**
     * Bid Level 3 Yield
     *
     * @return the BidLevel3Yield field
     */
    public BidLevel3YieldField bidLevel3Yield() {
        return bidLevel3Yield;
    }

    /**
     * Ask per Type Level 3_price
     *
     * @return the AskPerTypeLevel3Price field
     */
    public AskPerTypeLevel3PriceField askPerTypeLevel3Price() {
        return askPerTypeLevel3Price;
    }

    /**
     * Bid per Type Level 3_price
     *
     * @return the BidPerTypeLevel3Price field
     */
    public BidPerTypeLevel3PriceField bidPerTypeLevel3Price() {
        return bidPerTypeLevel3Price;
    }

    /**
     * Ask per Type Level 3_Remaining Quantity
     *
     * @return the AskPerTypeLevel3RemainingQuantity field
     */
    public AskPerTypeLevel3RemainingQuantityField askPerTypeLevel3RemainingQuantity() {
        return askPerTypeLevel3RemainingQuantity;
    }

    /**
     * Bid per Type Level 3_Remaining Quantity
     *
     * @return the BidPerTypeLevel3RemainingQuantity field
     */
    public BidPerTypeLevel3RemainingQuantityField bidPerTypeLevel3RemainingQuantity() {
        return bidPerTypeLevel3RemainingQuantity;
    }

    /**
     * Ask per Type Level 3_Yield
     *
     * @return the AskPerTypeLevel3Yield field
     */
    public AskPerTypeLevel3YieldField askPerTypeLevel3Yield() {
        return askPerTypeLevel3Yield;
    }

    /**
     * Bid per Type Level 3_Yield
     *
     * @return the BidPerTypeLevel3Yield field
     */
    public BidPerTypeLevel3YieldField bidPerTypeLevel3Yield() {
        return bidPerTypeLevel3Yield;
    }

    /**
     * The fourth highest ask price
     *
     * @return the AskLevel4Price field
     */
    public AskLevel4PriceField askLevel4Price() {
        return askLevel4Price;
    }

    /**
     * The fourth lowest bid price
     *
     * @return the BidLevel4Price field
     */
    public BidLevel4PriceField bidLevel4Price() {
        return bidLevel4Price;
    }

    /**
     * The fourth highest ask remaining quantity
     *
     * @return the AskLevel4RemainingQuantity field
     */
    public AskLevel4RemainingQuantityField askLevel4RemainingQuantity() {
        return askLevel4RemainingQuantity;
    }

    /**
     * The fourth lowest bid remaining quantity
     *
     * @return the BidLevel4RemainingQuantity field
     */
    public BidLevel4RemainingQuantityField bidLevel4RemainingQuantity() {
        return bidLevel4RemainingQuantity;
    }

    /**
     * Ask Level 4 Yield
     *
     * @return the AskLevel4Yield field
     */
    public AskLevel4YieldField askLevel4Yield() {
        return askLevel4Yield;
    }

    /**
     * Bid Level 4 Yield
     *
     * @return the BidLevel4Yield field
     */
    public BidLevel4YieldField bidLevel4Yield() {
        return bidLevel4Yield;
    }

    /**
     * Ask per Type Level 4_price
     *
     * @return the AskPerTypeLevel4Price field
     */
    public AskPerTypeLevel4PriceField askPerTypeLevel4Price() {
        return askPerTypeLevel4Price;
    }

    /**
     * Bid per Type Level 4_price
     *
     * @return the BidPerTypeLevel4Price field
     */
    public BidPerTypeLevel4PriceField bidPerTypeLevel4Price() {
        return bidPerTypeLevel4Price;
    }

    /**
     * Ask per Type Level 4_Remaining Quantity
     *
     * @return the AskPerTypeLevel4RemainingQuantity field
     */
    public AskPerTypeLevel4RemainingQuantityField askPerTypeLevel4RemainingQuantity() {
        return askPerTypeLevel4RemainingQuantity;
    }

    /**
     * Bid per Type Level 4_Remaining Quantity
     *
     * @return the BidPerTypeLevel4RemainingQuantity field
     */
    public BidPerTypeLevel4RemainingQuantityField bidPerTypeLevel4RemainingQuantity() {
        return bidPerTypeLevel4RemainingQuantity;
    }

    /**
     * Ask per Type Level 4_Yield
     *
     * @return the AskPerTypeLevel4Yield field
     */
    public AskPerTypeLevel4YieldField askPerTypeLevel4Yield() {
        return askPerTypeLevel4Yield;
    }

    /**
     * Bid per Type Level 4_Yield
     *
     * @return the BidPerTypeLevel4Yield field
     */
    public BidPerTypeLevel4YieldField bidPerTypeLevel4Yield() {
        return bidPerTypeLevel4Yield;
    }

    /**
     * The fifth highest ask price
     *
     * @return the AskLevel5Price field
     */
    public AskLevel5PriceField askLevel5Price() {
        return askLevel5Price;
    }

    /**
     * The fifth lowest bid price
     *
     * @return the BidLevel5Price field
     */
    public BidLevel5PriceField bidLevel5Price() {
        return bidLevel5Price;
    }

    /**
     * The fifth highest ask remaining quantity
     *
     * @return the AskLevel5RemainingQuantity field
     */
    public AskLevel5RemainingQuantityField askLevel5RemainingQuantity() {
        return askLevel5RemainingQuantity;
    }

    /**
     * The fifth lowest bid remaining quantity
     *
     * @return the BidLevel5RemainingQuantity field
     */
    public BidLevel5RemainingQuantityField bidLevel5RemainingQuantity() {
        return bidLevel5RemainingQuantity;
    }

    /**
     * Ask Level 5 Yield
     *
     * @return the AskLevel5Yield field
     */
    public AskLevel5YieldField askLevel5Yield() {
        return askLevel5Yield;
    }

    /**
     * Bid Level 5 Yield
     *
     * @return the BidLevel5Yield field
     */
    public BidLevel5YieldField bidLevel5Yield() {
        return bidLevel5Yield;
    }

    /**
     * Ask per Type Level 5_price
     *
     * @return the AskPerTypeLevel5Price field
     */
    public AskPerTypeLevel5PriceField askPerTypeLevel5Price() {
        return askPerTypeLevel5Price;
    }

    /**
     * Bid per Type Level 5_price
     *
     * @return the BidPerTypeLevel5Price field
     */
    public BidPerTypeLevel5PriceField bidPerTypeLevel5Price() {
        return bidPerTypeLevel5Price;
    }

    /**
     * Ask per Type Level 5_Volume
     *
     * @return the AskPerTypeLevel5RemainingQuantity field
     */
    public AskPerTypeLevel5RemainingQuantityField askPerTypeLevel5RemainingQuantity() {
        return askPerTypeLevel5RemainingQuantity;
    }

    /**
     * Bid per Type Level 5_Volume
     *
     * @return the BidPerTypeLevel5RemainingQuantity field
     */
    public BidPerTypeLevel5RemainingQuantityField bidPerTypeLevel5RemainingQuantity() {
        return bidPerTypeLevel5RemainingQuantity;
    }

    /**
     * Ask per Type Level 5_Yield
     *
     * @return the AskPerTypeLevel5Yield field
     */
    public AskPerTypeLevel5YieldField askPerTypeLevel5Yield() {
        return askPerTypeLevel5Yield;
    }

    /**
     * Bid per Type Level 5_Yield
     *
     * @return the BidPerTypeLevel5Yield field
     */
    public BidPerTypeLevel5YieldField bidPerTypeLevel5Yield() {
        return bidPerTypeLevel5Yield;
    }

    /**
     * Ask total remaining quantity
     *
     * @return the AskTotalRemainingQuantity field
     */
    public AskTotalRemainingQuantityField askTotalRemainingQuantity() {
        return askTotalRemainingQuantity;
    }

    /**
     * Bid total remaining quantity
     *
     * @return the BidTotalRemainingQuantity field
     */
    public BidTotalRemainingQuantityField bidTotalRemainingQuantity() {
        return bidTotalRemainingQuantity;
    }

    /**
     * Ask per Type_Total Remaining Quantity
     *
     * @return the AskPerTypeTotalRemainingQuantity field
     */
    public AskPerTypeTotalRemainingQuantityField askPerTypeTotalRemainingQuantity() {
        return askPerTypeTotalRemainingQuantity;
    }

    /**
     * Bid per Type_Total Remaining Quantity
     *
     * @return the BidPerTypeTotalRemainingQuantity field
     */
    public BidPerTypeTotalRemainingQuantityField bidPerTypeTotalRemainingQuantity() {
        return bidPerTypeTotalRemainingQuantity;
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!boardId.parse(data, cursor)) {
            return false;
        }
        cursor += BoardIdField.BYTE_LENGTH;
        if (!sessionId.parse(data, cursor)) {
            return false;
        }
        cursor += SessionIdField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!processingTimeOfTradingSystem.parse(data, cursor)) {
            return false;
        }
        cursor += ProcessingTimeOfTradingSystemField.BYTE_LENGTH;
        if (!tradingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradingPriceField.BYTE_LENGTH;
        if (!tradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TradingVolumeField.BYTE_LENGTH;
        if (!tradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDateField.BYTE_LENGTH;
        if (!tradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += TradingValueField.BYTE_LENGTH;
        if (!bondYield.parse(data, cursor)) {
            return false;
        }
        cursor += BondYieldField.BYTE_LENGTH;
        if (!openingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceField.BYTE_LENGTH;
        if (!todaysHigh.parse(data, cursor)) {
            return false;
        }
        cursor += TodaysHighField.BYTE_LENGTH;
        if (!todaysLow.parse(data, cursor)) {
            return false;
        }
        cursor += TodaysLowField.BYTE_LENGTH;
        if (!yieldOpeningPrice.parse(data, cursor)) {
            return false;
        }
        cursor += YieldOpeningPriceField.BYTE_LENGTH;
        if (!yieldTodaysHigh.parse(data, cursor)) {
            return false;
        }
        cursor += YieldTodaysHighField.BYTE_LENGTH;
        if (!yieldTodaysLow.parse(data, cursor)) {
            return false;
        }
        cursor += YieldTodaysLowField.BYTE_LENGTH;
        if (!accumulatedTradingVolumeLong.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingVolumeLongField.BYTE_LENGTH;
        if (!accumulatedTradingValueLong.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingValueLongField.BYTE_LENGTH;
        if (!settlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementDateField.BYTE_LENGTH;
        if (!askLevel1Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel1PriceField.BYTE_LENGTH;
        if (!bidLevel1Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel1PriceField.BYTE_LENGTH;
        if (!askLevel1RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel1RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel1RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel1RemainingQuantityField.BYTE_LENGTH;
        if (!askLevel1Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel1YieldField.BYTE_LENGTH;
        if (!bidLevel1Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel1YieldField.BYTE_LENGTH;
        if (!askPerTypeLevel1Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel1PriceField.BYTE_LENGTH;
        if (!bidPerTypeLevel1Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel1PriceField.BYTE_LENGTH;
        if (!askPerTypeLevel1RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel1RemainingQuantityField.BYTE_LENGTH;
        if (!bidPerTypeLevel1RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel1RemainingQuantityField.BYTE_LENGTH;
        if (!askPerTypeLevel1Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel1YieldField.BYTE_LENGTH;
        if (!bidPerTypeLevel1Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel1YieldField.BYTE_LENGTH;
        if (!askLevel2Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel2PriceField.BYTE_LENGTH;
        if (!bidLevel2Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel2PriceField.BYTE_LENGTH;
        if (!askLevel2RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel2RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel2RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel2RemainingQuantityField.BYTE_LENGTH;
        if (!askLevel2Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel2YieldField.BYTE_LENGTH;
        if (!bidLevel2Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel2YieldField.BYTE_LENGTH;
        if (!askPerTypeLevel2Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel2PriceField.BYTE_LENGTH;
        if (!bidPerTypeLevel2Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel2PriceField.BYTE_LENGTH;
        if (!askPerTypeLevel2RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel2RemainingQuantityField.BYTE_LENGTH;
        if (!bidPerTypeLevel2RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel2RemainingQuantityField.BYTE_LENGTH;
        if (!askPerTypeLevel2Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel2YieldField.BYTE_LENGTH;
        if (!bidPerTypeLevel2Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel2YieldField.BYTE_LENGTH;
        if (!askLevel3Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel3PriceField.BYTE_LENGTH;
        if (!bidLevel3Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel3PriceField.BYTE_LENGTH;
        if (!askLevel3RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel3RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel3RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel3RemainingQuantityField.BYTE_LENGTH;
        if (!askLevel3Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel3YieldField.BYTE_LENGTH;
        if (!bidLevel3Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel3YieldField.BYTE_LENGTH;
        if (!askPerTypeLevel3Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel3PriceField.BYTE_LENGTH;
        if (!bidPerTypeLevel3Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel3PriceField.BYTE_LENGTH;
        if (!askPerTypeLevel3RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel3RemainingQuantityField.BYTE_LENGTH;
        if (!bidPerTypeLevel3RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel3RemainingQuantityField.BYTE_LENGTH;
        if (!askPerTypeLevel3Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel3YieldField.BYTE_LENGTH;
        if (!bidPerTypeLevel3Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel3YieldField.BYTE_LENGTH;
        if (!askLevel4Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel4PriceField.BYTE_LENGTH;
        if (!bidLevel4Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel4PriceField.BYTE_LENGTH;
        if (!askLevel4RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel4RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel4RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel4RemainingQuantityField.BYTE_LENGTH;
        if (!askLevel4Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel4YieldField.BYTE_LENGTH;
        if (!bidLevel4Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel4YieldField.BYTE_LENGTH;
        if (!askPerTypeLevel4Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel4PriceField.BYTE_LENGTH;
        if (!bidPerTypeLevel4Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel4PriceField.BYTE_LENGTH;
        if (!askPerTypeLevel4RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel4RemainingQuantityField.BYTE_LENGTH;
        if (!bidPerTypeLevel4RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel4RemainingQuantityField.BYTE_LENGTH;
        if (!askPerTypeLevel4Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel4YieldField.BYTE_LENGTH;
        if (!bidPerTypeLevel4Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel4YieldField.BYTE_LENGTH;
        if (!askLevel5Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel5PriceField.BYTE_LENGTH;
        if (!bidLevel5Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel5PriceField.BYTE_LENGTH;
        if (!askLevel5RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel5RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel5RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel5RemainingQuantityField.BYTE_LENGTH;
        if (!askLevel5Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel5YieldField.BYTE_LENGTH;
        if (!bidLevel5Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel5YieldField.BYTE_LENGTH;
        if (!askPerTypeLevel5Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel5PriceField.BYTE_LENGTH;
        if (!bidPerTypeLevel5Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel5PriceField.BYTE_LENGTH;
        if (!askPerTypeLevel5RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel5RemainingQuantityField.BYTE_LENGTH;
        if (!bidPerTypeLevel5RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel5RemainingQuantityField.BYTE_LENGTH;
        if (!askPerTypeLevel5Yield.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel5YieldField.BYTE_LENGTH;
        if (!bidPerTypeLevel5Yield.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeLevel5YieldField.BYTE_LENGTH;
        if (!askTotalRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskTotalRemainingQuantityField.BYTE_LENGTH;
        if (!bidTotalRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidTotalRemainingQuantityField.BYTE_LENGTH;
        if (!askPerTypeTotalRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeTotalRemainingQuantityField.BYTE_LENGTH;
        if (!bidPerTypeTotalRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidPerTypeTotalRemainingQuantityField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = boardId.encode(data, cursor);
        cursor = sessionId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = processingTimeOfTradingSystem.encode(data, cursor);
        cursor = tradingPrice.encode(data, cursor);
        cursor = tradingVolume.encode(data, cursor);
        cursor = tradingDate.encode(data, cursor);
        cursor = tradingValue.encode(data, cursor);
        cursor = bondYield.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = todaysHigh.encode(data, cursor);
        cursor = todaysLow.encode(data, cursor);
        cursor = yieldOpeningPrice.encode(data, cursor);
        cursor = yieldTodaysHigh.encode(data, cursor);
        cursor = yieldTodaysLow.encode(data, cursor);
        cursor = accumulatedTradingVolumeLong.encode(data, cursor);
        cursor = accumulatedTradingValueLong.encode(data, cursor);
        cursor = settlementDate.encode(data, cursor);
        cursor = askLevel1Price.encode(data, cursor);
        cursor = bidLevel1Price.encode(data, cursor);
        cursor = askLevel1RemainingQuantity.encode(data, cursor);
        cursor = bidLevel1RemainingQuantity.encode(data, cursor);
        cursor = askLevel1Yield.encode(data, cursor);
        cursor = bidLevel1Yield.encode(data, cursor);
        cursor = askPerTypeLevel1Price.encode(data, cursor);
        cursor = bidPerTypeLevel1Price.encode(data, cursor);
        cursor = askPerTypeLevel1RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel1RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel1Yield.encode(data, cursor);
        cursor = bidPerTypeLevel1Yield.encode(data, cursor);
        cursor = askLevel2Price.encode(data, cursor);
        cursor = bidLevel2Price.encode(data, cursor);
        cursor = askLevel2RemainingQuantity.encode(data, cursor);
        cursor = bidLevel2RemainingQuantity.encode(data, cursor);
        cursor = askLevel2Yield.encode(data, cursor);
        cursor = bidLevel2Yield.encode(data, cursor);
        cursor = askPerTypeLevel2Price.encode(data, cursor);
        cursor = bidPerTypeLevel2Price.encode(data, cursor);
        cursor = askPerTypeLevel2RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel2RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel2Yield.encode(data, cursor);
        cursor = bidPerTypeLevel2Yield.encode(data, cursor);
        cursor = askLevel3Price.encode(data, cursor);
        cursor = bidLevel3Price.encode(data, cursor);
        cursor = askLevel3RemainingQuantity.encode(data, cursor);
        cursor = bidLevel3RemainingQuantity.encode(data, cursor);
        cursor = askLevel3Yield.encode(data, cursor);
        cursor = bidLevel3Yield.encode(data, cursor);
        cursor = askPerTypeLevel3Price.encode(data, cursor);
        cursor = bidPerTypeLevel3Price.encode(data, cursor);
        cursor = askPerTypeLevel3RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel3RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel3Yield.encode(data, cursor);
        cursor = bidPerTypeLevel3Yield.encode(data, cursor);
        cursor = askLevel4Price.encode(data, cursor);
        cursor = bidLevel4Price.encode(data, cursor);
        cursor = askLevel4RemainingQuantity.encode(data, cursor);
        cursor = bidLevel4RemainingQuantity.encode(data, cursor);
        cursor = askLevel4Yield.encode(data, cursor);
        cursor = bidLevel4Yield.encode(data, cursor);
        cursor = askPerTypeLevel4Price.encode(data, cursor);
        cursor = bidPerTypeLevel4Price.encode(data, cursor);
        cursor = askPerTypeLevel4RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel4RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel4Yield.encode(data, cursor);
        cursor = bidPerTypeLevel4Yield.encode(data, cursor);
        cursor = askLevel5Price.encode(data, cursor);
        cursor = bidLevel5Price.encode(data, cursor);
        cursor = askLevel5RemainingQuantity.encode(data, cursor);
        cursor = bidLevel5RemainingQuantity.encode(data, cursor);
        cursor = askLevel5Yield.encode(data, cursor);
        cursor = bidLevel5Yield.encode(data, cursor);
        cursor = askPerTypeLevel5Price.encode(data, cursor);
        cursor = bidPerTypeLevel5Price.encode(data, cursor);
        cursor = askPerTypeLevel5RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel5RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel5Yield.encode(data, cursor);
        cursor = bidPerTypeLevel5Yield.encode(data, cursor);
        cursor = askTotalRemainingQuantity.encode(data, cursor);
        cursor = bidTotalRemainingQuantity.encode(data, cursor);
        cursor = askPerTypeTotalRemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeTotalRemainingQuantity.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "BoardId" -> Optional.of(boardId);
            case "SessionId" -> Optional.of(sessionId);
            case "IsinCode" -> Optional.of(isinCode);
            case "ProcessingTimeOfTradingSystem" -> Optional.of(processingTimeOfTradingSystem);
            case "TradingPrice" -> Optional.of(tradingPrice);
            case "TradingVolume" -> Optional.of(tradingVolume);
            case "TradingDate" -> Optional.of(tradingDate);
            case "TradingValue" -> Optional.of(tradingValue);
            case "BondYield" -> Optional.of(bondYield);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "TodaysHigh" -> Optional.of(todaysHigh);
            case "TodaysLow" -> Optional.of(todaysLow);
            case "YieldOpeningPrice" -> Optional.of(yieldOpeningPrice);
            case "YieldTodaysHigh" -> Optional.of(yieldTodaysHigh);
            case "YieldTodaysLow" -> Optional.of(yieldTodaysLow);
            case "AccumulatedTradingVolumeLong" -> Optional.of(accumulatedTradingVolumeLong);
            case "AccumulatedTradingValueLong" -> Optional.of(accumulatedTradingValueLong);
            case "SettlementDate" -> Optional.of(settlementDate);
            case "AskLevel1Price" -> Optional.of(askLevel1Price);
            case "BidLevel1Price" -> Optional.of(bidLevel1Price);
            case "AskLevel1RemainingQuantity" -> Optional.of(askLevel1RemainingQuantity);
            case "BidLevel1RemainingQuantity" -> Optional.of(bidLevel1RemainingQuantity);
            case "AskLevel1Yield" -> Optional.of(askLevel1Yield);
            case "BidLevel1Yield" -> Optional.of(bidLevel1Yield);
            case "AskPerTypeLevel1Price" -> Optional.of(askPerTypeLevel1Price);
            case "BidPerTypeLevel1Price" -> Optional.of(bidPerTypeLevel1Price);
            case "AskPerTypeLevel1RemainingQuantity" -> Optional.of(askPerTypeLevel1RemainingQuantity);
            case "BidPerTypeLevel1RemainingQuantity" -> Optional.of(bidPerTypeLevel1RemainingQuantity);
            case "AskPerTypeLevel1Yield" -> Optional.of(askPerTypeLevel1Yield);
            case "BidPerTypeLevel1Yield" -> Optional.of(bidPerTypeLevel1Yield);
            case "AskLevel2Price" -> Optional.of(askLevel2Price);
            case "BidLevel2Price" -> Optional.of(bidLevel2Price);
            case "AskLevel2RemainingQuantity" -> Optional.of(askLevel2RemainingQuantity);
            case "BidLevel2RemainingQuantity" -> Optional.of(bidLevel2RemainingQuantity);
            case "AskLevel2Yield" -> Optional.of(askLevel2Yield);
            case "BidLevel2Yield" -> Optional.of(bidLevel2Yield);
            case "AskPerTypeLevel2Price" -> Optional.of(askPerTypeLevel2Price);
            case "BidPerTypeLevel2Price" -> Optional.of(bidPerTypeLevel2Price);
            case "AskPerTypeLevel2RemainingQuantity" -> Optional.of(askPerTypeLevel2RemainingQuantity);
            case "BidPerTypeLevel2RemainingQuantity" -> Optional.of(bidPerTypeLevel2RemainingQuantity);
            case "AskPerTypeLevel2Yield" -> Optional.of(askPerTypeLevel2Yield);
            case "BidPerTypeLevel2Yield" -> Optional.of(bidPerTypeLevel2Yield);
            case "AskLevel3Price" -> Optional.of(askLevel3Price);
            case "BidLevel3Price" -> Optional.of(bidLevel3Price);
            case "AskLevel3RemainingQuantity" -> Optional.of(askLevel3RemainingQuantity);
            case "BidLevel3RemainingQuantity" -> Optional.of(bidLevel3RemainingQuantity);
            case "AskLevel3Yield" -> Optional.of(askLevel3Yield);
            case "BidLevel3Yield" -> Optional.of(bidLevel3Yield);
            case "AskPerTypeLevel3Price" -> Optional.of(askPerTypeLevel3Price);
            case "BidPerTypeLevel3Price" -> Optional.of(bidPerTypeLevel3Price);
            case "AskPerTypeLevel3RemainingQuantity" -> Optional.of(askPerTypeLevel3RemainingQuantity);
            case "BidPerTypeLevel3RemainingQuantity" -> Optional.of(bidPerTypeLevel3RemainingQuantity);
            case "AskPerTypeLevel3Yield" -> Optional.of(askPerTypeLevel3Yield);
            case "BidPerTypeLevel3Yield" -> Optional.of(bidPerTypeLevel3Yield);
            case "AskLevel4Price" -> Optional.of(askLevel4Price);
            case "BidLevel4Price" -> Optional.of(bidLevel4Price);
            case "AskLevel4RemainingQuantity" -> Optional.of(askLevel4RemainingQuantity);
            case "BidLevel4RemainingQuantity" -> Optional.of(bidLevel4RemainingQuantity);
            case "AskLevel4Yield" -> Optional.of(askLevel4Yield);
            case "BidLevel4Yield" -> Optional.of(bidLevel4Yield);
            case "AskPerTypeLevel4Price" -> Optional.of(askPerTypeLevel4Price);
            case "BidPerTypeLevel4Price" -> Optional.of(bidPerTypeLevel4Price);
            case "AskPerTypeLevel4RemainingQuantity" -> Optional.of(askPerTypeLevel4RemainingQuantity);
            case "BidPerTypeLevel4RemainingQuantity" -> Optional.of(bidPerTypeLevel4RemainingQuantity);
            case "AskPerTypeLevel4Yield" -> Optional.of(askPerTypeLevel4Yield);
            case "BidPerTypeLevel4Yield" -> Optional.of(bidPerTypeLevel4Yield);
            case "AskLevel5Price" -> Optional.of(askLevel5Price);
            case "BidLevel5Price" -> Optional.of(bidLevel5Price);
            case "AskLevel5RemainingQuantity" -> Optional.of(askLevel5RemainingQuantity);
            case "BidLevel5RemainingQuantity" -> Optional.of(bidLevel5RemainingQuantity);
            case "AskLevel5Yield" -> Optional.of(askLevel5Yield);
            case "BidLevel5Yield" -> Optional.of(bidLevel5Yield);
            case "AskPerTypeLevel5Price" -> Optional.of(askPerTypeLevel5Price);
            case "BidPerTypeLevel5Price" -> Optional.of(bidPerTypeLevel5Price);
            case "AskPerTypeLevel5RemainingQuantity" -> Optional.of(askPerTypeLevel5RemainingQuantity);
            case "BidPerTypeLevel5RemainingQuantity" -> Optional.of(bidPerTypeLevel5RemainingQuantity);
            case "AskPerTypeLevel5Yield" -> Optional.of(askPerTypeLevel5Yield);
            case "BidPerTypeLevel5Yield" -> Optional.of(bidPerTypeLevel5Yield);
            case "AskTotalRemainingQuantity" -> Optional.of(askTotalRemainingQuantity);
            case "BidTotalRemainingQuantity" -> Optional.of(bidTotalRemainingQuantity);
            case "AskPerTypeTotalRemainingQuantity" -> Optional.of(askPerTypeTotalRemainingQuantity);
            case "BidPerTypeTotalRemainingQuantity" -> Optional.of(bidPerTypeTotalRemainingQuantity);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BabyBondsOrderFilledPlusQuoteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BabyBondsOrderFilledPlusQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
