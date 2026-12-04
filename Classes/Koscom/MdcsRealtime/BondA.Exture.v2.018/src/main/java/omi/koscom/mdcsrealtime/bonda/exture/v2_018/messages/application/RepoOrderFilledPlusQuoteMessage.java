package omi.koscom.mdcsrealtime.bonda.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AccumulatedTradingValueLongField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AccumulatedTradingVolumeLongField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskDurationOfTermRepoField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel1RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel1TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel2RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel2TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel3RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel3TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel4RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel4TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel5RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskLevel5TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel1RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel1TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel2RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel2TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel3RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel3TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel4RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel4TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel5RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeLevel5TradingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskPerTypeTotalRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskRepoTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AskTotalRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidDurationOfTermRepoField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel1IncludingGcField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel1RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel2IncludingGcField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel2RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel3IncludingGcField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel3RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel4IncludingGcField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel4RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel5IncludingGcField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidLevel5RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel1RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel2RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel3RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel4RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeLevel5RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidPerTypeTotalRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidRepoTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BidTotalRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BoardIdField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CategoryAccumulatedTradingValueField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CategoryAccumulatedTradingVolumeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CategoryOpeningPriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CategoryTodaysHighField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CategoryTodaysLowField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBestBidPriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel10IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel10PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel10RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel1IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel1RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel2IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel2RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel3IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel3RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel4IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel4RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel5IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel5RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel6IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel6PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel6RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel7IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel7PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel7RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel8IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel8PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel8RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel9IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel9PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DesignatedBidLevel9RepoRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.NetBidPerTypeTotalRemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.OpeningPriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ProcessingTimeOfTradingSystemField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.SessionIdField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TodaysHighField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TodaysLowField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel1PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel1RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel2PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel2RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel3PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel3RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel4PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel4RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel5PriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TotalBidLevel5RemainingQuantityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TradingDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TradingPriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TradingValueField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TradingVolumeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.types.PrintOptions;

/**
 * Represents the RepoOrderFilledPlusQuoteMessage message from the BondA protocol.
 *
 * <p>REPO Order Filled + Quote (IFMSRPD0031) — Bonds A RPO. Trade + 5-level quote + designated bid levels 1-10.</p>
 */
public final class RepoOrderFilledPlusQuoteMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1581;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Repo Order Filled Plus Quote Message";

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
     * Type Code of Bond REPO CA: Other Bonds GA: Korea Treasury Bond/Municipal Bonds SA: Monetary Stabilization Bond / Deposit Insurance Bond
     */
    private final AskRepoTypeCodeField askRepoTypeCode = new AskRepoTypeCodeField();

    /**
     * Ask_Duration of Term Repo
     */
    private final AskDurationOfTermRepoField askDurationOfTermRepo = new AskDurationOfTermRepoField();

    /**
     * Type Code of Bond REPO CA: Other Bonds GA: Korea Treasury Bond/Municipal Bonds SA: Monetary Stabilization Bond / Deposit Insurance Bond
     */
    private final BidRepoTypeCodeField bidRepoTypeCode = new BidRepoTypeCodeField();

    /**
     * Bid_Duration of Term Repo
     */
    private final BidDurationOfTermRepoField bidDurationOfTermRepo = new BidDurationOfTermRepoField();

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
     * Category_Opening Price
     */
    private final CategoryOpeningPriceField categoryOpeningPrice = new CategoryOpeningPriceField();

    /**
     * Category_Today's High
     */
    private final CategoryTodaysHighField categoryTodaysHigh = new CategoryTodaysHighField();

    /**
     * Category_Todays Low
     */
    private final CategoryTodaysLowField categoryTodaysLow = new CategoryTodaysLowField();

    /**
     * Accumulated Trading Volume
     */
    private final AccumulatedTradingVolumeLongField accumulatedTradingVolumeLong = new AccumulatedTradingVolumeLongField();

    /**
     * Accumulated trading value Trading value=trading amount*trading price
     */
    private final AccumulatedTradingValueLongField accumulatedTradingValueLong = new AccumulatedTradingValueLongField();

    /**
     * Bond REPO
     */
    private final CategoryAccumulatedTradingVolumeField categoryAccumulatedTradingVolume = new CategoryAccumulatedTradingVolumeField();

    /**
     * Bond REPO
     */
    private final CategoryAccumulatedTradingValueField categoryAccumulatedTradingValue = new CategoryAccumulatedTradingValueField();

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
     * Ask Level 1_Trading Amount
     */
    private final AskLevel1TradingAmountField askLevel1TradingAmount = new AskLevel1TradingAmountField();

    /**
     * Total Bid Level 1_price
     */
    private final TotalBidLevel1PriceField totalBidLevel1Price = new TotalBidLevel1PriceField();

    /**
     * Total Bid Level 1_volume
     */
    private final TotalBidLevel1RemainingQuantityField totalBidLevel1RemainingQuantity = new TotalBidLevel1RemainingQuantityField();

    /**
     * Bid Level1 including GC
     */
    private final BidLevel1IncludingGcField bidLevel1IncludingGc = new BidLevel1IncludingGcField();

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
     * Ask per Type Level 1_Trading Amount
     */
    private final AskPerTypeLevel1TradingAmountField askPerTypeLevel1TradingAmount = new AskPerTypeLevel1TradingAmountField();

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
     * Ask Level 2_Trading Amount
     */
    private final AskLevel2TradingAmountField askLevel2TradingAmount = new AskLevel2TradingAmountField();

    /**
     * Total Bid Level 2_price
     */
    private final TotalBidLevel2PriceField totalBidLevel2Price = new TotalBidLevel2PriceField();

    /**
     * Total Bid Level 2_Remaining Quantity
     */
    private final TotalBidLevel2RemainingQuantityField totalBidLevel2RemainingQuantity = new TotalBidLevel2RemainingQuantityField();

    /**
     * Bid Level 2 including GC
     */
    private final BidLevel2IncludingGcField bidLevel2IncludingGc = new BidLevel2IncludingGcField();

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
     * Ask per Type Level 2_Trading Amount
     */
    private final AskPerTypeLevel2TradingAmountField askPerTypeLevel2TradingAmount = new AskPerTypeLevel2TradingAmountField();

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
     * Ask Level 3_Trading Amount
     */
    private final AskLevel3TradingAmountField askLevel3TradingAmount = new AskLevel3TradingAmountField();

    /**
     * Total Bid Level 3_price
     */
    private final TotalBidLevel3PriceField totalBidLevel3Price = new TotalBidLevel3PriceField();

    /**
     * Total Bid Level 3_Remaining Quantity
     */
    private final TotalBidLevel3RemainingQuantityField totalBidLevel3RemainingQuantity = new TotalBidLevel3RemainingQuantityField();

    /**
     * Bid Level 3 including GC
     */
    private final BidLevel3IncludingGcField bidLevel3IncludingGc = new BidLevel3IncludingGcField();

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
     * Ask per Type Level 3_Trading Amount
     */
    private final AskPerTypeLevel3TradingAmountField askPerTypeLevel3TradingAmount = new AskPerTypeLevel3TradingAmountField();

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
     * Ask Level 4_Trading Amount
     */
    private final AskLevel4TradingAmountField askLevel4TradingAmount = new AskLevel4TradingAmountField();

    /**
     * Total Bid Level 4_price
     */
    private final TotalBidLevel4PriceField totalBidLevel4Price = new TotalBidLevel4PriceField();

    /**
     * Total Bid Level 4_Remaining Quantity
     */
    private final TotalBidLevel4RemainingQuantityField totalBidLevel4RemainingQuantity = new TotalBidLevel4RemainingQuantityField();

    /**
     * Bid Level 4 including GC
     */
    private final BidLevel4IncludingGcField bidLevel4IncludingGc = new BidLevel4IncludingGcField();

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
     * Ask per Type Level 4_Trading Amount
     */
    private final AskPerTypeLevel4TradingAmountField askPerTypeLevel4TradingAmount = new AskPerTypeLevel4TradingAmountField();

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
     * Ask Level 5_Trading Amount
     */
    private final AskLevel5TradingAmountField askLevel5TradingAmount = new AskLevel5TradingAmountField();

    /**
     * Total Bid Level 5_price
     */
    private final TotalBidLevel5PriceField totalBidLevel5Price = new TotalBidLevel5PriceField();

    /**
     * Total Bid Level 5_Remaining Quantity
     */
    private final TotalBidLevel5RemainingQuantityField totalBidLevel5RemainingQuantity = new TotalBidLevel5RemainingQuantityField();

    /**
     * Bid Level 5 including GC
     */
    private final BidLevel5IncludingGcField bidLevel5IncludingGc = new BidLevel5IncludingGcField();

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
     * Ask per Type Level 5_Trading Amount
     */
    private final AskPerTypeLevel5TradingAmountField askPerTypeLevel5TradingAmount = new AskPerTypeLevel5TradingAmountField();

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
     * Designated Bid Level 1_Price
     */
    private final DesignatedBidLevel1PriceField designatedBidLevel1Price = new DesignatedBidLevel1PriceField();

    /**
     * Designated Bid Level 1_REPO Remaining Quantity
     */
    private final DesignatedBidLevel1RepoRemainingQuantityField designatedBidLevel1RepoRemainingQuantity = new DesignatedBidLevel1RepoRemainingQuantityField();

    /**
     * Designated Bid Level 1_ISIN
     */
    private final DesignatedBidLevel1IsinField designatedBidLevel1Isin = new DesignatedBidLevel1IsinField();

    /**
     * Designated Bid Level 2_Price
     */
    private final DesignatedBidLevel2PriceField designatedBidLevel2Price = new DesignatedBidLevel2PriceField();

    /**
     * Designated Bid Level 2_REPO Remaining Quantity
     */
    private final DesignatedBidLevel2RepoRemainingQuantityField designatedBidLevel2RepoRemainingQuantity = new DesignatedBidLevel2RepoRemainingQuantityField();

    /**
     * Designated Bid Level 2_ISIN
     */
    private final DesignatedBidLevel2IsinField designatedBidLevel2Isin = new DesignatedBidLevel2IsinField();

    /**
     * Designated Bid Level 3_Price
     */
    private final DesignatedBidLevel3PriceField designatedBidLevel3Price = new DesignatedBidLevel3PriceField();

    /**
     * Designated Bid Level 3_REPO Remaining Quantity
     */
    private final DesignatedBidLevel3RepoRemainingQuantityField designatedBidLevel3RepoRemainingQuantity = new DesignatedBidLevel3RepoRemainingQuantityField();

    /**
     * Designated Bid Level 3_ISIN
     */
    private final DesignatedBidLevel3IsinField designatedBidLevel3Isin = new DesignatedBidLevel3IsinField();

    /**
     * Designated Bid Level 4_Price
     */
    private final DesignatedBidLevel4PriceField designatedBidLevel4Price = new DesignatedBidLevel4PriceField();

    /**
     * Designated Bid Level 4_REPO Remaining Quantity
     */
    private final DesignatedBidLevel4RepoRemainingQuantityField designatedBidLevel4RepoRemainingQuantity = new DesignatedBidLevel4RepoRemainingQuantityField();

    /**
     * Designated Bid Level 4_ISIN
     */
    private final DesignatedBidLevel4IsinField designatedBidLevel4Isin = new DesignatedBidLevel4IsinField();

    /**
     * Designated Bid Level 5_Price
     */
    private final DesignatedBidLevel5PriceField designatedBidLevel5Price = new DesignatedBidLevel5PriceField();

    /**
     * Designated Bid Level 5_REPO Remaining Quantity
     */
    private final DesignatedBidLevel5RepoRemainingQuantityField designatedBidLevel5RepoRemainingQuantity = new DesignatedBidLevel5RepoRemainingQuantityField();

    /**
     * Designated Bid Level 5_ISIN
     */
    private final DesignatedBidLevel5IsinField designatedBidLevel5Isin = new DesignatedBidLevel5IsinField();

    /**
     * Designated Bid Level 6_Price
     */
    private final DesignatedBidLevel6PriceField designatedBidLevel6Price = new DesignatedBidLevel6PriceField();

    /**
     * Designated Bid Level 6_REPO Remaining Quantity
     */
    private final DesignatedBidLevel6RepoRemainingQuantityField designatedBidLevel6RepoRemainingQuantity = new DesignatedBidLevel6RepoRemainingQuantityField();

    /**
     * Designated Bid Level 6_ISIN
     */
    private final DesignatedBidLevel6IsinField designatedBidLevel6Isin = new DesignatedBidLevel6IsinField();

    /**
     * Designated Bid Level 7_Price
     */
    private final DesignatedBidLevel7PriceField designatedBidLevel7Price = new DesignatedBidLevel7PriceField();

    /**
     * Designated Bid Level 7_REPO Remaining Quantity
     */
    private final DesignatedBidLevel7RepoRemainingQuantityField designatedBidLevel7RepoRemainingQuantity = new DesignatedBidLevel7RepoRemainingQuantityField();

    /**
     * Designated Bid Level 7_ISIN
     */
    private final DesignatedBidLevel7IsinField designatedBidLevel7Isin = new DesignatedBidLevel7IsinField();

    /**
     * Designated Bid Level 8_Price
     */
    private final DesignatedBidLevel8PriceField designatedBidLevel8Price = new DesignatedBidLevel8PriceField();

    /**
     * Designated Bid Level 8_REPO Remaining Quantity
     */
    private final DesignatedBidLevel8RepoRemainingQuantityField designatedBidLevel8RepoRemainingQuantity = new DesignatedBidLevel8RepoRemainingQuantityField();

    /**
     * Designated Bid Level 8_ISIN
     */
    private final DesignatedBidLevel8IsinField designatedBidLevel8Isin = new DesignatedBidLevel8IsinField();

    /**
     * Designated Bid Level 9_Price
     */
    private final DesignatedBidLevel9PriceField designatedBidLevel9Price = new DesignatedBidLevel9PriceField();

    /**
     * Designated Bid Level 9_REPO Remaining Quantity
     */
    private final DesignatedBidLevel9RepoRemainingQuantityField designatedBidLevel9RepoRemainingQuantity = new DesignatedBidLevel9RepoRemainingQuantityField();

    /**
     * Designated Bid Level 9_ISIN
     */
    private final DesignatedBidLevel9IsinField designatedBidLevel9Isin = new DesignatedBidLevel9IsinField();

    /**
     * Designated Bid Level 10_Price
     */
    private final DesignatedBidLevel10PriceField designatedBidLevel10Price = new DesignatedBidLevel10PriceField();

    /**
     * Designated Bid Level 10 REPO Remaining Quantity
     */
    private final DesignatedBidLevel10RepoRemainingQuantityField designatedBidLevel10RepoRemainingQuantity = new DesignatedBidLevel10RepoRemainingQuantityField();

    /**
     * Designated Bid Level 10_ISIN
     */
    private final DesignatedBidLevel10IsinField designatedBidLevel10Isin = new DesignatedBidLevel10IsinField();

    /**
     * Designated Best Bid_Price
     */
    private final DesignatedBestBidPriceField designatedBestBidPrice = new DesignatedBestBidPriceField();

    /**
     * Net Bid per Type_Total Remaining Quantity
     */
    private final NetBidPerTypeTotalRemainingQuantityField netBidPerTypeTotalRemainingQuantity = new NetBidPerTypeTotalRemainingQuantityField();

    /**
     * A keyword indicating the end of a message. (%HFF)
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, sessionId, isinCode, processingTimeOfTradingSystem, tradingPrice, tradingVolume, tradingDate, tradingValue, askRepoTypeCode, askDurationOfTermRepo, bidRepoTypeCode, bidDurationOfTermRepo, openingPrice, todaysHigh, todaysLow, categoryOpeningPrice, categoryTodaysHigh, categoryTodaysLow, accumulatedTradingVolumeLong, accumulatedTradingValueLong, categoryAccumulatedTradingVolume, categoryAccumulatedTradingValue, askLevel1Price, bidLevel1Price, askLevel1RemainingQuantity, bidLevel1RemainingQuantity, askLevel1TradingAmount, totalBidLevel1Price, totalBidLevel1RemainingQuantity, bidLevel1IncludingGc, askPerTypeLevel1Price, bidPerTypeLevel1Price, askPerTypeLevel1RemainingQuantity, bidPerTypeLevel1RemainingQuantity, askPerTypeLevel1TradingAmount, askLevel2Price, bidLevel2Price, askLevel2RemainingQuantity, bidLevel2RemainingQuantity, askLevel2TradingAmount, totalBidLevel2Price, totalBidLevel2RemainingQuantity, bidLevel2IncludingGc, askPerTypeLevel2Price, bidPerTypeLevel2Price, askPerTypeLevel2RemainingQuantity, bidPerTypeLevel2RemainingQuantity, askPerTypeLevel2TradingAmount, askLevel3Price, bidLevel3Price, askLevel3RemainingQuantity, bidLevel3RemainingQuantity, askLevel3TradingAmount, totalBidLevel3Price, totalBidLevel3RemainingQuantity, bidLevel3IncludingGc, askPerTypeLevel3Price, bidPerTypeLevel3Price, askPerTypeLevel3RemainingQuantity, bidPerTypeLevel3RemainingQuantity, askPerTypeLevel3TradingAmount, askLevel4Price, bidLevel4Price, askLevel4RemainingQuantity, bidLevel4RemainingQuantity, askLevel4TradingAmount, totalBidLevel4Price, totalBidLevel4RemainingQuantity, bidLevel4IncludingGc, askPerTypeLevel4Price, bidPerTypeLevel4Price, askPerTypeLevel4RemainingQuantity, bidPerTypeLevel4RemainingQuantity, askPerTypeLevel4TradingAmount, askLevel5Price, bidLevel5Price, askLevel5RemainingQuantity, bidLevel5RemainingQuantity, askLevel5TradingAmount, totalBidLevel5Price, totalBidLevel5RemainingQuantity, bidLevel5IncludingGc, askPerTypeLevel5Price, bidPerTypeLevel5Price, askPerTypeLevel5RemainingQuantity, bidPerTypeLevel5RemainingQuantity, askPerTypeLevel5TradingAmount, askTotalRemainingQuantity, bidTotalRemainingQuantity, askPerTypeTotalRemainingQuantity, bidPerTypeTotalRemainingQuantity, designatedBidLevel1Price, designatedBidLevel1RepoRemainingQuantity, designatedBidLevel1Isin, designatedBidLevel2Price, designatedBidLevel2RepoRemainingQuantity, designatedBidLevel2Isin, designatedBidLevel3Price, designatedBidLevel3RepoRemainingQuantity, designatedBidLevel3Isin, designatedBidLevel4Price, designatedBidLevel4RepoRemainingQuantity, designatedBidLevel4Isin, designatedBidLevel5Price, designatedBidLevel5RepoRemainingQuantity, designatedBidLevel5Isin, designatedBidLevel6Price, designatedBidLevel6RepoRemainingQuantity, designatedBidLevel6Isin, designatedBidLevel7Price, designatedBidLevel7RepoRemainingQuantity, designatedBidLevel7Isin, designatedBidLevel8Price, designatedBidLevel8RepoRemainingQuantity, designatedBidLevel8Isin, designatedBidLevel9Price, designatedBidLevel9RepoRemainingQuantity, designatedBidLevel9Isin, designatedBidLevel10Price, designatedBidLevel10RepoRemainingQuantity, designatedBidLevel10Isin, designatedBestBidPrice, netBidPerTypeTotalRemainingQuantity, endKeyword);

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
     * Type Code of Bond REPO CA: Other Bonds GA: Korea Treasury Bond/Municipal Bonds SA: Monetary Stabilization Bond / Deposit Insurance Bond
     *
     * @return the AskRepoTypeCode field
     */
    public AskRepoTypeCodeField askRepoTypeCode() {
        return askRepoTypeCode;
    }

    /**
     * Ask_Duration of Term Repo
     *
     * @return the AskDurationOfTermRepo field
     */
    public AskDurationOfTermRepoField askDurationOfTermRepo() {
        return askDurationOfTermRepo;
    }

    /**
     * Type Code of Bond REPO CA: Other Bonds GA: Korea Treasury Bond/Municipal Bonds SA: Monetary Stabilization Bond / Deposit Insurance Bond
     *
     * @return the BidRepoTypeCode field
     */
    public BidRepoTypeCodeField bidRepoTypeCode() {
        return bidRepoTypeCode;
    }

    /**
     * Bid_Duration of Term Repo
     *
     * @return the BidDurationOfTermRepo field
     */
    public BidDurationOfTermRepoField bidDurationOfTermRepo() {
        return bidDurationOfTermRepo;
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
     * Category_Opening Price
     *
     * @return the CategoryOpeningPrice field
     */
    public CategoryOpeningPriceField categoryOpeningPrice() {
        return categoryOpeningPrice;
    }

    /**
     * Category_Today's High
     *
     * @return the CategoryTodaysHigh field
     */
    public CategoryTodaysHighField categoryTodaysHigh() {
        return categoryTodaysHigh;
    }

    /**
     * Category_Todays Low
     *
     * @return the CategoryTodaysLow field
     */
    public CategoryTodaysLowField categoryTodaysLow() {
        return categoryTodaysLow;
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
     * Bond REPO
     *
     * @return the CategoryAccumulatedTradingVolume field
     */
    public CategoryAccumulatedTradingVolumeField categoryAccumulatedTradingVolume() {
        return categoryAccumulatedTradingVolume;
    }

    /**
     * Bond REPO
     *
     * @return the CategoryAccumulatedTradingValue field
     */
    public CategoryAccumulatedTradingValueField categoryAccumulatedTradingValue() {
        return categoryAccumulatedTradingValue;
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
     * Ask Level 1_Trading Amount
     *
     * @return the AskLevel1TradingAmount field
     */
    public AskLevel1TradingAmountField askLevel1TradingAmount() {
        return askLevel1TradingAmount;
    }

    /**
     * Total Bid Level 1_price
     *
     * @return the TotalBidLevel1Price field
     */
    public TotalBidLevel1PriceField totalBidLevel1Price() {
        return totalBidLevel1Price;
    }

    /**
     * Total Bid Level 1_volume
     *
     * @return the TotalBidLevel1RemainingQuantity field
     */
    public TotalBidLevel1RemainingQuantityField totalBidLevel1RemainingQuantity() {
        return totalBidLevel1RemainingQuantity;
    }

    /**
     * Bid Level1 including GC
     *
     * @return the BidLevel1IncludingGc field
     */
    public BidLevel1IncludingGcField bidLevel1IncludingGc() {
        return bidLevel1IncludingGc;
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
     * Ask per Type Level 1_Trading Amount
     *
     * @return the AskPerTypeLevel1TradingAmount field
     */
    public AskPerTypeLevel1TradingAmountField askPerTypeLevel1TradingAmount() {
        return askPerTypeLevel1TradingAmount;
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
     * Ask Level 2_Trading Amount
     *
     * @return the AskLevel2TradingAmount field
     */
    public AskLevel2TradingAmountField askLevel2TradingAmount() {
        return askLevel2TradingAmount;
    }

    /**
     * Total Bid Level 2_price
     *
     * @return the TotalBidLevel2Price field
     */
    public TotalBidLevel2PriceField totalBidLevel2Price() {
        return totalBidLevel2Price;
    }

    /**
     * Total Bid Level 2_Remaining Quantity
     *
     * @return the TotalBidLevel2RemainingQuantity field
     */
    public TotalBidLevel2RemainingQuantityField totalBidLevel2RemainingQuantity() {
        return totalBidLevel2RemainingQuantity;
    }

    /**
     * Bid Level 2 including GC
     *
     * @return the BidLevel2IncludingGc field
     */
    public BidLevel2IncludingGcField bidLevel2IncludingGc() {
        return bidLevel2IncludingGc;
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
     * Ask per Type Level 2_Trading Amount
     *
     * @return the AskPerTypeLevel2TradingAmount field
     */
    public AskPerTypeLevel2TradingAmountField askPerTypeLevel2TradingAmount() {
        return askPerTypeLevel2TradingAmount;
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
     * Ask Level 3_Trading Amount
     *
     * @return the AskLevel3TradingAmount field
     */
    public AskLevel3TradingAmountField askLevel3TradingAmount() {
        return askLevel3TradingAmount;
    }

    /**
     * Total Bid Level 3_price
     *
     * @return the TotalBidLevel3Price field
     */
    public TotalBidLevel3PriceField totalBidLevel3Price() {
        return totalBidLevel3Price;
    }

    /**
     * Total Bid Level 3_Remaining Quantity
     *
     * @return the TotalBidLevel3RemainingQuantity field
     */
    public TotalBidLevel3RemainingQuantityField totalBidLevel3RemainingQuantity() {
        return totalBidLevel3RemainingQuantity;
    }

    /**
     * Bid Level 3 including GC
     *
     * @return the BidLevel3IncludingGc field
     */
    public BidLevel3IncludingGcField bidLevel3IncludingGc() {
        return bidLevel3IncludingGc;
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
     * Ask per Type Level 3_Trading Amount
     *
     * @return the AskPerTypeLevel3TradingAmount field
     */
    public AskPerTypeLevel3TradingAmountField askPerTypeLevel3TradingAmount() {
        return askPerTypeLevel3TradingAmount;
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
     * Ask Level 4_Trading Amount
     *
     * @return the AskLevel4TradingAmount field
     */
    public AskLevel4TradingAmountField askLevel4TradingAmount() {
        return askLevel4TradingAmount;
    }

    /**
     * Total Bid Level 4_price
     *
     * @return the TotalBidLevel4Price field
     */
    public TotalBidLevel4PriceField totalBidLevel4Price() {
        return totalBidLevel4Price;
    }

    /**
     * Total Bid Level 4_Remaining Quantity
     *
     * @return the TotalBidLevel4RemainingQuantity field
     */
    public TotalBidLevel4RemainingQuantityField totalBidLevel4RemainingQuantity() {
        return totalBidLevel4RemainingQuantity;
    }

    /**
     * Bid Level 4 including GC
     *
     * @return the BidLevel4IncludingGc field
     */
    public BidLevel4IncludingGcField bidLevel4IncludingGc() {
        return bidLevel4IncludingGc;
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
     * Ask per Type Level 4_Trading Amount
     *
     * @return the AskPerTypeLevel4TradingAmount field
     */
    public AskPerTypeLevel4TradingAmountField askPerTypeLevel4TradingAmount() {
        return askPerTypeLevel4TradingAmount;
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
     * Ask Level 5_Trading Amount
     *
     * @return the AskLevel5TradingAmount field
     */
    public AskLevel5TradingAmountField askLevel5TradingAmount() {
        return askLevel5TradingAmount;
    }

    /**
     * Total Bid Level 5_price
     *
     * @return the TotalBidLevel5Price field
     */
    public TotalBidLevel5PriceField totalBidLevel5Price() {
        return totalBidLevel5Price;
    }

    /**
     * Total Bid Level 5_Remaining Quantity
     *
     * @return the TotalBidLevel5RemainingQuantity field
     */
    public TotalBidLevel5RemainingQuantityField totalBidLevel5RemainingQuantity() {
        return totalBidLevel5RemainingQuantity;
    }

    /**
     * Bid Level 5 including GC
     *
     * @return the BidLevel5IncludingGc field
     */
    public BidLevel5IncludingGcField bidLevel5IncludingGc() {
        return bidLevel5IncludingGc;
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
     * Ask per Type Level 5_Trading Amount
     *
     * @return the AskPerTypeLevel5TradingAmount field
     */
    public AskPerTypeLevel5TradingAmountField askPerTypeLevel5TradingAmount() {
        return askPerTypeLevel5TradingAmount;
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
     * Designated Bid Level 1_Price
     *
     * @return the DesignatedBidLevel1Price field
     */
    public DesignatedBidLevel1PriceField designatedBidLevel1Price() {
        return designatedBidLevel1Price;
    }

    /**
     * Designated Bid Level 1_REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel1RepoRemainingQuantity field
     */
    public DesignatedBidLevel1RepoRemainingQuantityField designatedBidLevel1RepoRemainingQuantity() {
        return designatedBidLevel1RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 1_ISIN
     *
     * @return the DesignatedBidLevel1Isin field
     */
    public DesignatedBidLevel1IsinField designatedBidLevel1Isin() {
        return designatedBidLevel1Isin;
    }

    /**
     * Designated Bid Level 2_Price
     *
     * @return the DesignatedBidLevel2Price field
     */
    public DesignatedBidLevel2PriceField designatedBidLevel2Price() {
        return designatedBidLevel2Price;
    }

    /**
     * Designated Bid Level 2_REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel2RepoRemainingQuantity field
     */
    public DesignatedBidLevel2RepoRemainingQuantityField designatedBidLevel2RepoRemainingQuantity() {
        return designatedBidLevel2RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 2_ISIN
     *
     * @return the DesignatedBidLevel2Isin field
     */
    public DesignatedBidLevel2IsinField designatedBidLevel2Isin() {
        return designatedBidLevel2Isin;
    }

    /**
     * Designated Bid Level 3_Price
     *
     * @return the DesignatedBidLevel3Price field
     */
    public DesignatedBidLevel3PriceField designatedBidLevel3Price() {
        return designatedBidLevel3Price;
    }

    /**
     * Designated Bid Level 3_REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel3RepoRemainingQuantity field
     */
    public DesignatedBidLevel3RepoRemainingQuantityField designatedBidLevel3RepoRemainingQuantity() {
        return designatedBidLevel3RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 3_ISIN
     *
     * @return the DesignatedBidLevel3Isin field
     */
    public DesignatedBidLevel3IsinField designatedBidLevel3Isin() {
        return designatedBidLevel3Isin;
    }

    /**
     * Designated Bid Level 4_Price
     *
     * @return the DesignatedBidLevel4Price field
     */
    public DesignatedBidLevel4PriceField designatedBidLevel4Price() {
        return designatedBidLevel4Price;
    }

    /**
     * Designated Bid Level 4_REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel4RepoRemainingQuantity field
     */
    public DesignatedBidLevel4RepoRemainingQuantityField designatedBidLevel4RepoRemainingQuantity() {
        return designatedBidLevel4RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 4_ISIN
     *
     * @return the DesignatedBidLevel4Isin field
     */
    public DesignatedBidLevel4IsinField designatedBidLevel4Isin() {
        return designatedBidLevel4Isin;
    }

    /**
     * Designated Bid Level 5_Price
     *
     * @return the DesignatedBidLevel5Price field
     */
    public DesignatedBidLevel5PriceField designatedBidLevel5Price() {
        return designatedBidLevel5Price;
    }

    /**
     * Designated Bid Level 5_REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel5RepoRemainingQuantity field
     */
    public DesignatedBidLevel5RepoRemainingQuantityField designatedBidLevel5RepoRemainingQuantity() {
        return designatedBidLevel5RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 5_ISIN
     *
     * @return the DesignatedBidLevel5Isin field
     */
    public DesignatedBidLevel5IsinField designatedBidLevel5Isin() {
        return designatedBidLevel5Isin;
    }

    /**
     * Designated Bid Level 6_Price
     *
     * @return the DesignatedBidLevel6Price field
     */
    public DesignatedBidLevel6PriceField designatedBidLevel6Price() {
        return designatedBidLevel6Price;
    }

    /**
     * Designated Bid Level 6_REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel6RepoRemainingQuantity field
     */
    public DesignatedBidLevel6RepoRemainingQuantityField designatedBidLevel6RepoRemainingQuantity() {
        return designatedBidLevel6RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 6_ISIN
     *
     * @return the DesignatedBidLevel6Isin field
     */
    public DesignatedBidLevel6IsinField designatedBidLevel6Isin() {
        return designatedBidLevel6Isin;
    }

    /**
     * Designated Bid Level 7_Price
     *
     * @return the DesignatedBidLevel7Price field
     */
    public DesignatedBidLevel7PriceField designatedBidLevel7Price() {
        return designatedBidLevel7Price;
    }

    /**
     * Designated Bid Level 7_REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel7RepoRemainingQuantity field
     */
    public DesignatedBidLevel7RepoRemainingQuantityField designatedBidLevel7RepoRemainingQuantity() {
        return designatedBidLevel7RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 7_ISIN
     *
     * @return the DesignatedBidLevel7Isin field
     */
    public DesignatedBidLevel7IsinField designatedBidLevel7Isin() {
        return designatedBidLevel7Isin;
    }

    /**
     * Designated Bid Level 8_Price
     *
     * @return the DesignatedBidLevel8Price field
     */
    public DesignatedBidLevel8PriceField designatedBidLevel8Price() {
        return designatedBidLevel8Price;
    }

    /**
     * Designated Bid Level 8_REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel8RepoRemainingQuantity field
     */
    public DesignatedBidLevel8RepoRemainingQuantityField designatedBidLevel8RepoRemainingQuantity() {
        return designatedBidLevel8RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 8_ISIN
     *
     * @return the DesignatedBidLevel8Isin field
     */
    public DesignatedBidLevel8IsinField designatedBidLevel8Isin() {
        return designatedBidLevel8Isin;
    }

    /**
     * Designated Bid Level 9_Price
     *
     * @return the DesignatedBidLevel9Price field
     */
    public DesignatedBidLevel9PriceField designatedBidLevel9Price() {
        return designatedBidLevel9Price;
    }

    /**
     * Designated Bid Level 9_REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel9RepoRemainingQuantity field
     */
    public DesignatedBidLevel9RepoRemainingQuantityField designatedBidLevel9RepoRemainingQuantity() {
        return designatedBidLevel9RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 9_ISIN
     *
     * @return the DesignatedBidLevel9Isin field
     */
    public DesignatedBidLevel9IsinField designatedBidLevel9Isin() {
        return designatedBidLevel9Isin;
    }

    /**
     * Designated Bid Level 10_Price
     *
     * @return the DesignatedBidLevel10Price field
     */
    public DesignatedBidLevel10PriceField designatedBidLevel10Price() {
        return designatedBidLevel10Price;
    }

    /**
     * Designated Bid Level 10 REPO Remaining Quantity
     *
     * @return the DesignatedBidLevel10RepoRemainingQuantity field
     */
    public DesignatedBidLevel10RepoRemainingQuantityField designatedBidLevel10RepoRemainingQuantity() {
        return designatedBidLevel10RepoRemainingQuantity;
    }

    /**
     * Designated Bid Level 10_ISIN
     *
     * @return the DesignatedBidLevel10Isin field
     */
    public DesignatedBidLevel10IsinField designatedBidLevel10Isin() {
        return designatedBidLevel10Isin;
    }

    /**
     * Designated Best Bid_Price
     *
     * @return the DesignatedBestBidPrice field
     */
    public DesignatedBestBidPriceField designatedBestBidPrice() {
        return designatedBestBidPrice;
    }

    /**
     * Net Bid per Type_Total Remaining Quantity
     *
     * @return the NetBidPerTypeTotalRemainingQuantity field
     */
    public NetBidPerTypeTotalRemainingQuantityField netBidPerTypeTotalRemainingQuantity() {
        return netBidPerTypeTotalRemainingQuantity;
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
        if (!askRepoTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += AskRepoTypeCodeField.BYTE_LENGTH;
        if (!askDurationOfTermRepo.parse(data, cursor)) {
            return false;
        }
        cursor += AskDurationOfTermRepoField.BYTE_LENGTH;
        if (!bidRepoTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BidRepoTypeCodeField.BYTE_LENGTH;
        if (!bidDurationOfTermRepo.parse(data, cursor)) {
            return false;
        }
        cursor += BidDurationOfTermRepoField.BYTE_LENGTH;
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
        if (!categoryOpeningPrice.parse(data, cursor)) {
            return false;
        }
        cursor += CategoryOpeningPriceField.BYTE_LENGTH;
        if (!categoryTodaysHigh.parse(data, cursor)) {
            return false;
        }
        cursor += CategoryTodaysHighField.BYTE_LENGTH;
        if (!categoryTodaysLow.parse(data, cursor)) {
            return false;
        }
        cursor += CategoryTodaysLowField.BYTE_LENGTH;
        if (!accumulatedTradingVolumeLong.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingVolumeLongField.BYTE_LENGTH;
        if (!accumulatedTradingValueLong.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingValueLongField.BYTE_LENGTH;
        if (!categoryAccumulatedTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += CategoryAccumulatedTradingVolumeField.BYTE_LENGTH;
        if (!categoryAccumulatedTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += CategoryAccumulatedTradingValueField.BYTE_LENGTH;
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
        if (!askLevel1TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel1TradingAmountField.BYTE_LENGTH;
        if (!totalBidLevel1Price.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel1PriceField.BYTE_LENGTH;
        if (!totalBidLevel1RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel1RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel1IncludingGc.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel1IncludingGcField.BYTE_LENGTH;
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
        if (!askPerTypeLevel1TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel1TradingAmountField.BYTE_LENGTH;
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
        if (!askLevel2TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel2TradingAmountField.BYTE_LENGTH;
        if (!totalBidLevel2Price.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel2PriceField.BYTE_LENGTH;
        if (!totalBidLevel2RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel2RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel2IncludingGc.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel2IncludingGcField.BYTE_LENGTH;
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
        if (!askPerTypeLevel2TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel2TradingAmountField.BYTE_LENGTH;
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
        if (!askLevel3TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel3TradingAmountField.BYTE_LENGTH;
        if (!totalBidLevel3Price.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel3PriceField.BYTE_LENGTH;
        if (!totalBidLevel3RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel3RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel3IncludingGc.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel3IncludingGcField.BYTE_LENGTH;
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
        if (!askPerTypeLevel3TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel3TradingAmountField.BYTE_LENGTH;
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
        if (!askLevel4TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel4TradingAmountField.BYTE_LENGTH;
        if (!totalBidLevel4Price.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel4PriceField.BYTE_LENGTH;
        if (!totalBidLevel4RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel4RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel4IncludingGc.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel4IncludingGcField.BYTE_LENGTH;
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
        if (!askPerTypeLevel4TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel4TradingAmountField.BYTE_LENGTH;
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
        if (!askLevel5TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel5TradingAmountField.BYTE_LENGTH;
        if (!totalBidLevel5Price.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel5PriceField.BYTE_LENGTH;
        if (!totalBidLevel5RemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidLevel5RemainingQuantityField.BYTE_LENGTH;
        if (!bidLevel5IncludingGc.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel5IncludingGcField.BYTE_LENGTH;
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
        if (!askPerTypeLevel5TradingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += AskPerTypeLevel5TradingAmountField.BYTE_LENGTH;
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
        if (!designatedBidLevel1Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel1PriceField.BYTE_LENGTH;
        if (!designatedBidLevel1RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel1RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel1Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel1IsinField.BYTE_LENGTH;
        if (!designatedBidLevel2Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel2PriceField.BYTE_LENGTH;
        if (!designatedBidLevel2RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel2RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel2Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel2IsinField.BYTE_LENGTH;
        if (!designatedBidLevel3Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel3PriceField.BYTE_LENGTH;
        if (!designatedBidLevel3RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel3RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel3Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel3IsinField.BYTE_LENGTH;
        if (!designatedBidLevel4Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel4PriceField.BYTE_LENGTH;
        if (!designatedBidLevel4RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel4RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel4Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel4IsinField.BYTE_LENGTH;
        if (!designatedBidLevel5Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel5PriceField.BYTE_LENGTH;
        if (!designatedBidLevel5RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel5RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel5Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel5IsinField.BYTE_LENGTH;
        if (!designatedBidLevel6Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel6PriceField.BYTE_LENGTH;
        if (!designatedBidLevel6RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel6RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel6Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel6IsinField.BYTE_LENGTH;
        if (!designatedBidLevel7Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel7PriceField.BYTE_LENGTH;
        if (!designatedBidLevel7RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel7RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel7Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel7IsinField.BYTE_LENGTH;
        if (!designatedBidLevel8Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel8PriceField.BYTE_LENGTH;
        if (!designatedBidLevel8RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel8RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel8Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel8IsinField.BYTE_LENGTH;
        if (!designatedBidLevel9Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel9PriceField.BYTE_LENGTH;
        if (!designatedBidLevel9RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel9RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel9Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel9IsinField.BYTE_LENGTH;
        if (!designatedBidLevel10Price.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel10PriceField.BYTE_LENGTH;
        if (!designatedBidLevel10RepoRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel10RepoRemainingQuantityField.BYTE_LENGTH;
        if (!designatedBidLevel10Isin.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBidLevel10IsinField.BYTE_LENGTH;
        if (!designatedBestBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedBestBidPriceField.BYTE_LENGTH;
        if (!netBidPerTypeTotalRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += NetBidPerTypeTotalRemainingQuantityField.BYTE_LENGTH;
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
        cursor = askRepoTypeCode.encode(data, cursor);
        cursor = askDurationOfTermRepo.encode(data, cursor);
        cursor = bidRepoTypeCode.encode(data, cursor);
        cursor = bidDurationOfTermRepo.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = todaysHigh.encode(data, cursor);
        cursor = todaysLow.encode(data, cursor);
        cursor = categoryOpeningPrice.encode(data, cursor);
        cursor = categoryTodaysHigh.encode(data, cursor);
        cursor = categoryTodaysLow.encode(data, cursor);
        cursor = accumulatedTradingVolumeLong.encode(data, cursor);
        cursor = accumulatedTradingValueLong.encode(data, cursor);
        cursor = categoryAccumulatedTradingVolume.encode(data, cursor);
        cursor = categoryAccumulatedTradingValue.encode(data, cursor);
        cursor = askLevel1Price.encode(data, cursor);
        cursor = bidLevel1Price.encode(data, cursor);
        cursor = askLevel1RemainingQuantity.encode(data, cursor);
        cursor = bidLevel1RemainingQuantity.encode(data, cursor);
        cursor = askLevel1TradingAmount.encode(data, cursor);
        cursor = totalBidLevel1Price.encode(data, cursor);
        cursor = totalBidLevel1RemainingQuantity.encode(data, cursor);
        cursor = bidLevel1IncludingGc.encode(data, cursor);
        cursor = askPerTypeLevel1Price.encode(data, cursor);
        cursor = bidPerTypeLevel1Price.encode(data, cursor);
        cursor = askPerTypeLevel1RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel1RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel1TradingAmount.encode(data, cursor);
        cursor = askLevel2Price.encode(data, cursor);
        cursor = bidLevel2Price.encode(data, cursor);
        cursor = askLevel2RemainingQuantity.encode(data, cursor);
        cursor = bidLevel2RemainingQuantity.encode(data, cursor);
        cursor = askLevel2TradingAmount.encode(data, cursor);
        cursor = totalBidLevel2Price.encode(data, cursor);
        cursor = totalBidLevel2RemainingQuantity.encode(data, cursor);
        cursor = bidLevel2IncludingGc.encode(data, cursor);
        cursor = askPerTypeLevel2Price.encode(data, cursor);
        cursor = bidPerTypeLevel2Price.encode(data, cursor);
        cursor = askPerTypeLevel2RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel2RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel2TradingAmount.encode(data, cursor);
        cursor = askLevel3Price.encode(data, cursor);
        cursor = bidLevel3Price.encode(data, cursor);
        cursor = askLevel3RemainingQuantity.encode(data, cursor);
        cursor = bidLevel3RemainingQuantity.encode(data, cursor);
        cursor = askLevel3TradingAmount.encode(data, cursor);
        cursor = totalBidLevel3Price.encode(data, cursor);
        cursor = totalBidLevel3RemainingQuantity.encode(data, cursor);
        cursor = bidLevel3IncludingGc.encode(data, cursor);
        cursor = askPerTypeLevel3Price.encode(data, cursor);
        cursor = bidPerTypeLevel3Price.encode(data, cursor);
        cursor = askPerTypeLevel3RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel3RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel3TradingAmount.encode(data, cursor);
        cursor = askLevel4Price.encode(data, cursor);
        cursor = bidLevel4Price.encode(data, cursor);
        cursor = askLevel4RemainingQuantity.encode(data, cursor);
        cursor = bidLevel4RemainingQuantity.encode(data, cursor);
        cursor = askLevel4TradingAmount.encode(data, cursor);
        cursor = totalBidLevel4Price.encode(data, cursor);
        cursor = totalBidLevel4RemainingQuantity.encode(data, cursor);
        cursor = bidLevel4IncludingGc.encode(data, cursor);
        cursor = askPerTypeLevel4Price.encode(data, cursor);
        cursor = bidPerTypeLevel4Price.encode(data, cursor);
        cursor = askPerTypeLevel4RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel4RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel4TradingAmount.encode(data, cursor);
        cursor = askLevel5Price.encode(data, cursor);
        cursor = bidLevel5Price.encode(data, cursor);
        cursor = askLevel5RemainingQuantity.encode(data, cursor);
        cursor = bidLevel5RemainingQuantity.encode(data, cursor);
        cursor = askLevel5TradingAmount.encode(data, cursor);
        cursor = totalBidLevel5Price.encode(data, cursor);
        cursor = totalBidLevel5RemainingQuantity.encode(data, cursor);
        cursor = bidLevel5IncludingGc.encode(data, cursor);
        cursor = askPerTypeLevel5Price.encode(data, cursor);
        cursor = bidPerTypeLevel5Price.encode(data, cursor);
        cursor = askPerTypeLevel5RemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeLevel5RemainingQuantity.encode(data, cursor);
        cursor = askPerTypeLevel5TradingAmount.encode(data, cursor);
        cursor = askTotalRemainingQuantity.encode(data, cursor);
        cursor = bidTotalRemainingQuantity.encode(data, cursor);
        cursor = askPerTypeTotalRemainingQuantity.encode(data, cursor);
        cursor = bidPerTypeTotalRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel1Price.encode(data, cursor);
        cursor = designatedBidLevel1RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel1Isin.encode(data, cursor);
        cursor = designatedBidLevel2Price.encode(data, cursor);
        cursor = designatedBidLevel2RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel2Isin.encode(data, cursor);
        cursor = designatedBidLevel3Price.encode(data, cursor);
        cursor = designatedBidLevel3RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel3Isin.encode(data, cursor);
        cursor = designatedBidLevel4Price.encode(data, cursor);
        cursor = designatedBidLevel4RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel4Isin.encode(data, cursor);
        cursor = designatedBidLevel5Price.encode(data, cursor);
        cursor = designatedBidLevel5RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel5Isin.encode(data, cursor);
        cursor = designatedBidLevel6Price.encode(data, cursor);
        cursor = designatedBidLevel6RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel6Isin.encode(data, cursor);
        cursor = designatedBidLevel7Price.encode(data, cursor);
        cursor = designatedBidLevel7RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel7Isin.encode(data, cursor);
        cursor = designatedBidLevel8Price.encode(data, cursor);
        cursor = designatedBidLevel8RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel8Isin.encode(data, cursor);
        cursor = designatedBidLevel9Price.encode(data, cursor);
        cursor = designatedBidLevel9RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel9Isin.encode(data, cursor);
        cursor = designatedBidLevel10Price.encode(data, cursor);
        cursor = designatedBidLevel10RepoRemainingQuantity.encode(data, cursor);
        cursor = designatedBidLevel10Isin.encode(data, cursor);
        cursor = designatedBestBidPrice.encode(data, cursor);
        cursor = netBidPerTypeTotalRemainingQuantity.encode(data, cursor);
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
            case "AskRepoTypeCode" -> Optional.of(askRepoTypeCode);
            case "AskDurationOfTermRepo" -> Optional.of(askDurationOfTermRepo);
            case "BidRepoTypeCode" -> Optional.of(bidRepoTypeCode);
            case "BidDurationOfTermRepo" -> Optional.of(bidDurationOfTermRepo);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "TodaysHigh" -> Optional.of(todaysHigh);
            case "TodaysLow" -> Optional.of(todaysLow);
            case "CategoryOpeningPrice" -> Optional.of(categoryOpeningPrice);
            case "CategoryTodaysHigh" -> Optional.of(categoryTodaysHigh);
            case "CategoryTodaysLow" -> Optional.of(categoryTodaysLow);
            case "AccumulatedTradingVolumeLong" -> Optional.of(accumulatedTradingVolumeLong);
            case "AccumulatedTradingValueLong" -> Optional.of(accumulatedTradingValueLong);
            case "CategoryAccumulatedTradingVolume" -> Optional.of(categoryAccumulatedTradingVolume);
            case "CategoryAccumulatedTradingValue" -> Optional.of(categoryAccumulatedTradingValue);
            case "AskLevel1Price" -> Optional.of(askLevel1Price);
            case "BidLevel1Price" -> Optional.of(bidLevel1Price);
            case "AskLevel1RemainingQuantity" -> Optional.of(askLevel1RemainingQuantity);
            case "BidLevel1RemainingQuantity" -> Optional.of(bidLevel1RemainingQuantity);
            case "AskLevel1TradingAmount" -> Optional.of(askLevel1TradingAmount);
            case "TotalBidLevel1Price" -> Optional.of(totalBidLevel1Price);
            case "TotalBidLevel1RemainingQuantity" -> Optional.of(totalBidLevel1RemainingQuantity);
            case "BidLevel1IncludingGc" -> Optional.of(bidLevel1IncludingGc);
            case "AskPerTypeLevel1Price" -> Optional.of(askPerTypeLevel1Price);
            case "BidPerTypeLevel1Price" -> Optional.of(bidPerTypeLevel1Price);
            case "AskPerTypeLevel1RemainingQuantity" -> Optional.of(askPerTypeLevel1RemainingQuantity);
            case "BidPerTypeLevel1RemainingQuantity" -> Optional.of(bidPerTypeLevel1RemainingQuantity);
            case "AskPerTypeLevel1TradingAmount" -> Optional.of(askPerTypeLevel1TradingAmount);
            case "AskLevel2Price" -> Optional.of(askLevel2Price);
            case "BidLevel2Price" -> Optional.of(bidLevel2Price);
            case "AskLevel2RemainingQuantity" -> Optional.of(askLevel2RemainingQuantity);
            case "BidLevel2RemainingQuantity" -> Optional.of(bidLevel2RemainingQuantity);
            case "AskLevel2TradingAmount" -> Optional.of(askLevel2TradingAmount);
            case "TotalBidLevel2Price" -> Optional.of(totalBidLevel2Price);
            case "TotalBidLevel2RemainingQuantity" -> Optional.of(totalBidLevel2RemainingQuantity);
            case "BidLevel2IncludingGc" -> Optional.of(bidLevel2IncludingGc);
            case "AskPerTypeLevel2Price" -> Optional.of(askPerTypeLevel2Price);
            case "BidPerTypeLevel2Price" -> Optional.of(bidPerTypeLevel2Price);
            case "AskPerTypeLevel2RemainingQuantity" -> Optional.of(askPerTypeLevel2RemainingQuantity);
            case "BidPerTypeLevel2RemainingQuantity" -> Optional.of(bidPerTypeLevel2RemainingQuantity);
            case "AskPerTypeLevel2TradingAmount" -> Optional.of(askPerTypeLevel2TradingAmount);
            case "AskLevel3Price" -> Optional.of(askLevel3Price);
            case "BidLevel3Price" -> Optional.of(bidLevel3Price);
            case "AskLevel3RemainingQuantity" -> Optional.of(askLevel3RemainingQuantity);
            case "BidLevel3RemainingQuantity" -> Optional.of(bidLevel3RemainingQuantity);
            case "AskLevel3TradingAmount" -> Optional.of(askLevel3TradingAmount);
            case "TotalBidLevel3Price" -> Optional.of(totalBidLevel3Price);
            case "TotalBidLevel3RemainingQuantity" -> Optional.of(totalBidLevel3RemainingQuantity);
            case "BidLevel3IncludingGc" -> Optional.of(bidLevel3IncludingGc);
            case "AskPerTypeLevel3Price" -> Optional.of(askPerTypeLevel3Price);
            case "BidPerTypeLevel3Price" -> Optional.of(bidPerTypeLevel3Price);
            case "AskPerTypeLevel3RemainingQuantity" -> Optional.of(askPerTypeLevel3RemainingQuantity);
            case "BidPerTypeLevel3RemainingQuantity" -> Optional.of(bidPerTypeLevel3RemainingQuantity);
            case "AskPerTypeLevel3TradingAmount" -> Optional.of(askPerTypeLevel3TradingAmount);
            case "AskLevel4Price" -> Optional.of(askLevel4Price);
            case "BidLevel4Price" -> Optional.of(bidLevel4Price);
            case "AskLevel4RemainingQuantity" -> Optional.of(askLevel4RemainingQuantity);
            case "BidLevel4RemainingQuantity" -> Optional.of(bidLevel4RemainingQuantity);
            case "AskLevel4TradingAmount" -> Optional.of(askLevel4TradingAmount);
            case "TotalBidLevel4Price" -> Optional.of(totalBidLevel4Price);
            case "TotalBidLevel4RemainingQuantity" -> Optional.of(totalBidLevel4RemainingQuantity);
            case "BidLevel4IncludingGc" -> Optional.of(bidLevel4IncludingGc);
            case "AskPerTypeLevel4Price" -> Optional.of(askPerTypeLevel4Price);
            case "BidPerTypeLevel4Price" -> Optional.of(bidPerTypeLevel4Price);
            case "AskPerTypeLevel4RemainingQuantity" -> Optional.of(askPerTypeLevel4RemainingQuantity);
            case "BidPerTypeLevel4RemainingQuantity" -> Optional.of(bidPerTypeLevel4RemainingQuantity);
            case "AskPerTypeLevel4TradingAmount" -> Optional.of(askPerTypeLevel4TradingAmount);
            case "AskLevel5Price" -> Optional.of(askLevel5Price);
            case "BidLevel5Price" -> Optional.of(bidLevel5Price);
            case "AskLevel5RemainingQuantity" -> Optional.of(askLevel5RemainingQuantity);
            case "BidLevel5RemainingQuantity" -> Optional.of(bidLevel5RemainingQuantity);
            case "AskLevel5TradingAmount" -> Optional.of(askLevel5TradingAmount);
            case "TotalBidLevel5Price" -> Optional.of(totalBidLevel5Price);
            case "TotalBidLevel5RemainingQuantity" -> Optional.of(totalBidLevel5RemainingQuantity);
            case "BidLevel5IncludingGc" -> Optional.of(bidLevel5IncludingGc);
            case "AskPerTypeLevel5Price" -> Optional.of(askPerTypeLevel5Price);
            case "BidPerTypeLevel5Price" -> Optional.of(bidPerTypeLevel5Price);
            case "AskPerTypeLevel5RemainingQuantity" -> Optional.of(askPerTypeLevel5RemainingQuantity);
            case "BidPerTypeLevel5RemainingQuantity" -> Optional.of(bidPerTypeLevel5RemainingQuantity);
            case "AskPerTypeLevel5TradingAmount" -> Optional.of(askPerTypeLevel5TradingAmount);
            case "AskTotalRemainingQuantity" -> Optional.of(askTotalRemainingQuantity);
            case "BidTotalRemainingQuantity" -> Optional.of(bidTotalRemainingQuantity);
            case "AskPerTypeTotalRemainingQuantity" -> Optional.of(askPerTypeTotalRemainingQuantity);
            case "BidPerTypeTotalRemainingQuantity" -> Optional.of(bidPerTypeTotalRemainingQuantity);
            case "DesignatedBidLevel1Price" -> Optional.of(designatedBidLevel1Price);
            case "DesignatedBidLevel1RepoRemainingQuantity" -> Optional.of(designatedBidLevel1RepoRemainingQuantity);
            case "DesignatedBidLevel1Isin" -> Optional.of(designatedBidLevel1Isin);
            case "DesignatedBidLevel2Price" -> Optional.of(designatedBidLevel2Price);
            case "DesignatedBidLevel2RepoRemainingQuantity" -> Optional.of(designatedBidLevel2RepoRemainingQuantity);
            case "DesignatedBidLevel2Isin" -> Optional.of(designatedBidLevel2Isin);
            case "DesignatedBidLevel3Price" -> Optional.of(designatedBidLevel3Price);
            case "DesignatedBidLevel3RepoRemainingQuantity" -> Optional.of(designatedBidLevel3RepoRemainingQuantity);
            case "DesignatedBidLevel3Isin" -> Optional.of(designatedBidLevel3Isin);
            case "DesignatedBidLevel4Price" -> Optional.of(designatedBidLevel4Price);
            case "DesignatedBidLevel4RepoRemainingQuantity" -> Optional.of(designatedBidLevel4RepoRemainingQuantity);
            case "DesignatedBidLevel4Isin" -> Optional.of(designatedBidLevel4Isin);
            case "DesignatedBidLevel5Price" -> Optional.of(designatedBidLevel5Price);
            case "DesignatedBidLevel5RepoRemainingQuantity" -> Optional.of(designatedBidLevel5RepoRemainingQuantity);
            case "DesignatedBidLevel5Isin" -> Optional.of(designatedBidLevel5Isin);
            case "DesignatedBidLevel6Price" -> Optional.of(designatedBidLevel6Price);
            case "DesignatedBidLevel6RepoRemainingQuantity" -> Optional.of(designatedBidLevel6RepoRemainingQuantity);
            case "DesignatedBidLevel6Isin" -> Optional.of(designatedBidLevel6Isin);
            case "DesignatedBidLevel7Price" -> Optional.of(designatedBidLevel7Price);
            case "DesignatedBidLevel7RepoRemainingQuantity" -> Optional.of(designatedBidLevel7RepoRemainingQuantity);
            case "DesignatedBidLevel7Isin" -> Optional.of(designatedBidLevel7Isin);
            case "DesignatedBidLevel8Price" -> Optional.of(designatedBidLevel8Price);
            case "DesignatedBidLevel8RepoRemainingQuantity" -> Optional.of(designatedBidLevel8RepoRemainingQuantity);
            case "DesignatedBidLevel8Isin" -> Optional.of(designatedBidLevel8Isin);
            case "DesignatedBidLevel9Price" -> Optional.of(designatedBidLevel9Price);
            case "DesignatedBidLevel9RepoRemainingQuantity" -> Optional.of(designatedBidLevel9RepoRemainingQuantity);
            case "DesignatedBidLevel9Isin" -> Optional.of(designatedBidLevel9Isin);
            case "DesignatedBidLevel10Price" -> Optional.of(designatedBidLevel10Price);
            case "DesignatedBidLevel10RepoRemainingQuantity" -> Optional.of(designatedBidLevel10RepoRemainingQuantity);
            case "DesignatedBidLevel10Isin" -> Optional.of(designatedBidLevel10Isin);
            case "DesignatedBestBidPrice" -> Optional.of(designatedBestBidPrice);
            case "NetBidPerTypeTotalRemainingQuantity" -> Optional.of(netBidPerTypeTotalRemainingQuantity);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RepoOrderFilledPlusQuoteMessage message)) {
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
        if (!(other instanceof RepoOrderFilledPlusQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
