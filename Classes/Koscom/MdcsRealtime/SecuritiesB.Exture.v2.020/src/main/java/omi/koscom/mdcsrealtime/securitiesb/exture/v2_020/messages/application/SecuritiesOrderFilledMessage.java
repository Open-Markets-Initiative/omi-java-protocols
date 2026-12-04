package omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.APriceChangeAgainstThePreviousDayField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.AccumulatedTradingValueField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.AccumulatedTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.BoardIdField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.FinalAskBidTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.LpHoldingQuantityField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.OpeningPriceField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.PriceChangeAgainstPreviousDayField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.ProcessingTimeOfTradingSystemField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.SessionIdField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.TheBestAskField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.TheBestBidField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.TodaysHighField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.TodaysLowField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.TradingPriceField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.TradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesOrderFilledMessage message from the SecuritiesB protocol.
 *
 * <p>Securities Order Filled. Real-time trade prints with running totals for KOSPI/KOSDAQ/KONEX equities.</p>
 */
public final class SecuritiesOrderFilledMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 181;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Order Filled Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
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
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * HHMMSSuuuuuu
     */
    private final ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem = new ProcessingTimeOfTradingSystemField();

    /**
     * 0: Mark Impossible 1:high limit 2:ascended 3:unchanged 4:low limit 5:declined
     */
    private final PriceChangeAgainstPreviousDayField priceChangeAgainstPreviousDay = new PriceChangeAgainstPreviousDayField();

    /**
     * A Price change against the previous day
     */
    private final APriceChangeAgainstThePreviousDayField aPriceChangeAgainstThePreviousDay = new APriceChangeAgainstThePreviousDayField();

    /**
     * The price at which a security is currently selling in the market.
     */
    private final TradingPriceField tradingPrice = new TradingPriceField();

    /**
     * Trading volume.
     */
    private final TradingVolumeField tradingVolume = new TradingVolumeField();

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
     * Accumulated Trading Volume
     */
    private final AccumulatedTradingVolumeField accumulatedTradingVolume = new AccumulatedTradingVolumeField();

    /**
     * Accumulated trading value Trading value=trading amount*trading price
     */
    private final AccumulatedTradingValueField accumulatedTradingValue = new AccumulatedTradingValueField();

    /**
     * Ask/Bid Type Code space: order filled with single price 0: N/A 1: ASK 2: BID
     */
    private final FinalAskBidTypeCodeField finalAskBidTypeCode = new FinalAskBidTypeCodeField();

    /**
     * LP holding quantity per each account.
     */
    private final LpHoldingQuantityField lpHoldingQuantity = new LpHoldingQuantityField();

    /**
     * The lowest offer price.
     */
    private final TheBestAskField theBestAsk = new TheBestAskField();

    /**
     * The highest quoted bid.
     */
    private final TheBestBidField theBestBid = new TheBestBidField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, sessionId, isinCode, aDesignatedNumberForAnIssue, processingTimeOfTradingSystem, priceChangeAgainstPreviousDay, aPriceChangeAgainstThePreviousDay, tradingPrice, tradingVolume, openingPrice, todaysHigh, todaysLow, accumulatedTradingVolume, accumulatedTradingValue, finalAskBidTypeCode, lpHoldingQuantity, theBestAsk, theBestBid, endKeyword);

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
     * HHMMSSuuuuuu
     *
     * @return the ProcessingTimeOfTradingSystem field
     */
    public ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem() {
        return processingTimeOfTradingSystem;
    }

    /**
     * 0: Mark Impossible 1:high limit 2:ascended 3:unchanged 4:low limit 5:declined
     *
     * @return the PriceChangeAgainstPreviousDay field
     */
    public PriceChangeAgainstPreviousDayField priceChangeAgainstPreviousDay() {
        return priceChangeAgainstPreviousDay;
    }

    /**
     * A Price change against the previous day
     *
     * @return the APriceChangeAgainstThePreviousDay field
     */
    public APriceChangeAgainstThePreviousDayField aPriceChangeAgainstThePreviousDay() {
        return aPriceChangeAgainstThePreviousDay;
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
     * Accumulated Trading Volume
     *
     * @return the AccumulatedTradingVolume field
     */
    public AccumulatedTradingVolumeField accumulatedTradingVolume() {
        return accumulatedTradingVolume;
    }

    /**
     * Accumulated trading value Trading value=trading amount*trading price
     *
     * @return the AccumulatedTradingValue field
     */
    public AccumulatedTradingValueField accumulatedTradingValue() {
        return accumulatedTradingValue;
    }

    /**
     * Ask/Bid Type Code space: order filled with single price 0: N/A 1: ASK 2: BID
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
     * The lowest offer price.
     *
     * @return the TheBestAsk field
     */
    public TheBestAskField theBestAsk() {
        return theBestAsk;
    }

    /**
     * The highest quoted bid.
     *
     * @return the TheBestBid field
     */
    public TheBestBidField theBestBid() {
        return theBestBid;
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
        if (!priceChangeAgainstPreviousDay.parse(data, cursor)) {
            return false;
        }
        cursor += PriceChangeAgainstPreviousDayField.BYTE_LENGTH;
        if (!aPriceChangeAgainstThePreviousDay.parse(data, cursor)) {
            return false;
        }
        cursor += APriceChangeAgainstThePreviousDayField.BYTE_LENGTH;
        if (!tradingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradingPriceField.BYTE_LENGTH;
        if (!tradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TradingVolumeField.BYTE_LENGTH;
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
        if (!lpHoldingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += LpHoldingQuantityField.BYTE_LENGTH;
        if (!theBestAsk.parse(data, cursor)) {
            return false;
        }
        cursor += TheBestAskField.BYTE_LENGTH;
        if (!theBestBid.parse(data, cursor)) {
            return false;
        }
        cursor += TheBestBidField.BYTE_LENGTH;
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
        cursor = priceChangeAgainstPreviousDay.encode(data, cursor);
        cursor = aPriceChangeAgainstThePreviousDay.encode(data, cursor);
        cursor = tradingPrice.encode(data, cursor);
        cursor = tradingVolume.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = todaysHigh.encode(data, cursor);
        cursor = todaysLow.encode(data, cursor);
        cursor = accumulatedTradingVolume.encode(data, cursor);
        cursor = accumulatedTradingValue.encode(data, cursor);
        cursor = finalAskBidTypeCode.encode(data, cursor);
        cursor = lpHoldingQuantity.encode(data, cursor);
        cursor = theBestAsk.encode(data, cursor);
        cursor = theBestBid.encode(data, cursor);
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
            case "PriceChangeAgainstPreviousDay" -> Optional.of(priceChangeAgainstPreviousDay);
            case "APriceChangeAgainstThePreviousDay" -> Optional.of(aPriceChangeAgainstThePreviousDay);
            case "TradingPrice" -> Optional.of(tradingPrice);
            case "TradingVolume" -> Optional.of(tradingVolume);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "TodaysHigh" -> Optional.of(todaysHigh);
            case "TodaysLow" -> Optional.of(todaysLow);
            case "AccumulatedTradingVolume" -> Optional.of(accumulatedTradingVolume);
            case "AccumulatedTradingValue" -> Optional.of(accumulatedTradingValue);
            case "FinalAskBidTypeCode" -> Optional.of(finalAskBidTypeCode);
            case "LpHoldingQuantity" -> Optional.of(lpHoldingQuantity);
            case "TheBestAsk" -> Optional.of(theBestAsk);
            case "TheBestBid" -> Optional.of(theBestBid);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesOrderFilledMessage message)) {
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
        if (!(other instanceof SecuritiesOrderFilledMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
