package omi.tmx.mx.solaorderentry.sail.v1_21.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LegGroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LegInstrumentField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LegQuantityRatioField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LegVerbField;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.GroupEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * One entry of the NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock repeating group.
 *
 * <p>The guide states this block as (2 to 4 occurrences).</p>
 */
public final class NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 7, 1 };

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final LegGroupField legGroup = new LegGroupField();

    /**
     * Instrument identification within a group
     */
    private final LegInstrumentField legInstrument = new LegInstrumentField();

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     */
    private final LegVerbField legVerb = new LegVerbField();

    /**
     * Number of contracts or shares
     */
    private final LegQuantityRatioField legQuantityRatio = new LegQuantityRatioField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(legGroup, legInstrument, legVerb, legQuantityRatio);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the LegGroup field
     */
    public LegGroupField legGroup() {
        return legGroup;
    }

    /**
     * Instrument identification within a group
     *
     * @return the LegInstrument field
     */
    public LegInstrumentField legInstrument() {
        return legInstrument;
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the LegVerb field
     */
    public LegVerbField legVerb() {
        return legVerb;
    }

    /**
     * Number of contracts or shares
     *
     * @return the LegQuantityRatio field
     */
    public LegQuantityRatioField legQuantityRatio() {
        return legQuantityRatio;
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
        if (!legGroup.parse(data, cursor)) {
            return false;
        }
        cursor += LegGroupField.BYTE_LENGTH;
        if (!legInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += LegInstrumentField.BYTE_LENGTH;
        if (!legVerb.parse(data, cursor)) {
            return false;
        }
        cursor += LegVerbField.BYTE_LENGTH;
        cursor += 1; // padding
        return legQuantityRatio.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = legGroup.encode(data, cursor);
        cursor = legInstrument.encode(data, cursor);
        cursor = legVerb.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 7, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = legQuantityRatio.encode(data, cursor);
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
            case "LegGroup" -> Optional.of(legGroup);
            case "LegInstrument" -> Optional.of(legInstrument);
            case "LegVerb" -> Optional.of(legVerb);
            case "LegQuantityRatio" -> Optional.of(legQuantityRatio);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockEntry message)) {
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
        if (!(other instanceof NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
