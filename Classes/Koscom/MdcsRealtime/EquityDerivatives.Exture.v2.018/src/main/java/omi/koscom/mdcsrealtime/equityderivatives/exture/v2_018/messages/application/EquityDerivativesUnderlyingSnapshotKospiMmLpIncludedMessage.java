package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.APriceChangeAgainstThePreviousDayField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AccumulatedTradingValueField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AccumulatedTradingVolumeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BoardIdField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ClosingPriceTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.OpeningPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.PriceChangeAgainstPreviousDayField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SessionIdField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TheBestAskField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TheBestBidField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TodaysHighField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TodaysLowField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TradingHaltField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TradingPriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage message from the EquityDerivatives protocol.
 *
 * <p>Equity Derivatives Underlying Asset Snapshot for KOSPI underlying with MM/LP included. Identical wire shape.</p>
 */
public final class EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 131;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Equity Derivatives Underlying Snapshot Kospi Mm Lp Included Message";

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
     * 0: Mark Impossible 1:high limit 2:ascended 3:unchanged 4:low limit 5:declined.
     */
    private final PriceChangeAgainstPreviousDayField priceChangeAgainstPreviousDay = new PriceChangeAgainstPreviousDayField();

    /**
     * A Price change against the previous day.
     */
    private final APriceChangeAgainstThePreviousDayField aPriceChangeAgainstThePreviousDay = new APriceChangeAgainstThePreviousDayField();

    /**
     * The price at which a security is currently selling in the market.
     */
    private final TradingPriceField tradingPrice = new TradingPriceField();

    /**
     * The first price that a security traded upon the opening of the regular session.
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
     * 1: Closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     */
    private final ClosingPriceTypeCodeField closingPriceTypeCode = new ClosingPriceTypeCodeField();

    /**
     * Accumulated Trading Volume.
     */
    private final AccumulatedTradingVolumeField accumulatedTradingVolume = new AccumulatedTradingVolumeField();

    /**
     * Accumulated trading value of treasury stock.
     */
    private final AccumulatedTradingValueField accumulatedTradingValue = new AccumulatedTradingValueField();

    /**
     * Y/N to Trading Halt.
     */
    private final TradingHaltField tradingHalt = new TradingHaltField();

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
    private final List<Field> fields = List.of(boardId, sessionId, isinCode, priceChangeAgainstPreviousDay, aPriceChangeAgainstThePreviousDay, tradingPrice, openingPrice, todaysHigh, todaysLow, closingPriceTypeCode, accumulatedTradingVolume, accumulatedTradingValue, tradingHalt, theBestAsk, theBestBid, endKeyword);

    private byte[] buffer;

    private boolean decoded;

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
     * 0: Mark Impossible 1:high limit 2:ascended 3:unchanged 4:low limit 5:declined.
     *
     * @return the PriceChangeAgainstPreviousDay field
     */
    public PriceChangeAgainstPreviousDayField priceChangeAgainstPreviousDay() {
        return priceChangeAgainstPreviousDay;
    }

    /**
     * A Price change against the previous day.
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
     * The first price that a security traded upon the opening of the regular session.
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
     * 1: Closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the ClosingPriceTypeCode field
     */
    public ClosingPriceTypeCodeField closingPriceTypeCode() {
        return closingPriceTypeCode;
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
     * Accumulated trading value of treasury stock.
     *
     * @return the AccumulatedTradingValue field
     */
    public AccumulatedTradingValueField accumulatedTradingValue() {
        return accumulatedTradingValue;
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the TradingHalt field
     */
    public TradingHaltField tradingHalt() {
        return tradingHalt;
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
        if (!closingPriceTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceTypeCodeField.BYTE_LENGTH;
        if (!accumulatedTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingVolumeField.BYTE_LENGTH;
        if (!accumulatedTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingValueField.BYTE_LENGTH;
        if (!tradingHalt.parse(data, cursor)) {
            return false;
        }
        cursor += TradingHaltField.BYTE_LENGTH;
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
        cursor = boardId.encode(data, cursor);
        cursor = sessionId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = priceChangeAgainstPreviousDay.encode(data, cursor);
        cursor = aPriceChangeAgainstThePreviousDay.encode(data, cursor);
        cursor = tradingPrice.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = todaysHigh.encode(data, cursor);
        cursor = todaysLow.encode(data, cursor);
        cursor = closingPriceTypeCode.encode(data, cursor);
        cursor = accumulatedTradingVolume.encode(data, cursor);
        cursor = accumulatedTradingValue.encode(data, cursor);
        cursor = tradingHalt.encode(data, cursor);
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
            case "BoardId" -> Optional.of(boardId);
            case "SessionId" -> Optional.of(sessionId);
            case "IsinCode" -> Optional.of(isinCode);
            case "PriceChangeAgainstPreviousDay" -> Optional.of(priceChangeAgainstPreviousDay);
            case "APriceChangeAgainstThePreviousDay" -> Optional.of(aPriceChangeAgainstThePreviousDay);
            case "TradingPrice" -> Optional.of(tradingPrice);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "TodaysHigh" -> Optional.of(todaysHigh);
            case "TodaysLow" -> Optional.of(todaysLow);
            case "ClosingPriceTypeCode" -> Optional.of(closingPriceTypeCode);
            case "AccumulatedTradingVolume" -> Optional.of(accumulatedTradingVolume);
            case "AccumulatedTradingValue" -> Optional.of(accumulatedTradingValue);
            case "TradingHalt" -> Optional.of(tradingHalt);
            case "TheBestAsk" -> Optional.of(theBestAsk);
            case "TheBestBid" -> Optional.of(theBestBid);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage message)) {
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
        if (!(other instanceof EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
