package omi.koscom.mdcsrealtime.commodities.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AccumulatedTradingValueLongField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AccumulatedTradingVolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel10PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel10VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel1PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel1VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel2PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel2VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel3PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel3VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel4PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel4VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel5PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel5VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel6PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel6VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel7PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel7VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel8PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel8VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel9PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskLevel9VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel10PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel10VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel1PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel1VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel2PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel2VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel3PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel3VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel4PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel4VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel5PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel5VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel6PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel6VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel7PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel7VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel8PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel8VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel9PriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidLevel9VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BoardIdField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.FinalAskBidTypeCodeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel10VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel1VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel2VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel3VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel4VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel5VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel6VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel7VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel8VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpAskLevel9VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel10VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel1VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel2VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel3VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel4VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel5VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel6VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel7VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel8VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpBidLevel9VolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LpHoldingQuantityField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.OpeningPriceLongField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.PreviousPriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ProcessingTimeOfTradingSystemField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.SessionIdField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TodaysHighField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TodaysLowField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TotalAskVolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TotalBidVolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TradingPriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TradingVolumeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.PrintOptions;

/**
 * Represents the SpotGoldOrderFilledPlusQuoteMessage message from the Commodities protocol.
 *
 * <p>Spot Gold Order Filled plus Quote. Trade print followed by full quote state.</p>
 */
