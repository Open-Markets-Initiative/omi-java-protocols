package omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.DirectionField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.NewDateField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.NewNumberField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.OriginalDateField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.OriginalNumberField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.PriceField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.VolumeField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.types.PrintOptions;

/**
 * Represents the OrderChangeMessage message from the Product15 protocol.
 *
 * <p>Message sent when the order changes one of its data, the system allocates to it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date and Number, the new allocation of priority in the electronic book appears in the New Date and Number fields.</p>
 */
public final class OrderChangeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Change Message";

    /**
     * Always zero
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * Date and time when the order was registered
     */
    private final OriginalDateField originalDate = new OriginalDateField();

    /**
     * Number originally allocated to the order
     */
    private final OriginalNumberField originalNumber = new OriginalNumberField();

    /**
     * New Date and time when the order was registered (Document label: Original date)
     */
    private final NewDateField newDate = new NewDateField();

    /**
     * Number allocated to the new order
     */
    private final NewNumberField newNumber = new NewNumberField();

    /**
     * C - Buy V - Sell
     */
    private final DirectionField direction = new DirectionField();

    /**
     * Traded stocks
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Operation price
     */
    private final PriceField price = new PriceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, originalDate, originalNumber, newDate, newNumber, direction, volume, price);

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
     * Date and time when the order was registered
     *
     * @return the OriginalDate field
     */
    public OriginalDateField originalDate() {
        return originalDate;
    }

    /**
     * Number originally allocated to the order
     *
     * @return the OriginalNumber field
     */
    public OriginalNumberField originalNumber() {
        return originalNumber;
    }

    /**
     * New Date and time when the order was registered (Document label: Original date)
     *
     * @return the NewDate field
     */
    public NewDateField newDate() {
        return newDate;
    }

    /**
     * Number allocated to the new order
     *
     * @return the NewNumber field
     */
    public NewNumberField newNumber() {
        return newNumber;
    }

    /**
     * C - Buy V - Sell
     *
     * @return the Direction field
     */
    public DirectionField direction() {
        return direction;
    }

    /**
     * Traded stocks
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Operation price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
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
        if (!originalDate.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalDateField.BYTE_LENGTH;
        if (!originalNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalNumberField.BYTE_LENGTH;
        if (!newDate.parse(data, cursor)) {
            return false;
        }
        cursor += NewDateField.BYTE_LENGTH;
        if (!newNumber.parse(data, cursor)) {
            return false;
        }
        cursor += NewNumberField.BYTE_LENGTH;
        if (!direction.parse(data, cursor)) {
            return false;
        }
        cursor += DirectionField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        return price.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = originalDate.encode(data, cursor);
        cursor = originalNumber.encode(data, cursor);
        cursor = newDate.encode(data, cursor);
        cursor = newNumber.encode(data, cursor);
        cursor = direction.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = price.encode(data, cursor);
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
            case "OriginalDate" -> Optional.of(originalDate);
            case "OriginalNumber" -> Optional.of(originalNumber);
            case "NewDate" -> Optional.of(newDate);
            case "NewNumber" -> Optional.of(newNumber);
            case "Direction" -> Optional.of(direction);
            case "Volume" -> Optional.of(volume);
            case "Price" -> Optional.of(price);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderChangeMessage message)) {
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
        if (!(other instanceof OrderChangeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
