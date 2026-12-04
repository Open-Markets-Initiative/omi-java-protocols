package omi.omi.sbe.example.sbe.v1.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.omi.sbe.example.sbe.v1.fields.Manufacturer5LengthField;
import omi.omi.sbe.example.sbe.v1.types.Field;
import omi.omi.sbe.example.sbe.v1.types.GroupEntry;
import omi.omi.sbe.example.sbe.v1.types.PrintOptions;
import omi.omi.sbe.example.sbe.v1.types.SizedField;

/**
 * The Manufacturer5 record a message holds.
 *
 * <p>manufacturer5 data struct</p>
 */
public final class Manufacturer5 implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 4;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "Manufacturer5";

    /**
     * Manufacturer 5 Length
     */
    private final Manufacturer5LengthField manufacturer5Length = new Manufacturer5LengthField();

    /**
     * Manufacturer 5 Data
     */
    private final SizedField manufacturer5Data = new SizedField("Manufacturer5Data", false);

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(manufacturer5Length, manufacturer5Data);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Manufacturer 5 Length
     *
     * @return the Manufacturer5Length field
     */
    public Manufacturer5LengthField manufacturer5Length() {
        return manufacturer5Length;
    }

    /**
     * Manufacturer 5 Data
     *
     * @return the Manufacturer5Data field
     */
    public SizedField manufacturer5Data() {
        return manufacturer5Data;
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + manufacturer5Data.byteLength();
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
        if (!manufacturer5Length.parse(data, cursor)) {
            return false;
        }
        cursor += Manufacturer5LengthField.BYTE_LENGTH;
        if (!manufacturer5Data.parse(data, cursor, manufacturer5Length.value(), end)) {
            return false;
        }
        cursor += manufacturer5Data.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        manufacturer5Length.value((manufacturer5Data.byteLength()));
        int cursor = offset;
        cursor = manufacturer5Length.encode(data, cursor);
        cursor = manufacturer5Data.encode(data, cursor);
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
            if (field != manufacturer5Length && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != manufacturer5Length && !field.isValid()) {
                return false;
            }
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
            case "Manufacturer5Length" -> Optional.of(manufacturer5Length);
            case "Manufacturer5Data" -> Optional.of(manufacturer5Data);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof Manufacturer5 message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof Manufacturer5 message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
