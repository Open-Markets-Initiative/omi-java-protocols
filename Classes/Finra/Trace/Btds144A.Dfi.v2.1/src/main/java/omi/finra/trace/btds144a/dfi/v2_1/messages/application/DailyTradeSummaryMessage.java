package omi.finra.trace.btds144a.dfi.v2_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.finra.trace.btds144a.dfi.v2_1.fields.CloseYieldDirectionField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DailyClosePriceField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DailyCloseYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DailyHighPriceField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DailyHighYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DailyLowPriceField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DailyLowYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.HighYieldDirectionField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.LowYieldDirectionField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.WhenIssuedIndicatorField;
import omi.finra.trace.btds144a.dfi.v2_1.structs.Label;
import omi.finra.trace.btds144a.dfi.v2_1.structs.MessageHeader;
import omi.finra.trace.btds144a.dfi.v2_1.types.Field;
import omi.finra.trace.btds144a.dfi.v2_1.types.Message;
import omi.finra.trace.btds144a.dfi.v2_1.types.PrintOptions;

/**
 * Represents the DailyTradeSummaryMessage message from the Btds144A protocol.
 *
 * <p>Price summary message disseminated for each 144A security that traded during the day during the normal trading hours</p>
 */
public final class DailyTradeSummaryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'E';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 138;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Daily Trade Summary Message";

    /**
     * Indicates if the issue is trading on a when issued basis
     */
    private final WhenIssuedIndicatorField whenIssuedIndicator = new WhenIssuedIndicatorField();

    /**
     * The high price reported for the specific bond for the day
     */
    private final DailyHighPriceField dailyHighPrice = new DailyHighPriceField();

    /**
     * Indicates the yield direction for the High Price Yield field
     */
    private final HighYieldDirectionField highYieldDirection = new HighYieldDirectionField();

    /**
     * The high yield associated with the Daily High Price
     */
    private final DailyHighYieldField dailyHighYield = new DailyHighYieldField();

    /**
     * The low price reported for the specific bond for the day
     */
    private final DailyLowPriceField dailyLowPrice = new DailyLowPriceField();

    /**
     * Indicates the yield direction for the Low Price field
     */
    private final LowYieldDirectionField lowYieldDirection = new LowYieldDirectionField();

    /**
     * The low yield associated with the Daily Low Price
     */
    private final DailyLowYieldField dailyLowYield = new DailyLowYieldField();

    /**
     * The closing price reported for the specific bond for the day
     */
    private final DailyClosePriceField dailyClosePrice = new DailyClosePriceField();

    /**
     * Indicates the yield direction for the Daily Close Yield field
     */
    private final CloseYieldDirectionField closeYieldDirection = new CloseYieldDirectionField();

    /**
     * The closing yield associated with the Daily Close Price
     */
    private final DailyCloseYieldField dailyCloseYield = new DailyCloseYieldField();

    /**
     * Message Header
     */
    private final MessageHeader messageHeader = new MessageHeader();

    /**
     * Label
     */
    private final Label label = new Label();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(messageHeader.fields(), label.fields(), List.<Field>of(whenIssuedIndicator), List.<Field>of(dailyHighPrice), List.<Field>of(highYieldDirection), List.<Field>of(dailyHighYield), List.<Field>of(dailyLowPrice), List.<Field>of(lowYieldDirection), List.<Field>of(dailyLowYield), List.<Field>of(dailyClosePrice), List.<Field>of(closeYieldDirection), List.<Field>of(dailyCloseYield)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Indicates if the issue is trading on a when issued basis
     *
     * @return the WhenIssuedIndicator field
     */
    public WhenIssuedIndicatorField whenIssuedIndicator() {
        return whenIssuedIndicator;
    }

    /**
     * The high price reported for the specific bond for the day
     *
     * @return the DailyHighPrice field
     */
    public DailyHighPriceField dailyHighPrice() {
        return dailyHighPrice;
    }

    /**
     * Indicates the yield direction for the High Price Yield field
     *
     * @return the HighYieldDirection field
     */
    public HighYieldDirectionField highYieldDirection() {
        return highYieldDirection;
    }

    /**
     * The high yield associated with the Daily High Price
     *
     * @return the DailyHighYield field
     */
    public DailyHighYieldField dailyHighYield() {
        return dailyHighYield;
    }

    /**
     * The low price reported for the specific bond for the day
     *
     * @return the DailyLowPrice field
     */
    public DailyLowPriceField dailyLowPrice() {
        return dailyLowPrice;
    }

    /**
     * Indicates the yield direction for the Low Price field
     *
     * @return the LowYieldDirection field
     */
    public LowYieldDirectionField lowYieldDirection() {
        return lowYieldDirection;
    }

    /**
     * The low yield associated with the Daily Low Price
     *
     * @return the DailyLowYield field
     */
    public DailyLowYieldField dailyLowYield() {
        return dailyLowYield;
    }

    /**
     * The closing price reported for the specific bond for the day
     *
     * @return the DailyClosePrice field
     */
    public DailyClosePriceField dailyClosePrice() {
        return dailyClosePrice;
    }

    /**
     * Indicates the yield direction for the Daily Close Yield field
     *
     * @return the CloseYieldDirection field
     */
    public CloseYieldDirectionField closeYieldDirection() {
        return closeYieldDirection;
    }

    /**
     * The closing yield associated with the Daily Close Price
     *
     * @return the DailyCloseYield field
     */
    public DailyCloseYieldField dailyCloseYield() {
        return dailyCloseYield;
    }

    /**
     * Message Header
     *
     * @return the MessageHeader record
     */
    public MessageHeader messageHeader() {
        return messageHeader;
    }

    /**
     * Label
     *
     * @return the Label record
     */
    public Label label() {
        return label;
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
        if (!messageHeader.parseFrom(data, cursor, end - 116)) {
            return false;
        }
        cursor += messageHeader.byteLength();
        if (!label.parseFrom(data, cursor, end - 76)) {
            return false;
        }
        cursor += label.byteLength();
        if (!whenIssuedIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += WhenIssuedIndicatorField.BYTE_LENGTH;
        if (!dailyHighPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DailyHighPriceField.BYTE_LENGTH;
        if (!highYieldDirection.parse(data, cursor)) {
            return false;
        }
        cursor += HighYieldDirectionField.BYTE_LENGTH;
        if (!dailyHighYield.parse(data, cursor)) {
            return false;
        }
        cursor += DailyHighYieldField.BYTE_LENGTH;
        if (!dailyLowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DailyLowPriceField.BYTE_LENGTH;
        if (!lowYieldDirection.parse(data, cursor)) {
            return false;
        }
        cursor += LowYieldDirectionField.BYTE_LENGTH;
        if (!dailyLowYield.parse(data, cursor)) {
            return false;
        }
        cursor += DailyLowYieldField.BYTE_LENGTH;
        if (!dailyClosePrice.parse(data, cursor)) {
            return false;
        }
        cursor += DailyClosePriceField.BYTE_LENGTH;
        if (!closeYieldDirection.parse(data, cursor)) {
            return false;
        }
        cursor += CloseYieldDirectionField.BYTE_LENGTH;
        return dailyCloseYield.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageHeader.encode(data, cursor);
        cursor = label.encode(data, cursor);
        cursor = whenIssuedIndicator.encode(data, cursor);
        cursor = dailyHighPrice.encode(data, cursor);
        cursor = highYieldDirection.encode(data, cursor);
        cursor = dailyHighYield.encode(data, cursor);
        cursor = dailyLowPrice.encode(data, cursor);
        cursor = lowYieldDirection.encode(data, cursor);
        cursor = dailyLowYield.encode(data, cursor);
        cursor = dailyClosePrice.encode(data, cursor);
        cursor = closeYieldDirection.encode(data, cursor);
        cursor = dailyCloseYield.encode(data, cursor);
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
        messageHeader.clear();
        label.clear();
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
            case "WhenIssuedIndicator" -> Optional.of(whenIssuedIndicator);
            case "DailyHighPrice" -> Optional.of(dailyHighPrice);
            case "HighYieldDirection" -> Optional.of(highYieldDirection);
            case "DailyHighYield" -> Optional.of(dailyHighYield);
            case "DailyLowPrice" -> Optional.of(dailyLowPrice);
            case "LowYieldDirection" -> Optional.of(lowYieldDirection);
            case "DailyLowYield" -> Optional.of(dailyLowYield);
            case "DailyClosePrice" -> Optional.of(dailyClosePrice);
            case "CloseYieldDirection" -> Optional.of(closeYieldDirection);
            case "DailyCloseYield" -> Optional.of(dailyCloseYield);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DailyTradeSummaryMessage message)) {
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
        if (!(other instanceof DailyTradeSummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
