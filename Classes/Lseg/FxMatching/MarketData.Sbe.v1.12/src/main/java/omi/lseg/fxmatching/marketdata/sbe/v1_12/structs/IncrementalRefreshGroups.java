package omi.lseg.fxmatching.marketdata.sbe.v1_12.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.groups.IncrementalRefreshGroupEntry;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.groups.IncrementalRefreshGroupList;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.structs.GroupSize;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.Field;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.GroupEntry;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.PrintOptions;

/**
 * The IncrementalRefreshGroups record a message holds.
 *
 * <p>NoMDEntries Block</p>
 */
public final class IncrementalRefreshGroups implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 4;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "IncrementalRefreshGroups";

    /**
     * Number of entries in Market Data message
     */
    private final IncrementalRefreshGroupList incrementalRefreshGroup = new IncrementalRefreshGroupList();

    /**
     * Repeating group dimensions
     */
    private final GroupSize groupSize = new GroupSize();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(groupSize.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Number of entries in Market Data message
     *
     * <p>Encode writes this list's size to the NumInGroup field.</p>
     *
     * @return the IncrementalRefreshGroup entries
     */
    public IncrementalRefreshGroupList incrementalRefreshGroup() {
        return incrementalRefreshGroup;
    }

    /**
     * Repeating group dimensions
     *
     * @return the GroupSize record
     */
    public GroupSize groupSize() {
        return groupSize;
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + incrementalRefreshGroup.byteLength();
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
        if (!groupSize.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += groupSize.byteLength();
        if (!incrementalRefreshGroup.parse(data, cursor, end, groupSize.numInGroup().value(), groupSize.blockLength().value())) {
            return false;
        }
        cursor += incrementalRefreshGroup.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (incrementalRefreshGroup.size() > 65535) {
            throw new IllegalStateException("incrementalRefreshGroup holds " + incrementalRefreshGroup.size() + " entries, more than its count field can state");
        }
        groupSize.numInGroup().value(incrementalRefreshGroup.size());
        groupSize.blockLength().value(incrementalRefreshGroup.block());
        int cursor = offset;
        cursor = groupSize.encode(data, cursor);
        cursor = incrementalRefreshGroup.encode(data, cursor);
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
        groupSize.clear();
        incrementalRefreshGroup.clear();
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
            if (field != groupSize.numInGroup() && field != groupSize.blockLength() && !field.isRecognized()) {
                return false;
            }
        }
        return incrementalRefreshGroup.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != groupSize.numInGroup() && field != groupSize.blockLength() && !field.isValid()) {
                return false;
            }
        }
        if (!incrementalRefreshGroup.isValid()) {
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
        if (!groupSize.isDecoded()) {
            return groupSize.failedAt();
        }
        if (!incrementalRefreshGroup.isDecoded()) {
            return Optional.of(incrementalRefreshGroup.failedEntry().flatMap(IncrementalRefreshGroupEntry::failedAt).orElse(groupSize.numInGroup()));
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
        if (!(other instanceof IncrementalRefreshGroups message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(incrementalRefreshGroup.diffFields(message.incrementalRefreshGroup));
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
            incrementalRefreshGroup.toFormattedString(builder, options);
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
        incrementalRefreshGroup.toFormattedString(builder, nested);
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
        if (!(other instanceof IncrementalRefreshGroups message)) {
            return false;
        }
        return fields.equals(message.fields) && incrementalRefreshGroup.equals(message.incrementalRefreshGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, incrementalRefreshGroup);
    }
}
