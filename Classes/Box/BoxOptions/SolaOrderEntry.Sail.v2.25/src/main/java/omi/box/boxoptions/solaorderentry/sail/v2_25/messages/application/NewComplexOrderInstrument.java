package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.EnabledYYesNNoField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.NumberOfLegsField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.NewComplexOrderInstrumentOccurrenceEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.NewComplexOrderInstrumentOccurrenceList;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the NewComplexOrderInstrument message from the SolaOrderEntry protocol.
 */
public final class NewComplexOrderInstrument implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 3;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Complex Order Instrument";

    /**
     * Y: Yes N: No
     */
    private final EnabledYYesNNoField enabledYYesNNo = new EnabledYYesNNoField();

    /**
     * Stated inline as Numeric (2)
     */
    private final NumberOfLegsField numberOfLegs = new NumberOfLegsField();

    /**
     * The guide states this block as 2 to 16 occurrences.
     */
    private final NewComplexOrderInstrumentOccurrenceList newComplexOrderInstrumentOccurrence = new NewComplexOrderInstrumentOccurrenceList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(enabledYYesNNo, numberOfLegs);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Y: Yes N: No
     *
     * @return the EnabledYYesNNo field
     */
    public EnabledYYesNNoField enabledYYesNNo() {
        return enabledYYesNNo;
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the NumberOfLegs field
     */
    public NumberOfLegsField numberOfLegs() {
        return numberOfLegs;
    }

    /**
     * The guide states this block as 2 to 16 occurrences.
     *
     * <p>Encode writes this list's size to the NumberOfLegs field.</p>
     *
     * @return the NewComplexOrderInstrumentOccurrence entries
     */
    public NewComplexOrderInstrumentOccurrenceList newComplexOrderInstrumentOccurrence() {
        return newComplexOrderInstrumentOccurrence;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + newComplexOrderInstrumentOccurrence.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 1;
        cursor += 2;
        cursor = newComplexOrderInstrumentOccurrence.padding(runs, cursor);
        return cursor;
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!enabledYYesNNo.parse(data, cursor)) {
            return false;
        }
        cursor += EnabledYYesNNoField.BYTE_LENGTH;
        if (!numberOfLegs.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfLegsField.BYTE_LENGTH;
        if (numberOfLegs.value() == null) {
            return false;
        }
        if (!newComplexOrderInstrumentOccurrence.parse(data, cursor, end, numberOfLegs.value())) {
            return false;
        }
        cursor += newComplexOrderInstrumentOccurrence.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (newComplexOrderInstrumentOccurrence.size() > 99) {
            throw new IllegalStateException("newComplexOrderInstrumentOccurrence holds " + newComplexOrderInstrumentOccurrence.size() + " entries, more than its count field can state");
        }
        numberOfLegs.value((long) newComplexOrderInstrumentOccurrence.size());
        int cursor = offset;
        cursor = enabledYYesNNo.encode(data, cursor);
        cursor = numberOfLegs.encode(data, cursor);
        cursor = newComplexOrderInstrumentOccurrence.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        newComplexOrderInstrumentOccurrence.clear();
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
            if (field != numberOfLegs && !field.isRecognized()) {
                return false;
            }
        }
        return newComplexOrderInstrumentOccurrence.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfLegs && !field.isValid()) {
                return false;
            }
        }
        if (!newComplexOrderInstrumentOccurrence.isValid()) {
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
        if (!enabledYYesNNo.isDecoded()) {
            return Optional.of(enabledYYesNNo);
        }
        if (!numberOfLegs.isDecoded()) {
            return Optional.of(numberOfLegs);
        }
        if (!newComplexOrderInstrumentOccurrence.isDecoded()) {
            return Optional.of(newComplexOrderInstrumentOccurrence.failedEntry().flatMap(NewComplexOrderInstrumentOccurrenceEntry::failedAt).orElse(numberOfLegs));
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
            case "EnabledYYesNNo" -> Optional.of(enabledYYesNNo);
            case "NumberOfLegs" -> Optional.of(numberOfLegs);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewComplexOrderInstrument message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(newComplexOrderInstrumentOccurrence.diffFields(message.newComplexOrderInstrumentOccurrence));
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
            newComplexOrderInstrumentOccurrence.toFormattedString(builder, options);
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
        newComplexOrderInstrumentOccurrence.toFormattedString(builder, nested);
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
        if (!(other instanceof NewComplexOrderInstrument message)) {
            return false;
        }
        return fields.equals(message.fields) && newComplexOrderInstrumentOccurrence.equals(message.newComplexOrderInstrumentOccurrence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, newComplexOrderInstrumentOccurrence);
    }
}
