package omi.miax.sapphireoptions.expressorders.meo.v1_3_a.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.branches.LiquidityUnit;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.LiquidityUnitTypeField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Field;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.GroupEntry;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.PrintOptions;

/**
 * One entry of the LiquidityUnits repeating group.
 *
 * <p>1 to 25 single-side Order, cancel or replace</p>
 */
public final class LiquidityUnitsEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "LiquidityUnits";

    /**
     * Liquidity unit type: AutoReplace Order (A), Standard Binary Order - New (O), Standard Binary Order - Cancel/Replace (R) or Standard Binary Order - Cancel (C)
     */
    private final LiquidityUnitTypeField liquidityUnitType = new LiquidityUnitTypeField();

    /**
     * Branch
     */
    private final LiquidityUnit liquidityUnit = new LiquidityUnit();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(liquidityUnitType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Liquidity unit type: AutoReplace Order (A), Standard Binary Order - New (O), Standard Binary Order - Cancel/Replace (R) or Standard Binary Order - Cancel (C)
     *
     * @return the LiquidityUnitType field
     */
    public LiquidityUnitTypeField liquidityUnitType() {
        return liquidityUnitType;
    }

    /**
     * Branch
     *
     * @return the LiquidityUnit record
     */
    public LiquidityUnit liquidityUnit() {
        return liquidityUnit;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 1;
        cursor = liquidityUnit.padding(runs, cursor);
        return cursor;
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
        if (!liquidityUnitType.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityUnitTypeField.BYTE_LENGTH;
        if (!liquidityUnit.parseFrom(liquidityUnitType, data, cursor, end)) {
            return false;
        }
        cursor += liquidityUnit.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        liquidityUnit.writeKey(liquidityUnitType);
        int cursor = offset;
        cursor = liquidityUnitType.encode(data, cursor);
        cursor = liquidityUnit.encode(data, cursor);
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
        liquidityUnit.clear();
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
            if (field != liquidityUnitType && !field.isRecognized()) {
                return false;
            }
        }
        return liquidityUnit.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != liquidityUnitType && !field.isValid()) {
                return false;
            }
        }
        if (!liquidityUnit.isValid()) {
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
        return "LiquidityUnitType".equals(name) ? Optional.of(liquidityUnitType) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof LiquidityUnitsEntry message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(liquidityUnit.diffFields(message.liquidityUnit));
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
            builder.append(", ");
            liquidityUnit.toFormattedString(builder, options);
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
        liquidityUnit.toFormattedString(builder, nested);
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
        if (!(other instanceof LiquidityUnitsEntry message)) {
            return false;
        }
        return fields.equals(message.fields) && liquidityUnit.equals(message.liquidityUnit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, liquidityUnit);
    }
}
