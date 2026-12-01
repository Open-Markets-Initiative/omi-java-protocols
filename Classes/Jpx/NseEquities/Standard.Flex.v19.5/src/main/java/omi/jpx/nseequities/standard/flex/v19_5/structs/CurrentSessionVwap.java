package omi.jpx.nseequities.standard.flex.v19_5.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.jpx.nseequities.standard.flex.v19_5.fields.CurrentSessionVwapValueField;
import omi.jpx.nseequities.standard.flex.v19_5.fields.LotSizeUnitFlagField;
import omi.jpx.nseequities.standard.flex.v19_5.fields.ReservedField2;
import omi.jpx.nseequities.standard.flex.v19_5.fields.SecondReservedField;
import omi.jpx.nseequities.standard.flex.v19_5.fields.SignField;
import omi.jpx.nseequities.standard.flex.v19_5.fields.TimeField;
import omi.jpx.nseequities.standard.flex.v19_5.types.Field;
import omi.jpx.nseequities.standard.flex.v19_5.types.GroupEntry;
import omi.jpx.nseequities.standard.flex.v19_5.types.PrintOptions;

/**
 * The CurrentSessionVwap record a message holds.
 *
 * <p>Current-Session VWAP</p>
 */
public final class CurrentSessionVwap implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "CurrentSessionVwap";

    /**
     * This item is reserved.
     */
    private final ReservedField2 reserved = new ReservedField2();

    /**
     * Indicates the lot size unit flag.
     */
    private final LotSizeUnitFlagField lotSizeUnitFlag = new LotSizeUnitFlagField();

    /**
     * Indicates the Current-Session VWAP.
     */
    private final CurrentSessionVwapValueField currentSessionVwapValue = new CurrentSessionVwapValueField();

    /**
     * Indicates sign.
     */
    private final SignField sign = new SignField();

    /**
     * Indicates the time at which the current price, Special Quote price or Sequential Trade Quote price of the relevant issue, which is subject to computation of Direct and Final yield, occurred or changed.
     */
    private final TimeField time = new TimeField();

    /**
     * This item is reserved.
     */
    private final SecondReservedField secondReserved = new SecondReservedField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(reserved, lotSizeUnitFlag, currentSessionVwapValue, sign, time, secondReserved);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This item is reserved.
     *
     * @return the Reserved field
     */
    public ReservedField2 reserved() {
        return reserved;
    }

    /**
     * Indicates the lot size unit flag.
     *
     * @return the LotSizeUnitFlag field
     */
    public LotSizeUnitFlagField lotSizeUnitFlag() {
        return lotSizeUnitFlag;
    }

    /**
     * Indicates the Current-Session VWAP.
     *
     * @return the CurrentSessionVwapValue field
     */
    public CurrentSessionVwapValueField currentSessionVwapValue() {
        return currentSessionVwapValue;
    }

    /**
     * Indicates sign.
     *
     * @return the Sign field
     */
    public SignField sign() {
        return sign;
    }

    /**
     * Indicates the time at which the current price, Special Quote price or Sequential Trade Quote price of the relevant issue, which is subject to computation of Direct and Final yield, occurred or changed.
     *
     * @return the Time field
     */
    public TimeField time() {
        return time;
    }

    /**
     * This item is reserved.
     *
     * @return the SecondReserved field
     */
    public SecondReservedField secondReserved() {
        return secondReserved;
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
        if (!reserved.parse(data, cursor)) {
            return false;
        }
        cursor += ReservedField2.BYTE_LENGTH;
        if (!lotSizeUnitFlag.parse(data, cursor)) {
            return false;
        }
        cursor += LotSizeUnitFlagField.BYTE_LENGTH;
        if (!currentSessionVwapValue.parse(data, cursor)) {
            return false;
        }
        cursor += CurrentSessionVwapValueField.BYTE_LENGTH;
        if (!sign.parse(data, cursor)) {
            return false;
        }
        cursor += SignField.BYTE_LENGTH;
        if (!time.parse(data, cursor)) {
            return false;
        }
        cursor += TimeField.BYTE_LENGTH;
        return secondReserved.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = reserved.encode(data, cursor);
        cursor = lotSizeUnitFlag.encode(data, cursor);
        cursor = currentSessionVwapValue.encode(data, cursor);
        cursor = sign.encode(data, cursor);
        cursor = time.encode(data, cursor);
        cursor = secondReserved.encode(data, cursor);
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
            case "Reserved" -> Optional.of(reserved);
            case "LotSizeUnitFlag" -> Optional.of(lotSizeUnitFlag);
            case "CurrentSessionVwapValue" -> Optional.of(currentSessionVwapValue);
            case "Sign" -> Optional.of(sign);
            case "Time" -> Optional.of(time);
            case "SecondReserved" -> Optional.of(secondReserved);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof CurrentSessionVwap message)) {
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
        if (!(other instanceof CurrentSessionVwap message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
