package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.NumberOfInstructionsPresentInTheMessageField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.DisconnectionInstructionOccurrenceEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.DisconnectionInstructionOccurrenceList;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the DisconnectionInstruction message from the SolaOrderEntry protocol.
 */
public final class DisconnectionInstruction implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 2;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Disconnection Instruction";

    /**
     * Stated inline as Numeric (2)
     */
    private final NumberOfInstructionsPresentInTheMessageField numberOfInstructionsPresentInTheMessage = new NumberOfInstructionsPresentInTheMessageField();

    /**
     * The guide states this block as 1 to 99 occurrences.
     */
    private final DisconnectionInstructionOccurrenceList disconnectionInstructionOccurrence = new DisconnectionInstructionOccurrenceList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(numberOfInstructionsPresentInTheMessage);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Stated inline as Numeric (2)
     *
     * @return the NumberOfInstructionsPresentInTheMessage field
     */
    public NumberOfInstructionsPresentInTheMessageField numberOfInstructionsPresentInTheMessage() {
        return numberOfInstructionsPresentInTheMessage;
    }

    /**
     * The guide states this block as 1 to 99 occurrences.
     *
     * <p>Encode writes this list's size to the NumberOfInstructionsPresentInTheMessage field.</p>
     *
     * @return the DisconnectionInstructionOccurrence entries
     */
    public DisconnectionInstructionOccurrenceList disconnectionInstructionOccurrence() {
        return disconnectionInstructionOccurrence;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + disconnectionInstructionOccurrence.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!numberOfInstructionsPresentInTheMessage.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfInstructionsPresentInTheMessageField.BYTE_LENGTH;
        if (numberOfInstructionsPresentInTheMessage.value() == null) {
            return false;
        }
        if (!disconnectionInstructionOccurrence.parse(data, cursor, end, numberOfInstructionsPresentInTheMessage.value())) {
            return false;
        }
        cursor += disconnectionInstructionOccurrence.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (disconnectionInstructionOccurrence.size() > 99) {
            throw new IllegalStateException("disconnectionInstructionOccurrence holds " + disconnectionInstructionOccurrence.size() + " entries, more than its count field can state");
        }
        numberOfInstructionsPresentInTheMessage.value((long) disconnectionInstructionOccurrence.size());
        int cursor = offset;
        cursor = numberOfInstructionsPresentInTheMessage.encode(data, cursor);
        cursor = disconnectionInstructionOccurrence.encode(data, cursor);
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
        disconnectionInstructionOccurrence.clear();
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
            if (field != numberOfInstructionsPresentInTheMessage && !field.isRecognized()) {
                return false;
            }
        }
        return disconnectionInstructionOccurrence.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfInstructionsPresentInTheMessage && !field.isValid()) {
                return false;
            }
        }
        if (!disconnectionInstructionOccurrence.isValid()) {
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
        if (!numberOfInstructionsPresentInTheMessage.isDecoded()) {
            return Optional.of(numberOfInstructionsPresentInTheMessage);
        }
        if (!disconnectionInstructionOccurrence.isDecoded()) {
            return Optional.of(disconnectionInstructionOccurrence.failedEntry().flatMap(DisconnectionInstructionOccurrenceEntry::failedAt).orElse(numberOfInstructionsPresentInTheMessage));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "NumberOfInstructionsPresentInTheMessage".equals(name) ? Optional.of(numberOfInstructionsPresentInTheMessage) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DisconnectionInstruction message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(disconnectionInstructionOccurrence.diffFields(message.disconnectionInstructionOccurrence));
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
            disconnectionInstructionOccurrence.toFormattedString(builder, options);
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
        disconnectionInstructionOccurrence.toFormattedString(builder, nested);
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
        if (!(other instanceof DisconnectionInstruction message)) {
            return false;
        }
        return fields.equals(message.fields) && disconnectionInstructionOccurrence.equals(message.disconnectionInstructionOccurrence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, disconnectionInstructionOccurrence);
    }
}
