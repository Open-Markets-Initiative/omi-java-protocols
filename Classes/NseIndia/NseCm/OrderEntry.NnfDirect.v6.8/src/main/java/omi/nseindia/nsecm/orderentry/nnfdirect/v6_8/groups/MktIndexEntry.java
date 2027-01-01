package omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.IndNameField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.MktIndexClosingField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.MktIndexHighField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.MktIndexLowField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.MktIndexOpeningField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.MktIndexPercentField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.MktIndexPrevCloseField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.MktIndexStartField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.MktIndexYrHiField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.fields.MktIndexYrLoField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Field;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.GroupEntry;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.PrintOptions;

/**
 * One entry of the MktIndex repeating group.
 *
 * <p>MKT_INDEX</p>
 */
public final class MktIndexEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MktIndex";

    /**
     * Name of the index being broadcast
     */
    private final IndNameField indName = new IndNameField();

    /**
     * Previous day's closing index
     */
    private final MktIndexPrevCloseField mktIndexPrevClose = new MktIndexPrevCloseField();

    /**
     * Today's opening index
     */
    private final MktIndexOpeningField mktIndexOpening = new MktIndexOpeningField();

    /**
     * Today's high index
     */
    private final MktIndexHighField mktIndexHigh = new MktIndexHighField();

    /**
     * Today's low index
     */
    private final MktIndexLowField mktIndexLow = new MktIndexLowField();

    /**
     * Today's closing index
     */
    private final MktIndexClosingField mktIndexClosing = new MktIndexClosingField();

    /**
     * Percent change today
     */
    private final MktIndexPercentField mktIndexPercent = new MktIndexPercentField();

    /**
     * 52-week high index
     */
    private final MktIndexYrHiField mktIndexYrHi = new MktIndexYrHiField();

    /**
     * 52-week low index
     */
    private final MktIndexYrLoField mktIndexYrLo = new MktIndexYrLoField();

    /**
     * Index start value
     */
    private final MktIndexStartField mktIndexStart = new MktIndexStartField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(indName, mktIndexPrevClose, mktIndexOpening, mktIndexHigh, mktIndexLow, mktIndexClosing, mktIndexPercent, mktIndexYrHi, mktIndexYrLo, mktIndexStart);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Name of the index being broadcast
     *
     * @return the IndName field
     */
    public IndNameField indName() {
        return indName;
    }

    /**
     * Previous day's closing index
     *
     * @return the MktIndexPrevClose field
     */
    public MktIndexPrevCloseField mktIndexPrevClose() {
        return mktIndexPrevClose;
    }

    /**
     * Today's opening index
     *
     * @return the MktIndexOpening field
     */
    public MktIndexOpeningField mktIndexOpening() {
        return mktIndexOpening;
    }

    /**
     * Today's high index
     *
     * @return the MktIndexHigh field
     */
    public MktIndexHighField mktIndexHigh() {
        return mktIndexHigh;
    }

    /**
     * Today's low index
     *
     * @return the MktIndexLow field
     */
    public MktIndexLowField mktIndexLow() {
        return mktIndexLow;
    }

    /**
     * Today's closing index
     *
     * @return the MktIndexClosing field
     */
    public MktIndexClosingField mktIndexClosing() {
        return mktIndexClosing;
    }

    /**
     * Percent change today
     *
     * @return the MktIndexPercent field
     */
    public MktIndexPercentField mktIndexPercent() {
        return mktIndexPercent;
    }

    /**
     * 52-week high index
     *
     * @return the MktIndexYrHi field
     */
    public MktIndexYrHiField mktIndexYrHi() {
        return mktIndexYrHi;
    }

    /**
     * 52-week low index
     *
     * @return the MktIndexYrLo field
     */
    public MktIndexYrLoField mktIndexYrLo() {
        return mktIndexYrLo;
    }

    /**
     * Index start value
     *
     * @return the MktIndexStart field
     */
    public MktIndexStartField mktIndexStart() {
        return mktIndexStart;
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
        if (!indName.parse(data, cursor)) {
            return false;
        }
        cursor += IndNameField.BYTE_LENGTH;
        if (!mktIndexPrevClose.parse(data, cursor)) {
            return false;
        }
        cursor += MktIndexPrevCloseField.BYTE_LENGTH;
        if (!mktIndexOpening.parse(data, cursor)) {
            return false;
        }
        cursor += MktIndexOpeningField.BYTE_LENGTH;
        if (!mktIndexHigh.parse(data, cursor)) {
            return false;
        }
        cursor += MktIndexHighField.BYTE_LENGTH;
        if (!mktIndexLow.parse(data, cursor)) {
            return false;
        }
        cursor += MktIndexLowField.BYTE_LENGTH;
        if (!mktIndexClosing.parse(data, cursor)) {
            return false;
        }
        cursor += MktIndexClosingField.BYTE_LENGTH;
        if (!mktIndexPercent.parse(data, cursor)) {
            return false;
        }
        cursor += MktIndexPercentField.BYTE_LENGTH;
        if (!mktIndexYrHi.parse(data, cursor)) {
            return false;
        }
        cursor += MktIndexYrHiField.BYTE_LENGTH;
        if (!mktIndexYrLo.parse(data, cursor)) {
            return false;
        }
        cursor += MktIndexYrLoField.BYTE_LENGTH;
        return mktIndexStart.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = indName.encode(data, cursor);
        cursor = mktIndexPrevClose.encode(data, cursor);
        cursor = mktIndexOpening.encode(data, cursor);
        cursor = mktIndexHigh.encode(data, cursor);
        cursor = mktIndexLow.encode(data, cursor);
        cursor = mktIndexClosing.encode(data, cursor);
        cursor = mktIndexPercent.encode(data, cursor);
        cursor = mktIndexYrHi.encode(data, cursor);
        cursor = mktIndexYrLo.encode(data, cursor);
        cursor = mktIndexStart.encode(data, cursor);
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
            case "IndName" -> Optional.of(indName);
            case "MktIndexPrevClose" -> Optional.of(mktIndexPrevClose);
            case "MktIndexOpening" -> Optional.of(mktIndexOpening);
            case "MktIndexHigh" -> Optional.of(mktIndexHigh);
            case "MktIndexLow" -> Optional.of(mktIndexLow);
            case "MktIndexClosing" -> Optional.of(mktIndexClosing);
            case "MktIndexPercent" -> Optional.of(mktIndexPercent);
            case "MktIndexYrHi" -> Optional.of(mktIndexYrHi);
            case "MktIndexYrLo" -> Optional.of(mktIndexYrLo);
            case "MktIndexStart" -> Optional.of(mktIndexStart);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MktIndexEntry message)) {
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
        if (!(other instanceof MktIndexEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
