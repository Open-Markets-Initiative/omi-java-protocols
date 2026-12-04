package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.fields.MpvClassIdField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.fields.MpvLevelNameField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.fields.OrderEntryLimitPriceField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.fields.QuotingMpvField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.fields.TradingMpvField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.types.Field;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.types.GroupEntry;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.types.PrintOptions;

/**
 * One entry of the MpvLevelDefinition repeating group.
 *
 * <p>Defines a single minimum price variant level within an MPV class</p>
 */
public final class MpvLevelDefinitionEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MpvLevelDefinition";

    /**
     * Name of the minimum price variant level
     */
    private final MpvLevelNameField mpvLevelName = new MpvLevelNameField();

    /**
     * Order entry limit price range for this MPV level
     */
    private final OrderEntryLimitPriceField orderEntryLimitPrice = new OrderEntryLimitPriceField();

    /**
     * Quoting minimum price variation for this MPV level
     */
    private final QuotingMpvField quotingMpv = new QuotingMpvField();

    /**
     * Trading minimum price variation for this MPV level
     */
    private final TradingMpvField tradingMpv = new TradingMpvField();

    /**
     * Identification number of the MPV class
     */
    private final MpvClassIdField mpvClassId = new MpvClassIdField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(mpvLevelName, orderEntryLimitPrice, quotingMpv, tradingMpv, mpvClassId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Name of the minimum price variant level
     *
     * @return the MpvLevelName field
     */
    public MpvLevelNameField mpvLevelName() {
        return mpvLevelName;
    }

    /**
     * Order entry limit price range for this MPV level
     *
     * @return the OrderEntryLimitPrice field
     */
    public OrderEntryLimitPriceField orderEntryLimitPrice() {
        return orderEntryLimitPrice;
    }

    /**
     * Quoting minimum price variation for this MPV level
     *
     * @return the QuotingMpv field
     */
    public QuotingMpvField quotingMpv() {
        return quotingMpv;
    }

    /**
     * Trading minimum price variation for this MPV level
     *
     * @return the TradingMpv field
     */
    public TradingMpvField tradingMpv() {
        return tradingMpv;
    }

    /**
     * Identification number of the MPV class
     *
     * @return the MpvClassId field
     */
    public MpvClassIdField mpvClassId() {
        return mpvClassId;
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
        if (!mpvLevelName.parse(data, cursor)) {
            return false;
        }
        cursor += MpvLevelNameField.BYTE_LENGTH;
        if (!orderEntryLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OrderEntryLimitPriceField.BYTE_LENGTH;
        if (!quotingMpv.parse(data, cursor)) {
            return false;
        }
        cursor += QuotingMpvField.BYTE_LENGTH;
        if (!tradingMpv.parse(data, cursor)) {
            return false;
        }
        cursor += TradingMpvField.BYTE_LENGTH;
        return mpvClassId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mpvLevelName.encode(data, cursor);
        cursor = orderEntryLimitPrice.encode(data, cursor);
        cursor = quotingMpv.encode(data, cursor);
        cursor = tradingMpv.encode(data, cursor);
        cursor = mpvClassId.encode(data, cursor);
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
            case "MpvLevelName" -> Optional.of(mpvLevelName);
            case "OrderEntryLimitPrice" -> Optional.of(orderEntryLimitPrice);
            case "QuotingMpv" -> Optional.of(quotingMpv);
            case "TradingMpv" -> Optional.of(tradingMpv);
            case "MpvClassId" -> Optional.of(mpvClassId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MpvLevelDefinitionEntry message)) {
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
        if (!(other instanceof MpvLevelDefinitionEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
