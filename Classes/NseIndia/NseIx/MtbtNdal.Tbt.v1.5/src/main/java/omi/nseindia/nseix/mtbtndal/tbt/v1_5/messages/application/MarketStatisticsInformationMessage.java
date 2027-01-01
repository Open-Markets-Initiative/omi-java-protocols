package omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.ChangeInOpenInterestField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.ClosingPriceField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.LastTradedPriceField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.OpeningPriceField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.PreviousClosePriceField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.SessionIndicatorField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.SettlementPriceField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.StatisticsOpenInterestField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.TimestampField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.TokenField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.TotalTradedQuantityField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.TotalTradedValueField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.TradeHighPriceField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.TradeLowPriceField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.Field;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.Message;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.PrintOptions;

/**
 * Represents the MarketStatisticsInformationMessage message from the MtbtNdal protocol.
 *
 * <p>End of session market statistics (Bhavcopy), sent on Stream Id no. 99.</p>
 */
public final class MarketStatisticsInformationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'f';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market Statistics Information Message";

    /**
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Unique Contract Identifier
     */
    private final TokenField token = new TokenField();

    /**
     * Contract open price for the day
     */
    private final OpeningPriceField openingPrice = new OpeningPriceField();

    /**
     * Contract high price for the day
     */
    private final TradeHighPriceField tradeHighPrice = new TradeHighPriceField();

    /**
     * Contract low price for the day
     */
    private final TradeLowPriceField tradeLowPrice = new TradeLowPriceField();

    /**
     * Contract close price for the day
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Contract last traded price for the day
     */
    private final LastTradedPriceField lastTradedPrice = new LastTradedPriceField();

    /**
     * Contract previous day's close price
     */
    private final PreviousClosePriceField previousClosePrice = new PreviousClosePriceField();

    /**
     * Contract settlement price for the day; zero for the USAIDR instrument
     */
    private final SettlementPriceField settlementPrice = new SettlementPriceField();

    /**
     * Volume traded today for the contract
     */
    private final TotalTradedQuantityField totalTradedQuantity = new TotalTradedQuantityField();

    /**
     * Total traded value for the contract; divided by 10000 to get the value in USD, and by 100000 to get it in lakhs of USD
     */
    private final TotalTradedValueField totalTradedValue = new TotalTradedValueField();

    /**
     * Contract open interest; zero for the USAIDR instrument
     */
    private final StatisticsOpenInterestField statisticsOpenInterest = new StatisticsOpenInterestField();

    /**
     * Contract change in open interest; zero for the USAIDR instrument
     */
    private final ChangeInOpenInterestField changeInOpenInterest = new ChangeInOpenInterestField();

    /**
     * Trading session
     */
    private final SessionIndicatorField sessionIndicator = new SessionIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, token, openingPrice, tradeHighPrice, tradeLowPrice, closingPrice, lastTradedPrice, previousClosePrice, settlementPrice, totalTradedQuantity, totalTradedValue, statisticsOpenInterest, changeInOpenInterest, sessionIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Unique Contract Identifier
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Contract open price for the day
     *
     * @return the OpeningPrice field
     */
    public OpeningPriceField openingPrice() {
        return openingPrice;
    }

    /**
     * Contract high price for the day
     *
     * @return the TradeHighPrice field
     */
    public TradeHighPriceField tradeHighPrice() {
        return tradeHighPrice;
    }

    /**
     * Contract low price for the day
     *
     * @return the TradeLowPrice field
     */
    public TradeLowPriceField tradeLowPrice() {
        return tradeLowPrice;
    }

    /**
     * Contract close price for the day
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Contract last traded price for the day
     *
     * @return the LastTradedPrice field
     */
    public LastTradedPriceField lastTradedPrice() {
        return lastTradedPrice;
    }

    /**
     * Contract previous day's close price
     *
     * @return the PreviousClosePrice field
     */
    public PreviousClosePriceField previousClosePrice() {
        return previousClosePrice;
    }

    /**
     * Contract settlement price for the day; zero for the USAIDR instrument
     *
     * @return the SettlementPrice field
     */
    public SettlementPriceField settlementPrice() {
        return settlementPrice;
    }

    /**
     * Volume traded today for the contract
     *
     * @return the TotalTradedQuantity field
     */
    public TotalTradedQuantityField totalTradedQuantity() {
        return totalTradedQuantity;
    }

    /**
     * Total traded value for the contract; divided by 10000 to get the value in USD, and by 100000 to get it in lakhs of USD
     *
     * @return the TotalTradedValue field
     */
    public TotalTradedValueField totalTradedValue() {
        return totalTradedValue;
    }

    /**
     * Contract open interest; zero for the USAIDR instrument
     *
     * @return the StatisticsOpenInterest field
     */
    public StatisticsOpenInterestField statisticsOpenInterest() {
        return statisticsOpenInterest;
    }

    /**
     * Contract change in open interest; zero for the USAIDR instrument
     *
     * @return the ChangeInOpenInterest field
     */
    public ChangeInOpenInterestField changeInOpenInterest() {
        return changeInOpenInterest;
    }

    /**
     * Trading session
     *
     * @return the SessionIndicator field
     */
    public SessionIndicatorField sessionIndicator() {
        return sessionIndicator;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!openingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceField.BYTE_LENGTH;
        if (!tradeHighPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradeHighPriceField.BYTE_LENGTH;
        if (!tradeLowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradeLowPriceField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!lastTradedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradedPriceField.BYTE_LENGTH;
        if (!previousClosePrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousClosePriceField.BYTE_LENGTH;
        if (!settlementPrice.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPriceField.BYTE_LENGTH;
        if (!totalTradedQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalTradedQuantityField.BYTE_LENGTH;
        if (!totalTradedValue.parse(data, cursor)) {
            return false;
        }
        cursor += TotalTradedValueField.BYTE_LENGTH;
        if (!statisticsOpenInterest.parse(data, cursor)) {
            return false;
        }
        cursor += StatisticsOpenInterestField.BYTE_LENGTH;
        if (!changeInOpenInterest.parse(data, cursor)) {
            return false;
        }
        cursor += ChangeInOpenInterestField.BYTE_LENGTH;
        return sessionIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = token.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = tradeHighPrice.encode(data, cursor);
        cursor = tradeLowPrice.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = lastTradedPrice.encode(data, cursor);
        cursor = previousClosePrice.encode(data, cursor);
        cursor = settlementPrice.encode(data, cursor);
        cursor = totalTradedQuantity.encode(data, cursor);
        cursor = totalTradedValue.encode(data, cursor);
        cursor = statisticsOpenInterest.encode(data, cursor);
        cursor = changeInOpenInterest.encode(data, cursor);
        cursor = sessionIndicator.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "Token" -> Optional.of(token);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "TradeHighPrice" -> Optional.of(tradeHighPrice);
            case "TradeLowPrice" -> Optional.of(tradeLowPrice);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "LastTradedPrice" -> Optional.of(lastTradedPrice);
            case "PreviousClosePrice" -> Optional.of(previousClosePrice);
            case "SettlementPrice" -> Optional.of(settlementPrice);
            case "TotalTradedQuantity" -> Optional.of(totalTradedQuantity);
            case "TotalTradedValue" -> Optional.of(totalTradedValue);
            case "StatisticsOpenInterest" -> Optional.of(statisticsOpenInterest);
            case "ChangeInOpenInterest" -> Optional.of(changeInOpenInterest);
            case "SessionIndicator" -> Optional.of(sessionIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketStatisticsInformationMessage message)) {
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
        if (!(other instanceof MarketStatisticsInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
