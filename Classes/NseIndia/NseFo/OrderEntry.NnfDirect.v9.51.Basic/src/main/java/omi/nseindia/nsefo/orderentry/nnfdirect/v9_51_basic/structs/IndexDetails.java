package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.CloseField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.HighField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LastField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LifeHighField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LifeLowField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LowField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.NameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.OpenField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.PrevCloseField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.TokenField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.GroupEntry;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.PrintOptions;

/**
 * The IndexDetails record a message holds.
 *
 * <p>INDEX_DETAILS</p>
 */
public final class IndexDetails implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 98;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "IndexDetails";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 86, 4, 90, 4, 94, 4 };

    /**
     * Token number of the contract
     */
    private final TokenField token = new TokenField();

    /**
     * Name of the index
     */
    private final NameField nameField = new NameField();

    /**
     * Opening value
     */
    private final OpenField open = new OpenField();

    /**
     * Highest index
     */
    private final HighField high = new HighField();

    /**
     * Lowest index
     */
    private final LowField low = new LowField();

    /**
     * Last value
     */
    private final LastField last = new LastField();

    /**
     * Closing value
     */
    private final CloseField close = new CloseField();

    /**
     * Previous closing value
     */
    private final PrevCloseField prevClose = new PrevCloseField();

    /**
     * Highest value on record
     */
    private final LifeHighField lifeHigh = new LifeHighField();

    /**
     * Lowest value on record
     */
    private final LifeLowField lifeLow = new LifeLowField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, nameField, open, high, low, last, close, prevClose, lifeHigh, lifeLow);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the contract
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Name of the index
     *
     * @return the Name field
     */
    public NameField nameField() {
        return nameField;
    }

    /**
     * Opening value
     *
     * @return the Open field
     */
    public OpenField open() {
        return open;
    }

    /**
     * Highest index
     *
     * @return the High field
     */
    public HighField high() {
        return high;
    }

    /**
     * Lowest index
     *
     * @return the Low field
     */
    public LowField low() {
        return low;
    }

    /**
     * Last value
     *
     * @return the Last field
     */
    public LastField last() {
        return last;
    }

    /**
     * Closing value
     *
     * @return the Close field
     */
    public CloseField close() {
        return close;
    }

    /**
     * Previous closing value
     *
     * @return the PrevClose field
     */
    public PrevCloseField prevClose() {
        return prevClose;
    }

    /**
     * Highest value on record
     *
     * @return the LifeHigh field
     */
    public LifeHighField lifeHigh() {
        return lifeHigh;
    }

    /**
     * Lowest value on record
     *
     * @return the LifeLow field
     */
    public LifeLowField lifeLow() {
        return lifeLow;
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
        return PADDING.clone();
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
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!nameField.parse(data, cursor)) {
            return false;
        }
        cursor += NameField.BYTE_LENGTH;
        if (!open.parse(data, cursor)) {
            return false;
        }
        cursor += OpenField.BYTE_LENGTH;
        if (!high.parse(data, cursor)) {
            return false;
        }
        cursor += HighField.BYTE_LENGTH;
        if (!low.parse(data, cursor)) {
            return false;
        }
        cursor += LowField.BYTE_LENGTH;
        if (!last.parse(data, cursor)) {
            return false;
        }
        cursor += LastField.BYTE_LENGTH;
        if (!close.parse(data, cursor)) {
            return false;
        }
        cursor += CloseField.BYTE_LENGTH;
        if (!prevClose.parse(data, cursor)) {
            return false;
        }
        cursor += PrevCloseField.BYTE_LENGTH;
        if (!lifeHigh.parse(data, cursor)) {
            return false;
        }
        cursor += LifeHighField.BYTE_LENGTH;
        if (!lifeLow.parse(data, cursor)) {
            return false;
        }
        cursor += LifeLowField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = nameField.encode(data, cursor);
        cursor = open.encode(data, cursor);
        cursor = high.encode(data, cursor);
        cursor = low.encode(data, cursor);
        cursor = last.encode(data, cursor);
        cursor = close.encode(data, cursor);
        cursor = prevClose.encode(data, cursor);
        cursor = lifeHigh.encode(data, cursor);
        cursor = lifeLow.encode(data, cursor);
        if (buffer != null && buffer.length >= 98) {
            System.arraycopy(buffer, 86, data, cursor, 12); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 12, (byte) 0); // padding
        }
        cursor += 12;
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
            case "Token" -> Optional.of(token);
            case "Name" -> Optional.of(nameField);
            case "Open" -> Optional.of(open);
            case "High" -> Optional.of(high);
            case "Low" -> Optional.of(low);
            case "Last" -> Optional.of(last);
            case "Close" -> Optional.of(close);
            case "PrevClose" -> Optional.of(prevClose);
            case "LifeHigh" -> Optional.of(lifeHigh);
            case "LifeLow" -> Optional.of(lifeLow);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof IndexDetails message)) {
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
        if (!(other instanceof IndexDetails message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