public final class SpotGoldOrderFilledPlusQuoteMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 882;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Spot Gold Order Filled Plus Quote Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     */
    private final SessionIdField sessionId = new SessionIdField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * HHMMSSuuuuuu.
     */
    private final ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem = new ProcessingTimeOfTradingSystemField();

    /**
     * The price at which a security is currently selling in the market.
     */
    private final TradingPriceField tradingPrice = new TradingPriceField();

    /**
     * Trading volume.
     */
    private final TradingVolumeField tradingVolume = new TradingVolumeField();

    /**
     * The first price that a security traded upon the opening of the regular session.
     */
    private final OpeningPriceLongField openingPriceLong = new OpeningPriceLongField();

    /**
     * The highest price at which an issue traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
     */
    private final TodaysHighField todaysHigh = new TodaysHighField();

    /**
     * The lowest price or index at which an issue traded during the course of a day, week, month or year.
     */
    private final TodaysLowField todaysLow = new TodaysLowField();

    /**
     * A trading price made right before the final trading price as of now but with a differenct value. E.g.) 10 am: 90 KRW, 10:10 a.m: 100 KRW, 10:20 a.m (now): 100 -&gt; the previous price is 90 KRW.
     */
    private final PreviousPriceField previousPrice = new PreviousPriceField();

    /**
     * Accumulated Trading Volume.
     */
    private final AccumulatedTradingVolumeField accumulatedTradingVolume = new AccumulatedTradingVolumeField();

    /**
     * Accumulated trading value Trading value=trading amount*trading price.
     */
    private final AccumulatedTradingValueLongField accumulatedTradingValueLong = new AccumulatedTradingValueLongField();

    /**
     * Ask/Bid Type Code space: order filled with single price 0: N/A 1: ASK 2: BID.
     */
    private final FinalAskBidTypeCodeField finalAskBidTypeCode = new FinalAskBidTypeCodeField();

    /**
     * LP holding quantity per each account.
     */
    private final LpHoldingQuantityField lpHoldingQuantity = new LpHoldingQuantityField();

    /**
     * The best ask.
     */
    private final AskLevel1PriceField askLevel1Price = new AskLevel1PriceField();

    /**
     * The best bid.
     */
    private final BidLevel1PriceField bidLevel1Price = new BidLevel1PriceField();

    /**
     * The best ask volume.
     */
    private final AskLevel1VolumeField askLevel1Volume = new AskLevel1VolumeField();

    /**
     * The best bid volume.
     */
    private final BidLevel1VolumeField bidLevel1Volume = new BidLevel1VolumeField();

    /**
     * LP_The best ask volume.
     */
    private final LpAskLevel1VolumeField lpAskLevel1Volume = new LpAskLevel1VolumeField();

    /**
     * LP_The best bid volume.
     */
    private final LpBidLevel1VolumeField lpBidLevel1Volume = new LpBidLevel1VolumeField();

    /**
     * The second highest ask price.
     */
    private final AskLevel2PriceField askLevel2Price = new AskLevel2PriceField();

    /**
     * The second lowest bid price.
     */
    private final BidLevel2PriceField bidLevel2Price = new BidLevel2PriceField();

    /**
     * The second highest ask volume.
     */
    private final AskLevel2VolumeField askLevel2Volume = new AskLevel2VolumeField();

    /**
     * The second lowest bid volume.
     */
    private final BidLevel2VolumeField bidLevel2Volume = new BidLevel2VolumeField();

    /**
     * LP_The second highest ask volume.
     */
    private final LpAskLevel2VolumeField lpAskLevel2Volume = new LpAskLevel2VolumeField();

    /**
     * LP_The second lowest bid volume.
     */
    private final LpBidLevel2VolumeField lpBidLevel2Volume = new LpBidLevel2VolumeField();

    /**
     * The third highest ask price.
     */
    private final AskLevel3PriceField askLevel3Price = new AskLevel3PriceField();

    /**
     * The third lowest bid price.
     */
    private final BidLevel3PriceField bidLevel3Price = new BidLevel3PriceField();

    /**
     * The third highest ask volume.
     */
    private final AskLevel3VolumeField askLevel3Volume = new AskLevel3VolumeField();

    /**
     * The third lowest bid volume.
     */
    private final BidLevel3VolumeField bidLevel3Volume = new BidLevel3VolumeField();

    /**
     * LP_The third highest ask volume.
     */
    private final LpAskLevel3VolumeField lpAskLevel3Volume = new LpAskLevel3VolumeField();

    /**
     * LP_The third lowest bid volume.
     */
    private final LpBidLevel3VolumeField lpBidLevel3Volume = new LpBidLevel3VolumeField();

    /**
     * The fourth highest ask price.
     */
    private final AskLevel4PriceField askLevel4Price = new AskLevel4PriceField();

    /**
     * The fourth lowest bid price.
     */
    private final BidLevel4PriceField bidLevel4Price = new BidLevel4PriceField();

    /**
     * The fourth highest ask volume.
     */
    private final AskLevel4VolumeField askLevel4Volume = new AskLevel4VolumeField();

    /**
     * The fourth lowest bid volume.
     */
    private final BidLevel4VolumeField bidLevel4Volume = new BidLevel4VolumeField();

    /**
     * LP_The fourth highest ask volume.
     */
    private final LpAskLevel4VolumeField lpAskLevel4Volume = new LpAskLevel4VolumeField();

    /**
     * LP_The fourth lowest bid volume.
     */
    private final LpBidLevel4VolumeField lpBidLevel4Volume = new LpBidLevel4VolumeField();

    /**
     * The fifth highest ask price.
     */
    private final AskLevel5PriceField askLevel5Price = new AskLevel5PriceField();

    /**
     * The fifth lowest bid price.
     */
    private final BidLevel5PriceField bidLevel5Price = new BidLevel5PriceField();

    /**
     * The fifth highest ask volume.
     */
    private final AskLevel5VolumeField askLevel5Volume = new AskLevel5VolumeField();

    /**
     * The fifth lowest bid volume.
     */
    private final BidLevel5VolumeField bidLevel5Volume = new BidLevel5VolumeField();

    /**
     * LP_The fifth highest ask volume.
     */
    private final LpAskLevel5VolumeField lpAskLevel5Volume = new LpAskLevel5VolumeField();

    /**
     * LP_The fifth lowest bid volume.
     */
    private final LpBidLevel5VolumeField lpBidLevel5Volume = new LpBidLevel5VolumeField();

    /**
     * The sixth highest ask price.
     */
    private final AskLevel6PriceField askLevel6Price = new AskLevel6PriceField();

    /**
     * The sixth lowest bid price.
     */
    private final BidLevel6PriceField bidLevel6Price = new BidLevel6PriceField();

    /**
     * The sixth highest ask volume.
     */
    private final AskLevel6VolumeField askLevel6Volume = new AskLevel6VolumeField();

    /**
     * The sixth lowest bid volume.
     */
    private final BidLevel6VolumeField bidLevel6Volume = new BidLevel6VolumeField();

    /**
     * LP_The sixth highest ask volume.
     */
    private final LpAskLevel6VolumeField lpAskLevel6Volume = new LpAskLevel6VolumeField();

    /**
     * LP_The sixth lowest bid volume.
     */
    private final LpBidLevel6VolumeField lpBidLevel6Volume = new LpBidLevel6VolumeField();

    /**
     * The seventh highest ask price.
     */
    private final AskLevel7PriceField askLevel7Price = new AskLevel7PriceField();

    /**
     * The seventh lowest bid price.
     */
    private final BidLevel7PriceField bidLevel7Price = new BidLevel7PriceField();

    /**
     * The seventh highest ask volume.
     */
    private final AskLevel7VolumeField askLevel7Volume = new AskLevel7VolumeField();

    /**
     * The seventh lowest bid volume.
     */
    private final BidLevel7VolumeField bidLevel7Volume = new BidLevel7VolumeField();

    /**
     * LP_The seventh highest ask volume.
     */
    private final LpAskLevel7VolumeField lpAskLevel7Volume = new LpAskLevel7VolumeField();

    /**
     * LP_The seventh lowest bid volume.
     */
    private final LpBidLevel7VolumeField lpBidLevel7Volume = new LpBidLevel7VolumeField();

    /**
     * The eighth highest ask price.
     */
    private final AskLevel8PriceField askLevel8Price = new AskLevel8PriceField();

    /**
     * The eighth lowest bid price.
     */
    private final BidLevel8PriceField bidLevel8Price = new BidLevel8PriceField();

    /**
     * The eighth highest ask volume.
     */
    private final AskLevel8VolumeField askLevel8Volume = new AskLevel8VolumeField();

    /**
     * The eighth lowest bid volume.
     */
    private final BidLevel8VolumeField bidLevel8Volume = new BidLevel8VolumeField();

    /**
     * LP_The eighth highest ask volume.
     */
    private final LpAskLevel8VolumeField lpAskLevel8Volume = new LpAskLevel8VolumeField();

    /**
     * LP_The eighth lowest bid volume.
     */
    private final LpBidLevel8VolumeField lpBidLevel8Volume = new LpBidLevel8VolumeField();

    /**
     * The ninth highest ask price.
     */
    private final AskLevel9PriceField askLevel9Price = new AskLevel9PriceField();

    /**
     * The ninth lowest bid price.
     */
    private final BidLevel9PriceField bidLevel9Price = new BidLevel9PriceField();

    /**
     * The ninth highest ask volume.
     */
    private final AskLevel9VolumeField askLevel9Volume = new AskLevel9VolumeField();

    /**
     * The ninth lowest bid volume.
     */
    private final BidLevel9VolumeField bidLevel9Volume = new BidLevel9VolumeField();

    /**
     * LP_The ninth highest ask volume.
     */
    private final LpAskLevel9VolumeField lpAskLevel9Volume = new LpAskLevel9VolumeField();

    /**
     * LP_The ninth lowest bid volume.
     */
    private final LpBidLevel9VolumeField lpBidLevel9Volume = new LpBidLevel9VolumeField();

    /**
     * The tenth highest ask price.
     */
    private final AskLevel10PriceField askLevel10Price = new AskLevel10PriceField();

    /**
     * The tenth lowest bid price.
     */
    private final BidLevel10PriceField bidLevel10Price = new BidLevel10PriceField();

    /**
     * The tenth highest ask volume.
     */
    private final AskLevel10VolumeField askLevel10Volume = new AskLevel10VolumeField();

    /**
     * The tenth lowest bid volume.
     */
    private final BidLevel10VolumeField bidLevel10Volume = new BidLevel10VolumeField();

    /**
     * LP_The tenth highest ask volume.
     */
    private final LpAskLevel10VolumeField lpAskLevel10Volume = new LpAskLevel10VolumeField();

    /**
     * LP_The tenth lowest bid volume.
     */
    private final LpBidLevel10VolumeField lpBidLevel10Volume = new LpBidLevel10VolumeField();

    /**
     * Total ask volume.
     */
    private final TotalAskVolumeField totalAskVolume = new TotalAskVolumeField();

    /**
     * Total bid volume.
     */
    private final TotalBidVolumeField totalBidVolume = new TotalBidVolumeField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, sessionId, isinCode, aDesignatedNumberForAnIssue, processingTimeOfTradingSystem, tradingPrice, tradingVolume, openingPriceLong, todaysHigh, todaysLow, previousPrice, accumulatedTradingVolume, accumulatedTradingValueLong, finalAskBidTypeCode, lpHoldingQuantity, askLevel1Price, bidLevel1Price, askLevel1Volume, bidLevel1Volume, lpAskLevel1Volume, lpBidLevel1Volume, askLevel2Price, bidLevel2Price, askLevel2Volume, bidLevel2Volume, lpAskLevel2Volume, lpBidLevel2Volume, askLevel3Price, bidLevel3Price, askLevel3Volume, bidLevel3Volume, lpAskLevel3Volume, lpBidLevel3Volume, askLevel4Price, bidLevel4Price, askLevel4Volume, bidLevel4Volume, lpAskLevel4Volume, lpBidLevel4Volume, askLevel5Price, bidLevel5Price, askLevel5Volume, bidLevel5Volume, lpAskLevel5Volume, lpBidLevel5Volume, askLevel6Price, bidLevel6Price, askLevel6Volume, bidLevel6Volume, lpAskLevel6Volume, lpBidLevel6Volume, askLevel7Price, bidLevel7Price, askLevel7Volume, bidLevel7Volume, lpAskLevel7Volume, lpBidLevel7Volume, askLevel8Price, bidLevel8Price, askLevel8Volume, bidLevel8Volume, lpAskLevel8Volume, lpBidLevel8Volume, askLevel9Price, bidLevel9Price, askLevel9Volume, bidLevel9Volume, lpAskLevel9Volume, lpBidLevel9Volume, askLevel10Price, bidLevel10Price, askLevel10Volume, bidLevel10Volume, lpAskLevel10Volume, lpBidLevel10Volume, totalAskVolume, totalBidVolume, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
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
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * HHMMSSuuuuuu.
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
     * Trading volume.
     *
     * @return the TradingVolume field
     */
    public TradingVolumeField tradingVolume() {
        return tradingVolume;
    }

    /**
     * The first price that a security traded upon the opening of the regular session.
     *
     * @return the OpeningPriceLong field
     */
    public OpeningPriceLongField openingPriceLong() {
        return openingPriceLong;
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
     * A trading price made right before the final trading price as of now but with a differenct value. E.g.) 10 am: 90 KRW, 10:10 a.m: 100 KRW, 10:20 a.m (now): 100 -&gt; the previous price is 90 KRW.
     *
     * @return the PreviousPrice field
     */
    public PreviousPriceField previousPrice() {
        return previousPrice;
    }

    /**
     * Accumulated Trading Volume.
     *
     * @return the AccumulatedTradingVolume field
     */
    public AccumulatedTradingVolumeField accumulatedTradingVolume() {
        return accumulatedTradingVolume;
    }

    /**
     * Accumulated trading value Trading value=trading amount*trading price.
     *
     * @return the AccumulatedTradingValueLong field
     */
    public AccumulatedTradingValueLongField accumulatedTradingValueLong() {
        return accumulatedTradingValueLong;
    }

    /**
     * Ask/Bid Type Code space: order filled with single price 0: N/A 1: ASK 2: BID.
     *
     * @return the FinalAskBidTypeCode field
     */
    public FinalAskBidTypeCodeField finalAskBidTypeCode() {
        return finalAskBidTypeCode;
    }

    /**
     * LP holding quantity per each account.
     *
     * @return the LpHoldingQuantity field
     */
    public LpHoldingQuantityField lpHoldingQuantity() {
        return lpHoldingQuantity;
    }

    /**
     * The best ask.
     *
     * @return the AskLevel1Price field
     */
    public AskLevel1PriceField askLevel1Price() {
        return askLevel1Price;
    }

    /**
     * The best bid.
     *
     * @return the BidLevel1Price field
     */
    public BidLevel1PriceField bidLevel1Price() {
        return bidLevel1Price;
    }

    /**
     * The best ask volume.
     *
     * @return the AskLevel1Volume field
     */
    public AskLevel1VolumeField askLevel1Volume() {
        return askLevel1Volume;
    }

    /**
     * The best bid volume.
     *
     * @return the BidLevel1Volume field
     */
    public BidLevel1VolumeField bidLevel1Volume() {
        return bidLevel1Volume;
    }

    /**
     * LP_The best ask volume.
     *
     * @return the LpAskLevel1Volume field
     */
    public LpAskLevel1VolumeField lpAskLevel1Volume() {
        return lpAskLevel1Volume;
    }

    /**
     * LP_The best bid volume.
     *
     * @return the LpBidLevel1Volume field
     */
    public LpBidLevel1VolumeField lpBidLevel1Volume() {
        return lpBidLevel1Volume;
    }

    /**
     * The second highest ask price.
     *
     * @return the AskLevel2Price field
     */
    public AskLevel2PriceField askLevel2Price() {
        return askLevel2Price;
    }

    /**
     * The second lowest bid price.
     *
     * @return the BidLevel2Price field
     */
    public BidLevel2PriceField bidLevel2Price() {
        return bidLevel2Price;
    }

    /**
     * The second highest ask volume.
     *
     * @return the AskLevel2Volume field
     */
    public AskLevel2VolumeField askLevel2Volume() {
        return askLevel2Volume;
    }

    /**
     * The second lowest bid volume.
     *
     * @return the BidLevel2Volume field
     */
    public BidLevel2VolumeField bidLevel2Volume() {
        return bidLevel2Volume;
    }

    /**
     * LP_The second highest ask volume.
     *
     * @return the LpAskLevel2Volume field
     */
    public LpAskLevel2VolumeField lpAskLevel2Volume() {
        return lpAskLevel2Volume;
    }

    /**
     * LP_The second lowest bid volume.
     *
     * @return the LpBidLevel2Volume field
     */
    public LpBidLevel2VolumeField lpBidLevel2Volume() {
        return lpBidLevel2Volume;
    }

    /**
     * The third highest ask price.
     *
     * @return the AskLevel3Price field
     */
    public AskLevel3PriceField askLevel3Price() {
        return askLevel3Price;
    }

    /**
     * The third lowest bid price.
     *
     * @return the BidLevel3Price field
     */
    public BidLevel3PriceField bidLevel3Price() {
        return bidLevel3Price;
    }

    /**
     * The third highest ask volume.
     *
     * @return the AskLevel3Volume field
     */
    public AskLevel3VolumeField askLevel3Volume() {
        return askLevel3Volume;
    }

    /**
     * The third lowest bid volume.
     *
     * @return the BidLevel3Volume field
     */
    public BidLevel3VolumeField bidLevel3Volume() {
        return bidLevel3Volume;
    }

    /**
     * LP_The third highest ask volume.
     *
     * @return the LpAskLevel3Volume field
     */
    public LpAskLevel3VolumeField lpAskLevel3Volume() {
        return lpAskLevel3Volume;
    }

    /**
     * LP_The third lowest bid volume.
     *
     * @return the LpBidLevel3Volume field
     */
    public LpBidLevel3VolumeField lpBidLevel3Volume() {
        return lpBidLevel3Volume;
    }

    /**
     * The fourth highest ask price.
     *
     * @return the AskLevel4Price field
     */
    public AskLevel4PriceField askLevel4Price() {
        return askLevel4Price;
    }

    /**
     * The fourth lowest bid price.
     *
     * @return the BidLevel4Price field
     */
    public BidLevel4PriceField bidLevel4Price() {
        return bidLevel4Price;
    }

    /**
     * The fourth highest ask volume.
     *
     * @return the AskLevel4Volume field
     */
    public AskLevel4VolumeField askLevel4Volume() {
        return askLevel4Volume;
    }

    /**
     * The fourth lowest bid volume.
     *
     * @return the BidLevel4Volume field
     */
    public BidLevel4VolumeField bidLevel4Volume() {
        return bidLevel4Volume;
    }

    /**
     * LP_The fourth highest ask volume.
     *
     * @return the LpAskLevel4Volume field
     */
    public LpAskLevel4VolumeField lpAskLevel4Volume() {
        return lpAskLevel4Volume;
    }

    /**
     * LP_The fourth lowest bid volume.
     *
     * @return the LpBidLevel4Volume field
     */
    public LpBidLevel4VolumeField lpBidLevel4Volume() {
        return lpBidLevel4Volume;
    }

    /**
     * The fifth highest ask price.
     *
     * @return the AskLevel5Price field
     */
    public AskLevel5PriceField askLevel5Price() {
        return askLevel5Price;
    }

    /**
     * The fifth lowest bid price.
     *
     * @return the BidLevel5Price field
     */
    public BidLevel5PriceField bidLevel5Price() {
        return bidLevel5Price;
    }

    /**
     * The fifth highest ask volume.
     *
     * @return the AskLevel5Volume field
     */
    public AskLevel5VolumeField askLevel5Volume() {
        return askLevel5Volume;
    }

    /**
     * The fifth lowest bid volume.
     *
     * @return the BidLevel5Volume field
     */
    public BidLevel5VolumeField bidLevel5Volume() {
        return bidLevel5Volume;
    }

    /**
     * LP_The fifth highest ask volume.
     *
     * @return the LpAskLevel5Volume field
     */
    public LpAskLevel5VolumeField lpAskLevel5Volume() {
        return lpAskLevel5Volume;
    }

    /**
     * LP_The fifth lowest bid volume.
     *
     * @return the LpBidLevel5Volume field
     */
    public LpBidLevel5VolumeField lpBidLevel5Volume() {
        return lpBidLevel5Volume;
    }

    /**
     * The sixth highest ask price.
     *
     * @return the AskLevel6Price field
     */
    public AskLevel6PriceField askLevel6Price() {
        return askLevel6Price;
    }

    /**
     * The sixth lowest bid price.
     *
     * @return the BidLevel6Price field
     */
    public BidLevel6PriceField bidLevel6Price() {
        return bidLevel6Price;
    }

    /**
     * The sixth highest ask volume.
     *
     * @return the AskLevel6Volume field
     */
    public AskLevel6VolumeField askLevel6Volume() {
        return askLevel6Volume;
    }

    /**
     * The sixth lowest bid volume.
     *
     * @return the BidLevel6Volume field
     */
    public BidLevel6VolumeField bidLevel6Volume() {
        return bidLevel6Volume;
    }

    /**
     * LP_The sixth highest ask volume.
     *
     * @return the LpAskLevel6Volume field
     */
    public LpAskLevel6VolumeField lpAskLevel6Volume() {
        return lpAskLevel6Volume;
    }

    /**
     * LP_The sixth lowest bid volume.
     *
     * @return the LpBidLevel6Volume field
     */
    public LpBidLevel6VolumeField lpBidLevel6Volume() {
        return lpBidLevel6Volume;
    }

    /**
     * The seventh highest ask price.
     *
     * @return the AskLevel7Price field
     */
    public AskLevel7PriceField askLevel7Price() {
        return askLevel7Price;
    }

    /**
     * The seventh lowest bid price.
     *
     * @return the BidLevel7Price field
     */
    public BidLevel7PriceField bidLevel7Price() {
        return bidLevel7Price;
    }

    /**
     * The seventh highest ask volume.
     *
     * @return the AskLevel7Volume field
     */
    public AskLevel7VolumeField askLevel7Volume() {
        return askLevel7Volume;
    }

    /**
     * The seventh lowest bid volume.
     *
     * @return the BidLevel7Volume field
     */
    public BidLevel7VolumeField bidLevel7Volume() {
        return bidLevel7Volume;
    }

    /**
     * LP_The seventh highest ask volume.
     *
     * @return the LpAskLevel7Volume field
     */
    public LpAskLevel7VolumeField lpAskLevel7Volume() {
        return lpAskLevel7Volume;
    }

    /**
     * LP_The seventh lowest bid volume.
     *
     * @return the LpBidLevel7Volume field
     */
    public LpBidLevel7VolumeField lpBidLevel7Volume() {
        return lpBidLevel7Volume;
    }

    /**
     * The eighth highest ask price.
     *
     * @return the AskLevel8Price field
     */
    public AskLevel8PriceField askLevel8Price() {
        return askLevel8Price;
    }

    /**
     * The eighth lowest bid price.
     *
     * @return the BidLevel8Price field
     */
    public BidLevel8PriceField bidLevel8Price() {
        return bidLevel8Price;
    }

    /**
     * The eighth highest ask volume.
     *
     * @return the AskLevel8Volume field
     */
    public AskLevel8VolumeField askLevel8Volume() {
        return askLevel8Volume;
    }

    /**
     * The eighth lowest bid volume.
     *
     * @return the BidLevel8Volume field
     */
    public BidLevel8VolumeField bidLevel8Volume() {
        return bidLevel8Volume;
    }

    /**
     * LP_The eighth highest ask volume.
     *
     * @return the LpAskLevel8Volume field
     */
    public LpAskLevel8VolumeField lpAskLevel8Volume() {
        return lpAskLevel8Volume;
    }

    /**
     * LP_The eighth lowest bid volume.
     *
     * @return the LpBidLevel8Volume field
     */
    public LpBidLevel8VolumeField lpBidLevel8Volume() {
        return lpBidLevel8Volume;
    }

    /**
     * The ninth highest ask price.
     *
     * @return the AskLevel9Price field
     */
    public AskLevel9PriceField askLevel9Price() {
        return askLevel9Price;
    }

    /**
     * The ninth lowest bid price.
     *
     * @return the BidLevel9Price field
     */
    public BidLevel9PriceField bidLevel9Price() {
        return bidLevel9Price;
    }

    /**
     * The ninth highest ask volume.
     *
     * @return the AskLevel9Volume field
     */
    public AskLevel9VolumeField askLevel9Volume() {
        return askLevel9Volume;
    }

    /**
     * The ninth lowest bid volume.
     *
     * @return the BidLevel9Volume field
     */
    public BidLevel9VolumeField bidLevel9Volume() {
        return bidLevel9Volume;
    }

    /**
     * LP_The ninth highest ask volume.
     *
     * @return the LpAskLevel9Volume field
     */
    public LpAskLevel9VolumeField lpAskLevel9Volume() {
        return lpAskLevel9Volume;
    }

    /**
     * LP_The ninth lowest bid volume.
     *
     * @return the LpBidLevel9Volume field
     */
    public LpBidLevel9VolumeField lpBidLevel9Volume() {
        return lpBidLevel9Volume;
    }

    /**
     * The tenth highest ask price.
     *
     * @return the AskLevel10Price field
     */
    public AskLevel10PriceField askLevel10Price() {
        return askLevel10Price;
    }

    /**
     * The tenth lowest bid price.
     *
     * @return the BidLevel10Price field
     */
    public BidLevel10PriceField bidLevel10Price() {
        return bidLevel10Price;
    }

    /**
     * The tenth highest ask volume.
     *
     * @return the AskLevel10Volume field
     */
    public AskLevel10VolumeField askLevel10Volume() {
        return askLevel10Volume;
    }

    /**
     * The tenth lowest bid volume.
     *
     * @return the BidLevel10Volume field
     */
    public BidLevel10VolumeField bidLevel10Volume() {
        return bidLevel10Volume;
    }

    /**
     * LP_The tenth highest ask volume.
     *
     * @return the LpAskLevel10Volume field
     */
    public LpAskLevel10VolumeField lpAskLevel10Volume() {
        return lpAskLevel10Volume;
    }

    /**
     * LP_The tenth lowest bid volume.
     *
     * @return the LpBidLevel10Volume field
     */
    public LpBidLevel10VolumeField lpBidLevel10Volume() {
        return lpBidLevel10Volume;
    }

    /**
     * Total ask volume.
     *
     * @return the TotalAskVolume field
     */
    public TotalAskVolumeField totalAskVolume() {
        return totalAskVolume;
    }

    /**
     * Total bid volume.
     *
     * @return the TotalBidVolume field
     */
    public TotalBidVolumeField totalBidVolume() {
        return totalBidVolume;
    }

    /**
     * End of text sentinel (0xFF).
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
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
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
        if (!openingPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceLongField.BYTE_LENGTH;
        if (!todaysHigh.parse(data, cursor)) {
            return false;
        }
        cursor += TodaysHighField.BYTE_LENGTH;
        if (!todaysLow.parse(data, cursor)) {
            return false;
        }
        cursor += TodaysLowField.BYTE_LENGTH;
        if (!previousPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousPriceField.BYTE_LENGTH;
        if (!accumulatedTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingVolumeField.BYTE_LENGTH;
        if (!accumulatedTradingValueLong.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingValueLongField.BYTE_LENGTH;
        if (!finalAskBidTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += FinalAskBidTypeCodeField.BYTE_LENGTH;
        if (!lpHoldingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += LpHoldingQuantityField.BYTE_LENGTH;
        if (!askLevel1Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel1PriceField.BYTE_LENGTH;
        if (!bidLevel1Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel1PriceField.BYTE_LENGTH;
        if (!askLevel1Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel1VolumeField.BYTE_LENGTH;
        if (!bidLevel1Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel1VolumeField.BYTE_LENGTH;
        if (!lpAskLevel1Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel1VolumeField.BYTE_LENGTH;
        if (!lpBidLevel1Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel1VolumeField.BYTE_LENGTH;
        if (!askLevel2Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel2PriceField.BYTE_LENGTH;
        if (!bidLevel2Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel2PriceField.BYTE_LENGTH;
        if (!askLevel2Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel2VolumeField.BYTE_LENGTH;
        if (!bidLevel2Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel2VolumeField.BYTE_LENGTH;
        if (!lpAskLevel2Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel2VolumeField.BYTE_LENGTH;
        if (!lpBidLevel2Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel2VolumeField.BYTE_LENGTH;
        if (!askLevel3Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel3PriceField.BYTE_LENGTH;
        if (!bidLevel3Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel3PriceField.BYTE_LENGTH;
        if (!askLevel3Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel3VolumeField.BYTE_LENGTH;
        if (!bidLevel3Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel3VolumeField.BYTE_LENGTH;
        if (!lpAskLevel3Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel3VolumeField.BYTE_LENGTH;
        if (!lpBidLevel3Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel3VolumeField.BYTE_LENGTH;
        if (!askLevel4Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel4PriceField.BYTE_LENGTH;
        if (!bidLevel4Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel4PriceField.BYTE_LENGTH;
        if (!askLevel4Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel4VolumeField.BYTE_LENGTH;
        if (!bidLevel4Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel4VolumeField.BYTE_LENGTH;
        if (!lpAskLevel4Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel4VolumeField.BYTE_LENGTH;
        if (!lpBidLevel4Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel4VolumeField.BYTE_LENGTH;
        if (!askLevel5Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel5PriceField.BYTE_LENGTH;
        if (!bidLevel5Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel5PriceField.BYTE_LENGTH;
        if (!askLevel5Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel5VolumeField.BYTE_LENGTH;
        if (!bidLevel5Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel5VolumeField.BYTE_LENGTH;
        if (!lpAskLevel5Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel5VolumeField.BYTE_LENGTH;
        if (!lpBidLevel5Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel5VolumeField.BYTE_LENGTH;
        if (!askLevel6Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel6PriceField.BYTE_LENGTH;
        if (!bidLevel6Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel6PriceField.BYTE_LENGTH;
        if (!askLevel6Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel6VolumeField.BYTE_LENGTH;
        if (!bidLevel6Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel6VolumeField.BYTE_LENGTH;
        if (!lpAskLevel6Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel6VolumeField.BYTE_LENGTH;
        if (!lpBidLevel6Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel6VolumeField.BYTE_LENGTH;
        if (!askLevel7Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel7PriceField.BYTE_LENGTH;
        if (!bidLevel7Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel7PriceField.BYTE_LENGTH;
        if (!askLevel7Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel7VolumeField.BYTE_LENGTH;
        if (!bidLevel7Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel7VolumeField.BYTE_LENGTH;
        if (!lpAskLevel7Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel7VolumeField.BYTE_LENGTH;
        if (!lpBidLevel7Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel7VolumeField.BYTE_LENGTH;
        if (!askLevel8Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel8PriceField.BYTE_LENGTH;
        if (!bidLevel8Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel8PriceField.BYTE_LENGTH;
        if (!askLevel8Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel8VolumeField.BYTE_LENGTH;
        if (!bidLevel8Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel8VolumeField.BYTE_LENGTH;
        if (!lpAskLevel8Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel8VolumeField.BYTE_LENGTH;
        if (!lpBidLevel8Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel8VolumeField.BYTE_LENGTH;
        if (!askLevel9Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel9PriceField.BYTE_LENGTH;
        if (!bidLevel9Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel9PriceField.BYTE_LENGTH;
        if (!askLevel9Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel9VolumeField.BYTE_LENGTH;
        if (!bidLevel9Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel9VolumeField.BYTE_LENGTH;
        if (!lpAskLevel9Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel9VolumeField.BYTE_LENGTH;
        if (!lpBidLevel9Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel9VolumeField.BYTE_LENGTH;
        if (!askLevel10Price.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel10PriceField.BYTE_LENGTH;
        if (!bidLevel10Price.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel10PriceField.BYTE_LENGTH;
        if (!askLevel10Volume.parse(data, cursor)) {
            return false;
        }
        cursor += AskLevel10VolumeField.BYTE_LENGTH;
        if (!bidLevel10Volume.parse(data, cursor)) {
            return false;
        }
        cursor += BidLevel10VolumeField.BYTE_LENGTH;
        if (!lpAskLevel10Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpAskLevel10VolumeField.BYTE_LENGTH;
        if (!lpBidLevel10Volume.parse(data, cursor)) {
            return false;
        }
        cursor += LpBidLevel10VolumeField.BYTE_LENGTH;
        if (!totalAskVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TotalAskVolumeField.BYTE_LENGTH;
        if (!totalBidVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidVolumeField.BYTE_LENGTH;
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
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = processingTimeOfTradingSystem.encode(data, cursor);
        cursor = tradingPrice.encode(data, cursor);
        cursor = tradingVolume.encode(data, cursor);
        cursor = openingPriceLong.encode(data, cursor);
        cursor = todaysHigh.encode(data, cursor);
        cursor = todaysLow.encode(data, cursor);
        cursor = previousPrice.encode(data, cursor);
        cursor = accumulatedTradingVolume.encode(data, cursor);
        cursor = accumulatedTradingValueLong.encode(data, cursor);
        cursor = finalAskBidTypeCode.encode(data, cursor);
        cursor = lpHoldingQuantity.encode(data, cursor);
        cursor = askLevel1Price.encode(data, cursor);
        cursor = bidLevel1Price.encode(data, cursor);
        cursor = askLevel1Volume.encode(data, cursor);
        cursor = bidLevel1Volume.encode(data, cursor);
        cursor = lpAskLevel1Volume.encode(data, cursor);
        cursor = lpBidLevel1Volume.encode(data, cursor);
        cursor = askLevel2Price.encode(data, cursor);
        cursor = bidLevel2Price.encode(data, cursor);
        cursor = askLevel2Volume.encode(data, cursor);
        cursor = bidLevel2Volume.encode(data, cursor);
        cursor = lpAskLevel2Volume.encode(data, cursor);
        cursor = lpBidLevel2Volume.encode(data, cursor);
        cursor = askLevel3Price.encode(data, cursor);
        cursor = bidLevel3Price.encode(data, cursor);
        cursor = askLevel3Volume.encode(data, cursor);
        cursor = bidLevel3Volume.encode(data, cursor);
        cursor = lpAskLevel3Volume.encode(data, cursor);
        cursor = lpBidLevel3Volume.encode(data, cursor);
        cursor = askLevel4Price.encode(data, cursor);
        cursor = bidLevel4Price.encode(data, cursor);
        cursor = askLevel4Volume.encode(data, cursor);
        cursor = bidLevel4Volume.encode(data, cursor);
        cursor = lpAskLevel4Volume.encode(data, cursor);
        cursor = lpBidLevel4Volume.encode(data, cursor);
        cursor = askLevel5Price.encode(data, cursor);
        cursor = bidLevel5Price.encode(data, cursor);
        cursor = askLevel5Volume.encode(data, cursor);
        cursor = bidLevel5Volume.encode(data, cursor);
        cursor = lpAskLevel5Volume.encode(data, cursor);
        cursor = lpBidLevel5Volume.encode(data, cursor);
        cursor = askLevel6Price.encode(data, cursor);
        cursor = bidLevel6Price.encode(data, cursor);
        cursor = askLevel6Volume.encode(data, cursor);
        cursor = bidLevel6Volume.encode(data, cursor);
        cursor = lpAskLevel6Volume.encode(data, cursor);
        cursor = lpBidLevel6Volume.encode(data, cursor);
        cursor = askLevel7Price.encode(data, cursor);
        cursor = bidLevel7Price.encode(data, cursor);
        cursor = askLevel7Volume.encode(data, cursor);
        cursor = bidLevel7Volume.encode(data, cursor);
        cursor = lpAskLevel7Volume.encode(data, cursor);
        cursor = lpBidLevel7Volume.encode(data, cursor);
        cursor = askLevel8Price.encode(data, cursor);
        cursor = bidLevel8Price.encode(data, cursor);
        cursor = askLevel8Volume.encode(data, cursor);
        cursor = bidLevel8Volume.encode(data, cursor);
        cursor = lpAskLevel8Volume.encode(data, cursor);
        cursor = lpBidLevel8Volume.encode(data, cursor);
        cursor = askLevel9Price.encode(data, cursor);
        cursor = bidLevel9Price.encode(data, cursor);
        cursor = askLevel9Volume.encode(data, cursor);
        cursor = bidLevel9Volume.encode(data, cursor);
        cursor = lpAskLevel9Volume.encode(data, cursor);
        cursor = lpBidLevel9Volume.encode(data, cursor);
        cursor = askLevel10Price.encode(data, cursor);
        cursor = bidLevel10Price.encode(data, cursor);
        cursor = askLevel10Volume.encode(data, cursor);
        cursor = bidLevel10Volume.encode(data, cursor);
        cursor = lpAskLevel10Volume.encode(data, cursor);
        cursor = lpBidLevel10Volume.encode(data, cursor);
        cursor = totalAskVolume.encode(data, cursor);
        cursor = totalBidVolume.encode(data, cursor);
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
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "ProcessingTimeOfTradingSystem" -> Optional.of(processingTimeOfTradingSystem);
            case "TradingPrice" -> Optional.of(tradingPrice);
            case "TradingVolume" -> Optional.of(tradingVolume);
            case "OpeningPriceLong" -> Optional.of(openingPriceLong);
            case "TodaysHigh" -> Optional.of(todaysHigh);
            case "TodaysLow" -> Optional.of(todaysLow);
            case "PreviousPrice" -> Optional.of(previousPrice);
            case "AccumulatedTradingVolume" -> Optional.of(accumulatedTradingVolume);
            case "AccumulatedTradingValueLong" -> Optional.of(accumulatedTradingValueLong);
            case "FinalAskBidTypeCode" -> Optional.of(finalAskBidTypeCode);
            case "LpHoldingQuantity" -> Optional.of(lpHoldingQuantity);
            case "AskLevel1Price" -> Optional.of(askLevel1Price);
            case "BidLevel1Price" -> Optional.of(bidLevel1Price);
            case "AskLevel1Volume" -> Optional.of(askLevel1Volume);
            case "BidLevel1Volume" -> Optional.of(bidLevel1Volume);
            case "LpAskLevel1Volume" -> Optional.of(lpAskLevel1Volume);
            case "LpBidLevel1Volume" -> Optional.of(lpBidLevel1Volume);
            case "AskLevel2Price" -> Optional.of(askLevel2Price);
            case "BidLevel2Price" -> Optional.of(bidLevel2Price);
            case "AskLevel2Volume" -> Optional.of(askLevel2Volume);
            case "BidLevel2Volume" -> Optional.of(bidLevel2Volume);
            case "LpAskLevel2Volume" -> Optional.of(lpAskLevel2Volume);
            case "LpBidLevel2Volume" -> Optional.of(lpBidLevel2Volume);
            case "AskLevel3Price" -> Optional.of(askLevel3Price);
            case "BidLevel3Price" -> Optional.of(bidLevel3Price);
            case "AskLevel3Volume" -> Optional.of(askLevel3Volume);
            case "BidLevel3Volume" -> Optional.of(bidLevel3Volume);
            case "LpAskLevel3Volume" -> Optional.of(lpAskLevel3Volume);
            case "LpBidLevel3Volume" -> Optional.of(lpBidLevel3Volume);
            case "AskLevel4Price" -> Optional.of(askLevel4Price);
            case "BidLevel4Price" -> Optional.of(bidLevel4Price);
            case "AskLevel4Volume" -> Optional.of(askLevel4Volume);
            case "BidLevel4Volume" -> Optional.of(bidLevel4Volume);
            case "LpAskLevel4Volume" -> Optional.of(lpAskLevel4Volume);
            case "LpBidLevel4Volume" -> Optional.of(lpBidLevel4Volume);
            case "AskLevel5Price" -> Optional.of(askLevel5Price);
            case "BidLevel5Price" -> Optional.of(bidLevel5Price);
            case "AskLevel5Volume" -> Optional.of(askLevel5Volume);
            case "BidLevel5Volume" -> Optional.of(bidLevel5Volume);
            case "LpAskLevel5Volume" -> Optional.of(lpAskLevel5Volume);
            case "LpBidLevel5Volume" -> Optional.of(lpBidLevel5Volume);
            case "AskLevel6Price" -> Optional.of(askLevel6Price);
            case "BidLevel6Price" -> Optional.of(bidLevel6Price);
            case "AskLevel6Volume" -> Optional.of(askLevel6Volume);
            case "BidLevel6Volume" -> Optional.of(bidLevel6Volume);
            case "LpAskLevel6Volume" -> Optional.of(lpAskLevel6Volume);
            case "LpBidLevel6Volume" -> Optional.of(lpBidLevel6Volume);
            case "AskLevel7Price" -> Optional.of(askLevel7Price);
            case "BidLevel7Price" -> Optional.of(bidLevel7Price);
            case "AskLevel7Volume" -> Optional.of(askLevel7Volume);
            case "BidLevel7Volume" -> Optional.of(bidLevel7Volume);
            case "LpAskLevel7Volume" -> Optional.of(lpAskLevel7Volume);
            case "LpBidLevel7Volume" -> Optional.of(lpBidLevel7Volume);
            case "AskLevel8Price" -> Optional.of(askLevel8Price);
            case "BidLevel8Price" -> Optional.of(bidLevel8Price);
            case "AskLevel8Volume" -> Optional.of(askLevel8Volume);
            case "BidLevel8Volume" -> Optional.of(bidLevel8Volume);
            case "LpAskLevel8Volume" -> Optional.of(lpAskLevel8Volume);
            case "LpBidLevel8Volume" -> Optional.of(lpBidLevel8Volume);
            case "AskLevel9Price" -> Optional.of(askLevel9Price);
            case "BidLevel9Price" -> Optional.of(bidLevel9Price);
            case "AskLevel9Volume" -> Optional.of(askLevel9Volume);
            case "BidLevel9Volume" -> Optional.of(bidLevel9Volume);
            case "LpAskLevel9Volume" -> Optional.of(lpAskLevel9Volume);
            case "LpBidLevel9Volume" -> Optional.of(lpBidLevel9Volume);
            case "AskLevel10Price" -> Optional.of(askLevel10Price);
            case "BidLevel10Price" -> Optional.of(bidLevel10Price);
            case "AskLevel10Volume" -> Optional.of(askLevel10Volume);
            case "BidLevel10Volume" -> Optional.of(bidLevel10Volume);
            case "LpAskLevel10Volume" -> Optional.of(lpAskLevel10Volume);
            case "LpBidLevel10Volume" -> Optional.of(lpBidLevel10Volume);
            case "TotalAskVolume" -> Optional.of(totalAskVolume);
            case "TotalBidVolume" -> Optional.of(totalBidVolume);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SpotGoldOrderFilledPlusQuoteMessage message)) {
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
        if (!(other instanceof SpotGoldOrderFilledPlusQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
