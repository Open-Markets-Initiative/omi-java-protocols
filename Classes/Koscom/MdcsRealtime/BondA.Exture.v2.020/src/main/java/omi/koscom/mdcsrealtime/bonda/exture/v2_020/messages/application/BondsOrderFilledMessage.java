package omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AccumulatedTradingValueLongField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AccumulatedTradingVolumeLongField;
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
 * Represents the BondsOrderFilledMessage message from the BondA protocol.
 *
 * <p>Bonds Order Filled. Trade prints for KTB, Baby Bonds, and General Bonds.</p>
 */
public final class BondsOrderFilledMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 218;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bonds Order Filled Message";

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
     * A keyword indicating the end of a message. (%HFF)
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, sessionId, isinCode, processingTimeOfTradingSystem, tradingPrice, tradingVolume, tradingDate, tradingValue, bondYield, openingPrice, todaysHigh, todaysLow, yieldOpeningPrice, yieldTodaysHigh, yieldTodaysLow, accumulatedTradingVolumeLong, accumulatedTradingValueLong, settlementDate, endKeyword);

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
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondsOrderFilledMessage message)) {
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
        if (!(other instanceof BondsOrderFilledMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
