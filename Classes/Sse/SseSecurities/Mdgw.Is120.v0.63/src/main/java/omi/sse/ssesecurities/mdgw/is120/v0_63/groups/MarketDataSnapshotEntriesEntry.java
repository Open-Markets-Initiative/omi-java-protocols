package omi.sse.ssesecurities.mdgw.is120.v0_63.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MarketDataSnapshotEntriesMdentrypxField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MarketDataSnapshotEntriesMdentrytypeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MdentrypositionnoField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MdentrysizeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Field;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.GroupEntry;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.PrintOptions;

/**
 * One entry of the MarketDataSnapshotEntries repeating group.
 *
 * <p>Market Data Snapshot Entries</p>
 */
public final class MarketDataSnapshotEntriesEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MarketDataSnapshotEntries";

    /**
     * Market data entry type
     */
    private final MarketDataSnapshotEntriesMdentrytypeField marketDataSnapshotEntriesMdentrytype = new MarketDataSnapshotEntriesMdentrytypeField();

    /**
     * Price
     */
    private final MarketDataSnapshotEntriesMdentrypxField marketDataSnapshotEntriesMdentrypx = new MarketDataSnapshotEntriesMdentrypxField();

    /**
     * Quantity
     */
    private final MdentrysizeField mdentrysize = new MdentrysizeField();

    /**
     * Bid or ask level number, giving the level of the five levels of bid and ask prices and quantities
     */
    private final MdentrypositionnoField mdentrypositionno = new MdentrypositionnoField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketDataSnapshotEntriesMdentrytype, marketDataSnapshotEntriesMdentrypx, mdentrysize, mdentrypositionno);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Market data entry type
     *
     * @return the MarketDataSnapshotEntriesMdentrytype field
     */
    public MarketDataSnapshotEntriesMdentrytypeField marketDataSnapshotEntriesMdentrytype() {
        return marketDataSnapshotEntriesMdentrytype;
    }

    /**
     * Price
     *
     * @return the MarketDataSnapshotEntriesMdentrypx field
     */
    public MarketDataSnapshotEntriesMdentrypxField marketDataSnapshotEntriesMdentrypx() {
        return marketDataSnapshotEntriesMdentrypx;
    }

    /**
     * Quantity
     *
     * @return the Mdentrysize field
     */
    public MdentrysizeField mdentrysize() {
        return mdentrysize;
    }

    /**
     * Bid or ask level number, giving the level of the five levels of bid and ask prices and quantities
     *
     * @return the Mdentrypositionno field
     */
    public MdentrypositionnoField mdentrypositionno() {
        return mdentrypositionno;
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
        if (!marketDataSnapshotEntriesMdentrytype.parse(data, cursor)) {
            return false;
        }
        cursor += MarketDataSnapshotEntriesMdentrytypeField.BYTE_LENGTH;
        if (!marketDataSnapshotEntriesMdentrypx.parse(data, cursor)) {
            return false;
        }
        cursor += MarketDataSnapshotEntriesMdentrypxField.BYTE_LENGTH;
        if (!mdentrysize.parse(data, cursor)) {
            return false;
        }
        cursor += MdentrysizeField.BYTE_LENGTH;
        return mdentrypositionno.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = marketDataSnapshotEntriesMdentrytype.encode(data, cursor);
        cursor = marketDataSnapshotEntriesMdentrypx.encode(data, cursor);
        cursor = mdentrysize.encode(data, cursor);
        cursor = mdentrypositionno.encode(data, cursor);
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
            case "MarketDataSnapshotEntriesMdentrytype" -> Optional.of(marketDataSnapshotEntriesMdentrytype);
            case "MarketDataSnapshotEntriesMdentrypx" -> Optional.of(marketDataSnapshotEntriesMdentrypx);
            case "Mdentrysize" -> Optional.of(mdentrysize);
            case "Mdentrypositionno" -> Optional.of(mdentrypositionno);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MarketDataSnapshotEntriesEntry message)) {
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
        if (!(other instanceof MarketDataSnapshotEntriesEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
