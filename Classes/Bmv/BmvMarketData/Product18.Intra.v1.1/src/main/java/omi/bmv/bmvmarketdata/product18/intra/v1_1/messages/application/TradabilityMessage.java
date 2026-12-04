package omi.bmv.bmvmarketdata.product18.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.AmountField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.AverageField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.LastField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.MaximumField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.MinimumField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.NumberOfOperationsField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.OpeningPriceField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.VolumeLongField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.types.PrintOptions;

/**
 * Represents the TradabilityMessage message from the Product18 protocol.
 *
 * <p>Message sent every half hour during trading session, informing general tradability by instrument.</p>
 */
public final class TradabilityMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Tradability Message";

    /**
     * Always zero
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * Number of operations
     */
    private final NumberOfOperationsField numberOfOperations = new NumberOfOperationsField();

    /**
     * Traded volume
     */
    private final VolumeLongField volumeLong = new VolumeLongField();

    /**
     * Amount
     */
    private final AmountField amount = new AmountField();

    /**
     * Opening price
     */
    private final OpeningPriceField openingPrice = new OpeningPriceField();

    /**
     * Maximum price
     */
    private final MaximumField maximum = new MaximumField();

    /**
     * Minimum price
     */
    private final MinimumField minimum = new MinimumField();

    /**
     * Average price of the day
     */
    private final AverageField average = new AverageField();

    /**
     * Last time price
     */
    private final LastField last = new LastField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, numberOfOperations, volumeLong, amount, openingPrice, maximum, minimum, average, last);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Always zero
     *
     * @return the InstrumentNumber field
     */
    public InstrumentNumberField instrumentNumber() {
        return instrumentNumber;
    }

    /**
     * Number of operations
     *
     * @return the NumberOfOperations field
     */
    public NumberOfOperationsField numberOfOperations() {
        return numberOfOperations;
    }

    /**
     * Traded volume
     *
     * @return the VolumeLong field
     */
    public VolumeLongField volumeLong() {
        return volumeLong;
    }

    /**
     * Amount
     *
     * @return the Amount field
     */
    public AmountField amount() {
        return amount;
    }

    /**
     * Opening price
     *
     * @return the OpeningPrice field
     */
    public OpeningPriceField openingPrice() {
        return openingPrice;
    }

    /**
     * Maximum price
     *
     * @return the Maximum field
     */
    public MaximumField maximum() {
        return maximum;
    }

    /**
     * Minimum price
     *
     * @return the Minimum field
     */
    public MinimumField minimum() {
        return minimum;
    }

    /**
     * Average price of the day
     *
     * @return the Average field
     */
    public AverageField average() {
        return average;
    }

    /**
     * Last time price
     *
     * @return the Last field
     */
    public LastField last() {
        return last;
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
        if (!instrumentNumber.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNumberField.BYTE_LENGTH;
        if (!numberOfOperations.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfOperationsField.BYTE_LENGTH;
        if (!volumeLong.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeLongField.BYTE_LENGTH;
        if (!amount.parse(data, cursor)) {
            return false;
        }
        cursor += AmountField.BYTE_LENGTH;
        if (!openingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceField.BYTE_LENGTH;
        if (!maximum.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumField.BYTE_LENGTH;
        if (!minimum.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumField.BYTE_LENGTH;
        if (!average.parse(data, cursor)) {
            return false;
        }
        cursor += AverageField.BYTE_LENGTH;
        return last.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = numberOfOperations.encode(data, cursor);
        cursor = volumeLong.encode(data, cursor);
        cursor = amount.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = maximum.encode(data, cursor);
        cursor = minimum.encode(data, cursor);
        cursor = average.encode(data, cursor);
        cursor = last.encode(data, cursor);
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
            case "InstrumentNumber" -> Optional.of(instrumentNumber);
            case "NumberOfOperations" -> Optional.of(numberOfOperations);
            case "VolumeLong" -> Optional.of(volumeLong);
            case "Amount" -> Optional.of(amount);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "Maximum" -> Optional.of(maximum);
            case "Minimum" -> Optional.of(minimum);
            case "Average" -> Optional.of(average);
            case "Last" -> Optional.of(last);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradabilityMessage message)) {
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
        if (!(other instanceof TradabilityMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
