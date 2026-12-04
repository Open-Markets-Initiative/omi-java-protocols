package omi.tmx.mx.solaorderentry.sail.v1_21.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.CurrentUsageField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LimitTypeField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LimitValueField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.UsageGroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.UsageStatusField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.UsageTraderField;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.GroupEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * One entry of the RiskLimitsUsageOccurrence repeating group.
 *
 * <p>The guide states this block as (1 to 350 occurrences).</p>
 */
public final class RiskLimitsUsageOccurrenceEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "RiskLimitsUsageOccurrence";

    /**
     * Last four (4) Characters of the Trader ID
     */
    private final UsageTraderField usageTrader = new UsageTraderField();

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final UsageGroupField usageGroup = new UsageGroupField();

    /**
     * Status of current usage vs limit: I = Info (current usage is below the warning level) L = Limit (usage is at or above the limit) R = Rejection (an order was rejected because either the limit is reached, or accepting the order would cause the limit to be exceeded) W = Warning (current usage is over the warning level)
     */
    private final UsageStatusField usageStatus = new UsageStatusField();

    /**
     * Type of limit: 1 = Net Exposure 2 = Long Exposure 3 = Short Exposure 4 = Net Position 5 = Long Position 6 = Short Position
     */
    private final LimitTypeField limitType = new LimitTypeField();

    /**
     * Represents price or quantity. Actual container type is context dependent. Note: Price or Quantity field contains a price when limit type is an Exposure Limit, o a quantity when limit type is a Position Limit.
     */
    private final CurrentUsageField currentUsage = new CurrentUsageField();

    /**
     * Represents price or quantity. Actual container type is context dependent. Note: Price or Quantity field contains a price when limit type is an Exposure Limit, o a quantity when limit type is a Position Limit.
     */
    private final LimitValueField limitValue = new LimitValueField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(usageTrader, usageGroup, usageStatus, limitType, currentUsage, limitValue);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Last four (4) Characters of the Trader ID
     *
     * @return the UsageTrader field
     */
    public UsageTraderField usageTrader() {
        return usageTrader;
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the UsageGroup field
     */
    public UsageGroupField usageGroup() {
        return usageGroup;
    }

    /**
     * Status of current usage vs limit: I = Info (current usage is below the warning level) L = Limit (usage is at or above the limit) R = Rejection (an order was rejected because either the limit is reached, or accepting the order would cause the limit to be exceeded) W = Warning (current usage is over the warning level)
     *
     * @return the UsageStatus field
     */
    public UsageStatusField usageStatus() {
        return usageStatus;
    }

    /**
     * Type of limit: 1 = Net Exposure 2 = Long Exposure 3 = Short Exposure 4 = Net Position 5 = Long Position 6 = Short Position
     *
     * @return the LimitType field
     */
    public LimitTypeField limitType() {
        return limitType;
    }

    /**
     * Represents price or quantity. Actual container type is context dependent. Note: Price or Quantity field contains a price when limit type is an Exposure Limit, o a quantity when limit type is a Position Limit.
     *
     * @return the CurrentUsage field
     */
    public CurrentUsageField currentUsage() {
        return currentUsage;
    }

    /**
     * Represents price or quantity. Actual container type is context dependent. Note: Price or Quantity field contains a price when limit type is an Exposure Limit, o a quantity when limit type is a Position Limit.
     *
     * @return the LimitValue field
     */
    public LimitValueField limitValue() {
        return limitValue;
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
        if (!usageTrader.parse(data, cursor)) {
            return false;
        }
        cursor += UsageTraderField.BYTE_LENGTH;
        if (!usageGroup.parse(data, cursor)) {
            return false;
        }
        cursor += UsageGroupField.BYTE_LENGTH;
        if (!usageStatus.parse(data, cursor)) {
            return false;
        }
        cursor += UsageStatusField.BYTE_LENGTH;
        if (!limitType.parse(data, cursor)) {
            return false;
        }
        cursor += LimitTypeField.BYTE_LENGTH;
        if (!currentUsage.parse(data, cursor)) {
            return false;
        }
        cursor += CurrentUsageField.BYTE_LENGTH;
        return limitValue.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = usageTrader.encode(data, cursor);
        cursor = usageGroup.encode(data, cursor);
        cursor = usageStatus.encode(data, cursor);
        cursor = limitType.encode(data, cursor);
        cursor = currentUsage.encode(data, cursor);
        cursor = limitValue.encode(data, cursor);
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
            case "UsageTrader" -> Optional.of(usageTrader);
            case "UsageGroup" -> Optional.of(usageGroup);
            case "UsageStatus" -> Optional.of(usageStatus);
            case "LimitType" -> Optional.of(limitType);
            case "CurrentUsage" -> Optional.of(currentUsage);
            case "LimitValue" -> Optional.of(limitValue);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof RiskLimitsUsageOccurrenceEntry message)) {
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
        if (!(other instanceof RiskLimitsUsageOccurrenceEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
