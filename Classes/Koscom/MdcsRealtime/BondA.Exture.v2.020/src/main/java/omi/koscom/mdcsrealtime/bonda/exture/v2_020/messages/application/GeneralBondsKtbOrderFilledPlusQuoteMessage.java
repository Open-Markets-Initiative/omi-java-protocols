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
 * Represents the GeneralBondsKtbOrderFilledPlusQuoteMessage message from the BondA protocol.
 *
 * <p>General Bonds and KTB Order Filled plus Quote. Trade print followed by full multi-level quote state.</p>
 */
public final class GeneralBondsKtbOrderFilledPlusQuoteMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 638;

    /**
     * This message's declared name.
     */
    public static final String NAME = "General Bonds Ktb Order Filled Plus Quote Message";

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
     * Ask total remaining quantity
     */
    private final AskTotalRemainingQuantityField askTotalRemainingQuantity = new AskTotalRemainingQuantityField();

    /**
     * Bid total remaining quantity
     */
    private final BidTotalRemainingQuantityField bidTotalRemainingQuantity = new BidTotalRemainingQuantityField();

    /**
     * A keyword indicating the end of a message. (%HFF)
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, sessionId, isinCode, processingTimeOfTradingSystem, tradingPrice, tradingVolume, tradingDate, tradingValue, bondYield, openingPrice, todaysHigh, todaysLow, yieldOpeningPrice, yieldTodaysHigh, yieldTodaysLow, accumulatedTradingVolumeLong, accumulatedTradingValueLong, settlementDate, askLevel1Price, bidLevel1Price, askLevel1RemainingQuantity, bidLevel1RemainingQuantity, askLevel1Yield, bidLevel1Yield, askLevel2Price, bidLevel2Price, askLevel2RemainingQuantity, bidLevel2RemainingQuantity, askLevel2Yield, bidLevel2Yield, askLevel3Price, bidLevel3Price, askLevel3RemainingQuantity, bidLevel3RemainingQuantity, askLevel3Yield, bidLevel3Yield, askLevel4Price, bidLevel4Price, askLevel4RemainingQuantity, bidLevel4RemainingQuantity, askLevel4Yield, bidLevel4Yield, askLevel5Price, bidLevel5Price, askLevel5RemainingQuantity, bidLevel5RemainingQuantity, askLevel5Yield, bidLevel5Yield, askTotalRemainingQuantity, bidTotalRemainingQuantity, endKeyword);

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
        if (!askTotalRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskTotalRemainingQuantityField.BYTE_LENGTH;
        if (!bidTotalRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidTotalRemainingQuantityField.BYTE_LENGTH;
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
        cursor = askLevel2Price.encode(data, cursor);
        cursor = bidLevel2Price.encode(data, cursor);
        cursor = askLevel2RemainingQuantity.encode(data, cursor);
        cursor = bidLevel2RemainingQuantity.encode(data, cursor);
        cursor = askLevel2Yield.encode(data, cursor);
        cursor = bidLevel2Yield.encode(data, cursor);
        cursor = askLevel3Price.encode(data, cursor);
        cursor = bidLevel3Price.encode(data, cursor);
        cursor = askLevel3RemainingQuantity.encode(data, cursor);
        cursor = bidLevel3RemainingQuantity.encode(data, cursor);
        cursor = askLevel3Yield.encode(data, cursor);
        cursor = bidLevel3Yield.encode(data, cursor);
        cursor = askLevel4Price.encode(data, cursor);
        cursor = bidLevel4Price.encode(data, cursor);
        cursor = askLevel4RemainingQuantity.encode(data, cursor);
        cursor = bidLevel4RemainingQuantity.encode(data, cursor);
        cursor = askLevel4Yield.encode(data, cursor);
        cursor = bidLevel4Yield.encode(data, cursor);
        cursor = askLevel5Price.encode(data, cursor);
        cursor = bidLevel5Price.encode(data, cursor);
        cursor = askLevel5RemainingQuantity.encode(data, cursor);
        cursor = bidLevel5RemainingQuantity.encode(data, cursor);
        cursor = askLevel5Yield.encode(data, cursor);
        cursor = bidLevel5Yield.encode(data, cursor);
        cursor = askTotalRemainingQuantity.encode(data, cursor);
        cursor = bidTotalRemainingQuantity.encode(data, cursor);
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
            case "AskLevel2Price" -> Optional.of(askLevel2Price);
            case "BidLevel2Price" -> Optional.of(bidLevel2Price);
            case "AskLevel2RemainingQuantity" -> Optional.of(askLevel2RemainingQuantity);
            case "BidLevel2RemainingQuantity" -> Optional.of(bidLevel2RemainingQuantity);
            case "AskLevel2Yield" -> Optional.of(askLevel2Yield);
            case "BidLevel2Yield" -> Optional.of(bidLevel2Yield);
            case "AskLevel3Price" -> Optional.of(askLevel3Price);
            case "BidLevel3Price" -> Optional.of(bidLevel3Price);
            case "AskLevel3RemainingQuantity" -> Optional.of(askLevel3RemainingQuantity);
            case "BidLevel3RemainingQuantity" -> Optional.of(bidLevel3RemainingQuantity);
            case "AskLevel3Yield" -> Optional.of(askLevel3Yield);
            case "BidLevel3Yield" -> Optional.of(bidLevel3Yield);
            case "AskLevel4Price" -> Optional.of(askLevel4Price);
            case "BidLevel4Price" -> Optional.of(bidLevel4Price);
            case "AskLevel4RemainingQuantity" -> Optional.of(askLevel4RemainingQuantity);
            case "BidLevel4RemainingQuantity" -> Optional.of(bidLevel4RemainingQuantity);
            case "AskLevel4Yield" -> Optional.of(askLevel4Yield);
            case "BidLevel4Yield" -> Optional.of(bidLevel4Yield);
            case "AskLevel5Price" -> Optional.of(askLevel5Price);
            case "BidLevel5Price" -> Optional.of(bidLevel5Price);
            case "AskLevel5RemainingQuantity" -> Optional.of(askLevel5RemainingQuantity);
            case "BidLevel5RemainingQuantity" -> Optional.of(bidLevel5RemainingQuantity);
            case "AskLevel5Yield" -> Optional.of(askLevel5Yield);
            case "BidLevel5Yield" -> Optional.of(bidLevel5Yield);
            case "AskTotalRemainingQuantity" -> Optional.of(askTotalRemainingQuantity);
            case "BidTotalRemainingQuantity" -> Optional.of(bidTotalRemainingQuantity);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof GeneralBondsKtbOrderFilledPlusQuoteMessage message)) {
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
        if (!(other instanceof GeneralBondsKtbOrderFilledPlusQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
