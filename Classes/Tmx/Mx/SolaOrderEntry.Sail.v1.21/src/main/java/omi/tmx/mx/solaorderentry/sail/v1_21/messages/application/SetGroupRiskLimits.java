package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NumberOfGroupLimitsField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.ResetAllGroupsField;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.SetGroupRiskLimitsOccurrenceEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.groups.SetGroupRiskLimitsOccurrenceList;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.IncomingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the SetGroupRiskLimits message from the SolaOrderEntry protocol.
 */
public final class SetGroupRiskLimits implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Set Group Risk Limits";

    /**
     * Y = Yes N = No
     */
    private final ResetAllGroupsField resetAllGroups = new ResetAllGroupsField();

    /**
     * Stated inline as Numeric (3)
     */
    private final NumberOfGroupLimitsField numberOfGroupLimits = new NumberOfGroupLimitsField();

    /**
     * The guide states this block as (1 to 100 occurrences).
     */
    private final SetGroupRiskLimitsOccurrenceList setGroupRiskLimitsOccurrence = new SetGroupRiskLimitsOccurrenceList();

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final IncomingMessagesHeader incomingMessagesHeader = new IncomingMessagesHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(incomingMessagesHeader.fields(), List.<Field>of(resetAllGroups), List.<Field>of(numberOfGroupLimits)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Y = Yes N = No
     *
     * @return the ResetAllGroups field
     */
    public ResetAllGroupsField resetAllGroups() {
        return resetAllGroups;
    }

    /**
     * Stated inline as Numeric (3)
     *
     * @return the NumberOfGroupLimits field
     */
    public NumberOfGroupLimitsField numberOfGroupLimits() {
        return numberOfGroupLimits;
    }

    /**
     * The guide states this block as (1 to 100 occurrences).
     *
     * <p>Encode writes this list's size to the NumberOfGroupLimits field.</p>
     *
     * @return the SetGroupRiskLimitsOccurrence entries
     */
    public SetGroupRiskLimitsOccurrenceList setGroupRiskLimitsOccurrence() {
        return setGroupRiskLimitsOccurrence;
    }

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the IncomingMessagesHeader record
     */
    public IncomingMessagesHeader incomingMessagesHeader() {
        return incomingMessagesHeader;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + setGroupRiskLimitsOccurrence.byteLength();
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
        for (int[] run = IncomingMessagesHeader.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += IncomingMessagesHeader.BYTE_LENGTH;
        cursor += 1;
        cursor += 3;
        cursor = setGroupRiskLimitsOccurrence.padding(runs, cursor);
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
        if (!incomingMessagesHeader.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += incomingMessagesHeader.byteLength();
        if (!resetAllGroups.parse(data, cursor)) {
            return false;
        }
        cursor += ResetAllGroupsField.BYTE_LENGTH;
        if (!numberOfGroupLimits.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfGroupLimitsField.BYTE_LENGTH;
        if (numberOfGroupLimits.value() == null) {
            return false;
        }
        if (!setGroupRiskLimitsOccurrence.parse(data, cursor, end, numberOfGroupLimits.value())) {
            return false;
        }
        cursor += setGroupRiskLimitsOccurrence.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (setGroupRiskLimitsOccurrence.size() > 999) {
            throw new IllegalStateException("setGroupRiskLimitsOccurrence holds " + setGroupRiskLimitsOccurrence.size() + " entries, more than its count field can state");
        }
        numberOfGroupLimits.value((long) setGroupRiskLimitsOccurrence.size());
        int cursor = offset;
        cursor = incomingMessagesHeader.encode(data, cursor);
        cursor = resetAllGroups.encode(data, cursor);
        cursor = numberOfGroupLimits.encode(data, cursor);
        cursor = setGroupRiskLimitsOccurrence.encode(data, cursor);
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
        incomingMessagesHeader.clear();
        setGroupRiskLimitsOccurrence.clear();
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
            if (field != numberOfGroupLimits && !field.isRecognized()) {
                return false;
            }
        }
        return setGroupRiskLimitsOccurrence.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfGroupLimits && !field.isValid()) {
                return false;
            }
        }
        if (!setGroupRiskLimitsOccurrence.isValid()) {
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
        if (!incomingMessagesHeader.isDecoded()) {
            return incomingMessagesHeader.failedAt();
        }
        if (!resetAllGroups.isDecoded()) {
            return Optional.of(resetAllGroups);
        }
        if (!numberOfGroupLimits.isDecoded()) {
            return Optional.of(numberOfGroupLimits);
        }
        if (!setGroupRiskLimitsOccurrence.isDecoded()) {
            return Optional.of(setGroupRiskLimitsOccurrence.failedEntry().flatMap(SetGroupRiskLimitsOccurrenceEntry::failedAt).orElse(numberOfGroupLimits));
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
            case "ResetAllGroups" -> Optional.of(resetAllGroups);
            case "NumberOfGroupLimits" -> Optional.of(numberOfGroupLimits);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SetGroupRiskLimits message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(setGroupRiskLimitsOccurrence.diffFields(message.setGroupRiskLimitsOccurrence));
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
            setGroupRiskLimitsOccurrence.toFormattedString(builder, options);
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
        setGroupRiskLimitsOccurrence.toFormattedString(builder, nested);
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
        if (!(other instanceof SetGroupRiskLimits message)) {
            return false;
        }
        return fields.equals(message.fields) && setGroupRiskLimitsOccurrence.equals(message.setGroupRiskLimitsOccurrence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, setGroupRiskLimitsOccurrence);
    }
}
