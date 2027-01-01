package omi.databento.marketdata.normalized.dbn.v1.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.databento.marketdata.normalized.dbn.v1.fields.IntervalCountField;
import omi.databento.marketdata.normalized.dbn.v1.fields.RawSymbolInField;
import omi.databento.marketdata.normalized.dbn.v1.groups.MappingIntervalEntry;
import omi.databento.marketdata.normalized.dbn.v1.groups.MappingIntervalList;
import omi.databento.marketdata.normalized.dbn.v1.types.Field;
import omi.databento.marketdata.normalized.dbn.v1.types.GroupEntry;
import omi.databento.marketdata.normalized.dbn.v1.types.PrintOptions;

/**
 * One entry of the SymbolMapping repeating group.
 *
 * <p>The mappings of one raw symbol</p>
 */
public final class SymbolMappingEntry implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "SymbolMapping";

    /**
     * The symbol assigned by publisher
     */
    private final RawSymbolInField rawSymbolIn = new RawSymbolInField();

    /**
     * The number of mapping intervals of the symbol
     */
    private final IntervalCountField intervalCount = new IntervalCountField();

    /**
     * The resolution of a symbol for a date range
     */
    private final MappingIntervalList mappingInterval = new MappingIntervalList();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(rawSymbolIn, intervalCount);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The symbol assigned by publisher
     *
     * @return the RawSymbolIn field
     */
    public RawSymbolInField rawSymbolIn() {
        return rawSymbolIn;
    }

    /**
     * The number of mapping intervals of the symbol
     *
     * @return the IntervalCount field
     */
    public IntervalCountField intervalCount() {
        return intervalCount;
    }

    /**
     * The resolution of a symbol for a date range
     *
     * <p>Encode writes this list's size to the IntervalCount field.</p>
     *
     * @return the MappingInterval entries
     */
    public MappingIntervalList mappingInterval() {
        return mappingInterval;
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + mappingInterval.byteLength();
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
        if (!rawSymbolIn.parse(data, cursor)) {
            return false;
        }
        cursor += RawSymbolInField.BYTE_LENGTH;
        if (!intervalCount.parse(data, cursor)) {
            return false;
        }
        cursor += IntervalCountField.BYTE_LENGTH;
        if (!mappingInterval.parse(data, cursor, end, intervalCount.value())) {
            return false;
        }
        cursor += mappingInterval.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        intervalCount.value(mappingInterval.size());
        int cursor = offset;
        cursor = rawSymbolIn.encode(data, cursor);
        cursor = intervalCount.encode(data, cursor);
        cursor = mappingInterval.encode(data, cursor);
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
        mappingInterval.clear();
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
            if (field != intervalCount && !field.isRecognized()) {
                return false;
            }
        }
        return mappingInterval.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != intervalCount && !field.isValid()) {
                return false;
            }
        }
        if (!mappingInterval.isValid()) {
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
        if (!rawSymbolIn.isDecoded()) {
            return Optional.of(rawSymbolIn);
        }
        if (!intervalCount.isDecoded()) {
            return Optional.of(intervalCount);
        }
        if (!mappingInterval.isDecoded()) {
            return Optional.of(mappingInterval.failedEntry().flatMap(MappingIntervalEntry::failedAt).orElse(intervalCount));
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
            case "RawSymbolIn" -> Optional.of(rawSymbolIn);
            case "IntervalCount" -> Optional.of(intervalCount);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof SymbolMappingEntry message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mappingInterval.diffFields(message.mappingInterval));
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
            mappingInterval.toFormattedString(builder, options);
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
        mappingInterval.toFormattedString(builder, nested);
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
        if (!(other instanceof SymbolMappingEntry message)) {
            return false;
        }
        return fields.equals(message.fields) && mappingInterval.equals(message.mappingInterval);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mappingInterval);
    }
}
