package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AccumulatedTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AccumulatedTradingVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AskPriceValidCountsField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AskTotalVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BidPriceValidCountsField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BidTotalVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BoardIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.DistantMonthContractTradingPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.FinalAskBidTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.LowerLimitOfDynamicPriceRangeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.NearbyMonthContractTradingPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.OpeningPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.PreviousPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.ProcessingTimeOfTradingSystemField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.SessionIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.TodaysHighField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.TodaysLowField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.TradingPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.TradingVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.UpperLimitOfDynamicPriceRangeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.groups.FiveLevelsEntry;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.groups.FiveLevelsList;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.PrintOptions;

/**
 * Represents the DerivativesOrderFilledPlusQuoteFiveLevelsMessage message from the NightDerivatives protocol.
 *
 * <p>Derivatives Order Filled plus Quote (Five levels). Trade print followed by full five-level quote state.</p>
 */
public final class DerivativesOrderFilledPlusQuoteFiveLevelsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 426;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Derivatives Order Filled Plus Quote Five Levels Message";

    /**
     * The number of entries that FiveLevels carries on the wire.
     */
    public static final int FIVE_LEVELS_COUNT = 5;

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
     * A trading price of nearby month (a component of a futures spread).
     */
    private final NearbyMonthContractTradingPriceField nearbyMonthContractTradingPrice = new NearbyMonthContractTradingPriceField();

    /**
     * A trading price of distant month (a component of a futures spread).
     */
    private final DistantMonthContractTradingPriceField distantMonthContractTradingPrice = new DistantMonthContractTradingPriceField();

    /**
     * The first price that a security traded upon the opening of the regular session.
     */
    private final OpeningPriceField openingPrice = new OpeningPriceField();

    /**
     * The highest price at which an instrument traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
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
    private final AccumulatedTradingValueField accumulatedTradingValue = new AccumulatedTradingValueField();

    /**
     * Ask/Bid Type Code space: order filled with single price 0: N/A 1: ASK 2: BID.
     */
    private final FinalAskBidTypeCodeField finalAskBidTypeCode = new FinalAskBidTypeCodeField();

    /**
     * Upper Limit of Dynamic Price Range.
     */
    private final UpperLimitOfDynamicPriceRangeField upperLimitOfDynamicPriceRange = new UpperLimitOfDynamicPriceRangeField();

    /**
     * Lower Limit of Dynamic Price Range.
     */
    private final LowerLimitOfDynamicPriceRangeField lowerLimitOfDynamicPriceRange = new LowerLimitOfDynamicPriceRangeField();

    /**
     * Ask Total Volume.
     */
    private final AskTotalVolumeField askTotalVolume = new AskTotalVolumeField();

    /**
     * Bid Total Volume.
     */
    private final BidTotalVolumeField bidTotalVolume = new BidTotalVolumeField();

    /**
     * Ask Price_ Valid Counts.
     */
    private final AskPriceValidCountsField askPriceValidCounts = new AskPriceValidCountsField();

    /**
     * Bid Price_ Valid Counts.
     */
    private final BidPriceValidCountsField bidPriceValidCounts = new BidPriceValidCountsField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * One of the book's best 5 levels: price, volume and order count of each side (empty level: volume 0)
     */
    private final FiveLevelsList fiveLevels = new FiveLevelsList(FIVE_LEVELS_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, sessionId, isinCode, aDesignatedNumberForAnIssue, processingTimeOfTradingSystem, tradingPrice, tradingVolume, nearbyMonthContractTradingPrice, distantMonthContractTradingPrice, openingPrice, todaysHigh, todaysLow, previousPrice, accumulatedTradingVolume, accumulatedTradingValue, finalAskBidTypeCode, upperLimitOfDynamicPriceRange, lowerLimitOfDynamicPriceRange, askTotalVolume, bidTotalVolume, askPriceValidCounts, bidPriceValidCounts, endKeyword);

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
     * A trading price of nearby month (a component of a futures spread).
     *
     * @return the NearbyMonthContractTradingPrice field
     */
    public NearbyMonthContractTradingPriceField nearbyMonthContractTradingPrice() {
        return nearbyMonthContractTradingPrice;
    }

    /**
     * A trading price of distant month (a component of a futures spread).
     *
     * @return the DistantMonthContractTradingPrice field
     */
    public DistantMonthContractTradingPriceField distantMonthContractTradingPrice() {
        return distantMonthContractTradingPrice;
    }

    /**
     * The first price that a security traded upon the opening of the regular session.
     *
     * @return the OpeningPrice field
     */
    public OpeningPriceField openingPrice() {
        return openingPrice;
    }

    /**
     * The highest price at which an instrument traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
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
     * @return the AccumulatedTradingValue field
     */
    public AccumulatedTradingValueField accumulatedTradingValue() {
        return accumulatedTradingValue;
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
     * Upper Limit of Dynamic Price Range.
     *
     * @return the UpperLimitOfDynamicPriceRange field
     */
    public UpperLimitOfDynamicPriceRangeField upperLimitOfDynamicPriceRange() {
        return upperLimitOfDynamicPriceRange;
    }

    /**
     * Lower Limit of Dynamic Price Range.
     *
     * @return the LowerLimitOfDynamicPriceRange field
     */
    public LowerLimitOfDynamicPriceRangeField lowerLimitOfDynamicPriceRange() {
        return lowerLimitOfDynamicPriceRange;
    }

    /**
     * Ask Total Volume.
     *
     * @return the AskTotalVolume field
     */
    public AskTotalVolumeField askTotalVolume() {
        return askTotalVolume;
    }

    /**
     * Bid Total Volume.
     *
     * @return the BidTotalVolume field
     */
    public BidTotalVolumeField bidTotalVolume() {
        return bidTotalVolume;
    }

    /**
     * Ask Price_ Valid Counts.
     *
     * @return the AskPriceValidCounts field
     */
    public AskPriceValidCountsField askPriceValidCounts() {
        return askPriceValidCounts;
    }

    /**
     * Bid Price_ Valid Counts.
     *
     * @return the BidPriceValidCounts field
     */
    public BidPriceValidCountsField bidPriceValidCounts() {
        return bidPriceValidCounts;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    /**
     * One of the book's best 5 levels: price, volume and order count of each side (empty level: volume 0)
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the FiveLevels entries
     */
    public FiveLevelsList fiveLevels() {
        return fiveLevels;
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
        if (!nearbyMonthContractTradingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += NearbyMonthContractTradingPriceField.BYTE_LENGTH;
        if (!distantMonthContractTradingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DistantMonthContractTradingPriceField.BYTE_LENGTH;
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
        if (!previousPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousPriceField.BYTE_LENGTH;
        if (!accumulatedTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingVolumeField.BYTE_LENGTH;
        if (!accumulatedTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingValueField.BYTE_LENGTH;
        if (!finalAskBidTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += FinalAskBidTypeCodeField.BYTE_LENGTH;
        if (!upperLimitOfDynamicPriceRange.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLimitOfDynamicPriceRangeField.BYTE_LENGTH;
        if (!lowerLimitOfDynamicPriceRange.parse(data, cursor)) {
            return false;
        }
        cursor += LowerLimitOfDynamicPriceRangeField.BYTE_LENGTH;
        if (!fiveLevels.parse(data, cursor, end - 29, FIVE_LEVELS_COUNT)) {
            return false;
        }
        cursor += fiveLevels.byteLength();
        if (!askTotalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AskTotalVolumeField.BYTE_LENGTH;
        if (!bidTotalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BidTotalVolumeField.BYTE_LENGTH;
        if (!askPriceValidCounts.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceValidCountsField.BYTE_LENGTH;
        if (!bidPriceValidCounts.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceValidCountsField.BYTE_LENGTH;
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
        cursor = nearbyMonthContractTradingPrice.encode(data, cursor);
        cursor = distantMonthContractTradingPrice.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = todaysHigh.encode(data, cursor);
        cursor = todaysLow.encode(data, cursor);
        cursor = previousPrice.encode(data, cursor);
        cursor = accumulatedTradingVolume.encode(data, cursor);
        cursor = accumulatedTradingValue.encode(data, cursor);
        cursor = finalAskBidTypeCode.encode(data, cursor);
        cursor = upperLimitOfDynamicPriceRange.encode(data, cursor);
        cursor = lowerLimitOfDynamicPriceRange.encode(data, cursor);
        cursor = fiveLevels.encode(data, cursor);
        cursor = askTotalVolume.encode(data, cursor);
        cursor = bidTotalVolume.encode(data, cursor);
        cursor = askPriceValidCounts.encode(data, cursor);
        cursor = bidPriceValidCounts.encode(data, cursor);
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
        fiveLevels.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return fiveLevels.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!fiveLevels.isValid()) {
            return false;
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
        if (!messageSequenceNumber.isDecoded()) {
            return Optional.of(messageSequenceNumber);
        }
        if (!boardId.isDecoded()) {
            return Optional.of(boardId);
        }
        if (!sessionId.isDecoded()) {
            return Optional.of(sessionId);
        }
        if (!isinCode.isDecoded()) {
            return Optional.of(isinCode);
        }
        if (!aDesignatedNumberForAnIssue.isDecoded()) {
            return Optional.of(aDesignatedNumberForAnIssue);
        }
        if (!processingTimeOfTradingSystem.isDecoded()) {
            return Optional.of(processingTimeOfTradingSystem);
        }
        if (!tradingPrice.isDecoded()) {
            return Optional.of(tradingPrice);
        }
        if (!tradingVolume.isDecoded()) {
            return Optional.of(tradingVolume);
        }
        if (!nearbyMonthContractTradingPrice.isDecoded()) {
            return Optional.of(nearbyMonthContractTradingPrice);
        }
        if (!distantMonthContractTradingPrice.isDecoded()) {
            return Optional.of(distantMonthContractTradingPrice);
        }
        if (!openingPrice.isDecoded()) {
            return Optional.of(openingPrice);
        }
        if (!todaysHigh.isDecoded()) {
            return Optional.of(todaysHigh);
        }
        if (!todaysLow.isDecoded()) {
            return Optional.of(todaysLow);
        }
        if (!previousPrice.isDecoded()) {
            return Optional.of(previousPrice);
        }
        if (!accumulatedTradingVolume.isDecoded()) {
            return Optional.of(accumulatedTradingVolume);
        }
        if (!accumulatedTradingValue.isDecoded()) {
            return Optional.of(accumulatedTradingValue);
        }
        if (!finalAskBidTypeCode.isDecoded()) {
            return Optional.of(finalAskBidTypeCode);
        }
        if (!upperLimitOfDynamicPriceRange.isDecoded()) {
            return Optional.of(upperLimitOfDynamicPriceRange);
        }
        if (!lowerLimitOfDynamicPriceRange.isDecoded()) {
            return Optional.of(lowerLimitOfDynamicPriceRange);
        }
        if (!fiveLevels.isDecoded()) {
            return fiveLevels.failedEntry().flatMap(FiveLevelsEntry::failedAt);
        }
        if (!askTotalVolume.isDecoded()) {
            return Optional.of(askTotalVolume);
        }
        if (!bidTotalVolume.isDecoded()) {
            return Optional.of(bidTotalVolume);
        }
        if (!askPriceValidCounts.isDecoded()) {
            return Optional.of(askPriceValidCounts);
        }
        if (!bidPriceValidCounts.isDecoded()) {
            return Optional.of(bidPriceValidCounts);
        }
        if (!endKeyword.isDecoded()) {
            return Optional.of(endKeyword);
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
            case "NearbyMonthContractTradingPrice" -> Optional.of(nearbyMonthContractTradingPrice);
            case "DistantMonthContractTradingPrice" -> Optional.of(distantMonthContractTradingPrice);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "TodaysHigh" -> Optional.of(todaysHigh);
            case "TodaysLow" -> Optional.of(todaysLow);
            case "PreviousPrice" -> Optional.of(previousPrice);
            case "AccumulatedTradingVolume" -> Optional.of(accumulatedTradingVolume);
            case "AccumulatedTradingValue" -> Optional.of(accumulatedTradingValue);
            case "FinalAskBidTypeCode" -> Optional.of(finalAskBidTypeCode);
            case "UpperLimitOfDynamicPriceRange" -> Optional.of(upperLimitOfDynamicPriceRange);
            case "LowerLimitOfDynamicPriceRange" -> Optional.of(lowerLimitOfDynamicPriceRange);
            case "AskTotalVolume" -> Optional.of(askTotalVolume);
            case "BidTotalVolume" -> Optional.of(bidTotalVolume);
            case "AskPriceValidCounts" -> Optional.of(askPriceValidCounts);
            case "BidPriceValidCounts" -> Optional.of(bidPriceValidCounts);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DerivativesOrderFilledPlusQuoteFiveLevelsMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(fiveLevels.diffFields(message.fiveLevels));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            fiveLevels.toFormattedString(builder, options);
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
        fiveLevels.toFormattedString(builder, nested);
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
        if (!(other instanceof DerivativesOrderFilledPlusQuoteFiveLevelsMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && fiveLevels.equals(message.fiveLevels);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, fiveLevels);
    }
}
