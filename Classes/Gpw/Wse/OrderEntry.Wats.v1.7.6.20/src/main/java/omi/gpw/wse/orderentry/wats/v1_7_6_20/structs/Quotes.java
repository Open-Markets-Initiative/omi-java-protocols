package omi.gpw.wse.orderentry.wats.v1_7_6_20.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.CountField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.groups.ItemsQuotesArrayEntry;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.groups.ItemsQuotesArrayList;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.GroupEntry;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.PrintOptions;

/**
 * The Quotes record a message holds.
 *
 * <p>Quotes</p>
 */
public final class Quotes implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1081;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "Quotes";

    /**
     * The number of entries that ItemsQuotesArray carries on the wire.
     */
    public static final int ITEMS_QUOTES_ARRAY_COUNT = 30;

    /**
     * How many quotes this message contains
     */
    private final CountField count = new CountField();

    /**
     * The Array of quotes
     */
    private final ItemsQuotesArrayList itemsQuotesArray = new ItemsQuotesArrayList(ITEMS_QUOTES_ARRAY_COUNT);

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(count);

    private byte[] buffer;

    private boolean decoded;

    /**
     * How many quotes this message contains
     *
     * @return the Count field
     */
    public CountField count() {
        return count;
    }

    /**
     * The Array of quotes
     *
     * <p>This list always holds 30 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the ItemsQuotesArray entries
     */
    public ItemsQuotesArrayList itemsQuotesArray() {
        return itemsQuotesArray;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!count.parse(data, cursor)) {
            return false;
        }
        cursor += CountField.BYTE_LENGTH;
        if (!itemsQuotesArray.parse(data, cursor, end, ITEMS_QUOTES_ARRAY_COUNT)) {
            return false;
        }
        cursor += itemsQuotesArray.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = count.encode(data, cursor);
        cursor = itemsQuotesArray.encode(data, cursor);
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
        itemsQuotesArray.clear();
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        return itemsQuotesArray.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!itemsQuotesArray.isValid()) {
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
        if (!count.isDecoded()) {
            return Optional.of(count);
        }
        if (!itemsQuotesArray.isDecoded()) {
            return itemsQuotesArray.failedEntry().flatMap(ItemsQuotesArrayEntry::failedAt);
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "Count".equals(name) ? Optional.of(count) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof Quotes message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(itemsQuotesArray.diffFields(message.itemsQuotesArray));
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
            itemsQuotesArray.toFormattedString(builder, options);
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
        itemsQuotesArray.toFormattedString(builder, nested);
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
        if (!(other instanceof Quotes message)) {
            return false;
        }
        return fields.equals(message.fields) && itemsQuotesArray.equals(message.itemsQuotesArray);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, itemsQuotesArray);
    }
}
