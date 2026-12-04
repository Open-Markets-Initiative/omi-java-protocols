package omi.koscom.mdcsrealtime.commodities.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BoardIdField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ClosingPriceBasePriceOfBuyInField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ClosingPriceLongField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ClosingPriceLowerLimitOfBuyInField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ClosingPriceTypeCodeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ClosingPriceUpperLimitOfBuyInField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ClosingPriceWeightedStockPriceAverageField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.PrintOptions;

/**
 * Represents the EmissionsIssueClosingMessage message from the Commodities protocol.
 *
 * <p>Emissions Issue Closing.</p>
 */
public final class EmissionsIssueClosingMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 107;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Emissions Issue Closing Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 40, 11, 51, 11 };

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Closing price on the day's regular session.
     */
    private final ClosingPriceLongField closingPriceLong = new ClosingPriceLongField();

    /**
     * 1: Closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     */
    private final ClosingPriceTypeCodeField closingPriceTypeCode = new ClosingPriceTypeCodeField();

    /**
     * - Weighted Average is calculated by adding up an issue's aggregated market value, which is part of a certain index or markets, and dividing it with the total shares listed. - Weighted Stock Price Aver.
     */
    private final ClosingPriceWeightedStockPriceAverageField closingPriceWeightedStockPriceAverage = new ClosingPriceWeightedStockPriceAverageField();

    /**
     * Closing Price_Base Price of Buy-In.
     */
    private final ClosingPriceBasePriceOfBuyInField closingPriceBasePriceOfBuyIn = new ClosingPriceBasePriceOfBuyInField();

    /**
     * Closing Price_Upper Limit of Buy-In.
     */
    private final ClosingPriceUpperLimitOfBuyInField closingPriceUpperLimitOfBuyIn = new ClosingPriceUpperLimitOfBuyInField();

    /**
     * Closing Price_Lower Limit of Buy-In.
     */
    private final ClosingPriceLowerLimitOfBuyInField closingPriceLowerLimitOfBuyIn = new ClosingPriceLowerLimitOfBuyInField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, isinCode, aDesignatedNumberForAnIssue, closingPriceLong, closingPriceTypeCode, closingPriceWeightedStockPriceAverage, closingPriceBasePriceOfBuyIn, closingPriceUpperLimitOfBuyIn, closingPriceLowerLimitOfBuyIn, endKeyword);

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
     * Closing price on the day's regular session.
     *
     * @return the ClosingPriceLong field
     */
    public ClosingPriceLongField closingPriceLong() {
        return closingPriceLong;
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
     * - Weighted Average is calculated by adding up an issue's aggregated market value, which is part of a certain index or markets, and dividing it with the total shares listed. - Weighted Stock Price Aver.
     *
     * @return the ClosingPriceWeightedStockPriceAverage field
     */
    public ClosingPriceWeightedStockPriceAverageField closingPriceWeightedStockPriceAverage() {
        return closingPriceWeightedStockPriceAverage;
    }

    /**
     * Closing Price_Base Price of Buy-In.
     *
     * @return the ClosingPriceBasePriceOfBuyIn field
     */
    public ClosingPriceBasePriceOfBuyInField closingPriceBasePriceOfBuyIn() {
        return closingPriceBasePriceOfBuyIn;
    }

    /**
     * Closing Price_Upper Limit of Buy-In.
     *
     * @return the ClosingPriceUpperLimitOfBuyIn field
     */
    public ClosingPriceUpperLimitOfBuyInField closingPriceUpperLimitOfBuyIn() {
        return closingPriceUpperLimitOfBuyIn;
    }

    /**
     * Closing Price_Lower Limit of Buy-In.
     *
     * @return the ClosingPriceLowerLimitOfBuyIn field
     */
    public ClosingPriceLowerLimitOfBuyInField closingPriceLowerLimitOfBuyIn() {
        return closingPriceLowerLimitOfBuyIn;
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
        return PADDING.clone();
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
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!closingPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceLongField.BYTE_LENGTH;
        if (!closingPriceTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceTypeCodeField.BYTE_LENGTH;
        cursor += 22; // padding
        if (!closingPriceWeightedStockPriceAverage.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceWeightedStockPriceAverageField.BYTE_LENGTH;
        if (!closingPriceBasePriceOfBuyIn.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceBasePriceOfBuyInField.BYTE_LENGTH;
        if (!closingPriceUpperLimitOfBuyIn.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceUpperLimitOfBuyInField.BYTE_LENGTH;
        if (!closingPriceLowerLimitOfBuyIn.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceLowerLimitOfBuyInField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = boardId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = closingPriceLong.encode(data, cursor);
        cursor = closingPriceTypeCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 62) {
            System.arraycopy(buffer, 40, data, cursor, 22); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 22, (byte) 0); // padding
        }
        cursor += 22;
        cursor = closingPriceWeightedStockPriceAverage.encode(data, cursor);
        cursor = closingPriceBasePriceOfBuyIn.encode(data, cursor);
        cursor = closingPriceUpperLimitOfBuyIn.encode(data, cursor);
        cursor = closingPriceLowerLimitOfBuyIn.encode(data, cursor);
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
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "ClosingPriceLong" -> Optional.of(closingPriceLong);
            case "ClosingPriceTypeCode" -> Optional.of(closingPriceTypeCode);
            case "ClosingPriceWeightedStockPriceAverage" -> Optional.of(closingPriceWeightedStockPriceAverage);
            case "ClosingPriceBasePriceOfBuyIn" -> Optional.of(closingPriceBasePriceOfBuyIn);
            case "ClosingPriceUpperLimitOfBuyIn" -> Optional.of(closingPriceUpperLimitOfBuyIn);
            case "ClosingPriceLowerLimitOfBuyIn" -> Optional.of(closingPriceLowerLimitOfBuyIn);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EmissionsIssueClosingMessage message)) {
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
        if (!(other instanceof EmissionsIssueClosingMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
