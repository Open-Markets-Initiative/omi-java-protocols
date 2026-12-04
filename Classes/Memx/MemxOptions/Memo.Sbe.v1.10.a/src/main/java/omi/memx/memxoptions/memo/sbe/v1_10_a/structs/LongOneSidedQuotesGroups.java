package omi.memx.memxoptions.memo.sbe.v1_10_a.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.memx.memxoptions.memo.sbe.v1_10_a.groups.LongOneSidedQuotesGroupEntry;
import omi.memx.memxoptions.memo.sbe.v1_10_a.groups.LongOneSidedQuotesGroupList;
import omi.memx.memxoptions.memo.sbe.v1_10_a.structs.RepeatingGroupDimensions;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.Field;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.GroupEntry;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.PrintOptions;

/**
 * The LongOneSidedQuotesGroups record a message holds.
 *
 * <p>Quotes Block</p>
 */
public final class LongOneSidedQuotesGroups implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 2;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "LongOneSidedQuotesGroups";

    /**
     * Quotes
     */
    private final LongOneSidedQuotesGroupList longOneSidedQuotesGroup = new LongOneSidedQuotesGroupList();

    /**
     * RepeatingGroupDimensions
     */
    private final RepeatingGroupDimensions repeatingGroupDimensions = new RepeatingGroupDimensions();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(repeatingGroupDimensions.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Quotes
     *
     * <p>Encode writes this list's size to the NumInGroup field.</p>
     *
     * @return the LongOneSidedQuotesGroup entries
     */
    public LongOneSidedQuotesGroupList longOneSidedQuotesGroup() {
        return longOneSidedQuotesGroup;
    }

    /**
     * RepeatingGroupDimensions
     *
     * @return the RepeatingGroupDimensions record
     */
    public RepeatingGroupDimensions repeatingGroupDimensions() {
        return repeatingGroupDimensions;
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + longOneSidedQuotesGroup.byteLength();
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
        if (!repeatingGroupDimensions.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += repeatingGroupDimensions.byteLength();
        if (!longOneSidedQuotesGroup.parse(data, cursor, end, repeatingGroupDimensions.numInGroup().value(), repeatingGroupDimensions.blockLengthShort().value())) {
            return false;
        }
        cursor += longOneSidedQuotesGroup.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (longOneSidedQuotesGroup.size() > 255) {
            throw new IllegalStateException("longOneSidedQuotesGroup holds " + longOneSidedQuotesGroup.size() + " entries, more than its count field can state");
        }
        repeatingGroupDimensions.numInGroup().value((short) longOneSidedQuotesGroup.size());
        repeatingGroupDimensions.blockLengthShort().value((short) longOneSidedQuotesGroup.block());
        int cursor = offset;
        cursor = repeatingGroupDimensions.encode(data, cursor);
        cursor = longOneSidedQuotesGroup.encode(data, cursor);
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
        repeatingGroupDimensions.clear();
        longOneSidedQuotesGroup.clear();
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
            if (field != repeatingGroupDimensions.numInGroup() && field != repeatingGroupDimensions.blockLengthShort() && !field.isRecognized()) {
                return false;
            }
        }
        return longOneSidedQuotesGroup.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != repeatingGroupDimensions.numInGroup() && field != repeatingGroupDimensions.blockLengthShort() && !field.isValid()) {
                return false;
            }
        }
        if (!longOneSidedQuotesGroup.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
        if (!repeatingGroupDimensions.isDecoded()) {
            return repeatingGroupDimensions.failedAt();
        }
        if (!longOneSidedQuotesGroup.isDecoded()) {
            return Optional.of(longOneSidedQuotesGroup.failedEntry().flatMap(LongOneSidedQuotesGroupEntry::failedAt).orElse(repeatingGroupDimensions.numInGroup()));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return Optional.empty();
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof LongOneSidedQuotesGroups message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(longOneSidedQuotesGroup.diffFields(message.longOneSidedQuotesGroup));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            longOneSidedQuotesGroup.toFormattedString(builder, options);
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
        longOneSidedQuotesGroup.toFormattedString(builder, nested);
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
        if (!(other instanceof LongOneSidedQuotesGroups message)) {
            return false;
        }
        return fields.equals(message.fields) && longOneSidedQuotesGroup.equals(message.longOneSidedQuotesGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, longOneSidedQuotesGroup);
    }
}
