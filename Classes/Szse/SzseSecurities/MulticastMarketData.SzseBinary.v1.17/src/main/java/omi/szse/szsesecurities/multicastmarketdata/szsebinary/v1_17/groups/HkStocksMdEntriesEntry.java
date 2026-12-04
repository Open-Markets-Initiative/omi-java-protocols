package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MdEntryPxField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MdEntrySizeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MdEntryTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MdPriceLevelField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.GroupEntry;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * One entry of the HkStocksMdEntries repeating group.
 *
 * <p>Market data entries carrying a price, a quantity and a book level</p>
 */
public final class HkStocksMdEntriesEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "HkStocksMdEntries";

    /**
     * Type of market data entries
     */
    private final MdEntryTypeField mdEntryType = new MdEntryTypeField();

    /**
     * Price, carrying eighteen digits of which six are decimal
     */
    private final MdEntryPxField mdEntryPx = new MdEntryPxField();

    /**
     * Quantity
     */
    private final MdEntrySizeField mdEntrySize = new MdEntrySizeField();

    /**
     * Level of a bid or offer in the order book
     */
    private final MdPriceLevelField mdPriceLevel = new MdPriceLevelField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdEntryType, mdEntryPx, mdEntrySize, mdPriceLevel);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Type of market data entries
     *
     * @return the MdEntryType field
     */
    public MdEntryTypeField mdEntryType() {
        return mdEntryType;
    }

    /**
     * Price, carrying eighteen digits of which six are decimal
     *
     * @return the MdEntryPx field
     */
    public MdEntryPxField mdEntryPx() {
        return mdEntryPx;
    }

    /**
     * Quantity
     *
     * @return the MdEntrySize field
     */
    public MdEntrySizeField mdEntrySize() {
        return mdEntrySize;
    }

    /**
     * Level of a bid or offer in the order book
     *
     * @return the MdPriceLevel field
     */
    public MdPriceLevelField mdPriceLevel() {
        return mdPriceLevel;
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
        if (!mdEntryType.parse(data, cursor)) {
            return false;
        }
        cursor += MdEntryTypeField.BYTE_LENGTH;
        if (!mdEntryPx.parse(data, cursor)) {
            return false;
        }
        cursor += MdEntryPxField.BYTE_LENGTH;
        if (!mdEntrySize.parse(data, cursor)) {
            return false;
        }
        cursor += MdEntrySizeField.BYTE_LENGTH;
        return mdPriceLevel.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mdEntryType.encode(data, cursor);
        cursor = mdEntryPx.encode(data, cursor);
        cursor = mdEntrySize.encode(data, cursor);
        cursor = mdPriceLevel.encode(data, cursor);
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
            case "MdEntryType" -> Optional.of(mdEntryType);
            case "MdEntryPx" -> Optional.of(mdEntryPx);
            case "MdEntrySize" -> Optional.of(mdEntrySize);
            case "MdPriceLevel" -> Optional.of(mdPriceLevel);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof HkStocksMdEntriesEntry message)) {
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
        if (!(other instanceof HkStocksMdEntriesEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
