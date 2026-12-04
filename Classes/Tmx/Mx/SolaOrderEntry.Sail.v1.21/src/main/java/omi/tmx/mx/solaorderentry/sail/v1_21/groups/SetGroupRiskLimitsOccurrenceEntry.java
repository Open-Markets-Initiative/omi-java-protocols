package omi.tmx.mx.solaorderentry.sail.v1_21.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LongExposureActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LongExposureLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LongPositionActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LongPositionLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.MaximumOrderQuantityField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NetExposureActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NetExposureLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NetPositionActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.NetPositionLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.ShortExposureActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.ShortExposureLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.ShortPositionActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.ShortPositionLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TraderField;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.GroupEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * One entry of the SetGroupRiskLimitsOccurrence repeating group.
 *
 * <p>The guide states this block as (1 to 100 occurrences).</p>
 */
public final class SetGroupRiskLimitsOccurrenceEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "SetGroupRiskLimitsOccurrence";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 74, 2 };

    /**
     * Last four (4) Characters of the Trader ID
     */
    private final TraderField trader = new TraderField();

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final NetExposureActionField netExposureAction = new NetExposureActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final LongExposureActionField longExposureAction = new LongExposureActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final ShortExposureActionField shortExposureAction = new ShortExposureActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final NetPositionActionField netPositionAction = new NetPositionActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final LongPositionActionField longPositionAction = new LongPositionActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final ShortPositionActionField shortPositionAction = new ShortPositionActionField();

    /**
     * Number of contracts or shares
     */
    private final MaximumOrderQuantityField maximumOrderQuantity = new MaximumOrderQuantityField();

    /**
     * Number of contracts or shares
     */
    private final NetPositionLimitField netPositionLimit = new NetPositionLimitField();

    /**
     * Number of contracts or shares
     */
    private final LongPositionLimitField longPositionLimit = new LongPositionLimitField();

    /**
     * Number of contracts or shares
     */
    private final ShortPositionLimitField shortPositionLimit = new ShortPositionLimitField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final NetExposureLimitField netExposureLimit = new NetExposureLimitField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final LongExposureLimitField longExposureLimit = new LongExposureLimitField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final ShortExposureLimitField shortExposureLimit = new ShortExposureLimitField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(trader, group, netExposureAction, longExposureAction, shortExposureAction, netPositionAction, longPositionAction, shortPositionAction, maximumOrderQuantity, netPositionLimit, longPositionLimit, shortPositionLimit, netExposureLimit, longExposureLimit, shortExposureLimit);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Last four (4) Characters of the Trader ID
     *
     * @return the Trader field
     */
    public TraderField trader() {
        return trader;
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the NetExposureAction field
     */
    public NetExposureActionField netExposureAction() {
        return netExposureAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the LongExposureAction field
     */
    public LongExposureActionField longExposureAction() {
        return longExposureAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the ShortExposureAction field
     */
    public ShortExposureActionField shortExposureAction() {
        return shortExposureAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the NetPositionAction field
     */
    public NetPositionActionField netPositionAction() {
        return netPositionAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the LongPositionAction field
     */
    public LongPositionActionField longPositionAction() {
        return longPositionAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the ShortPositionAction field
     */
    public ShortPositionActionField shortPositionAction() {
        return shortPositionAction;
    }

    /**
     * Number of contracts or shares
     *
     * @return the MaximumOrderQuantity field
     */
    public MaximumOrderQuantityField maximumOrderQuantity() {
        return maximumOrderQuantity;
    }

    /**
     * Number of contracts or shares
     *
     * @return the NetPositionLimit field
     */
    public NetPositionLimitField netPositionLimit() {
        return netPositionLimit;
    }

    /**
     * Number of contracts or shares
     *
     * @return the LongPositionLimit field
     */
    public LongPositionLimitField longPositionLimit() {
        return longPositionLimit;
    }

    /**
     * Number of contracts or shares
     *
     * @return the ShortPositionLimit field
     */
    public ShortPositionLimitField shortPositionLimit() {
        return shortPositionLimit;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the NetExposureLimit field
     */
    public NetExposureLimitField netExposureLimit() {
        return netExposureLimit;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the LongExposureLimit field
     */
    public LongExposureLimitField longExposureLimit() {
        return longExposureLimit;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the ShortExposureLimit field
     */
    public ShortExposureLimitField shortExposureLimit() {
        return shortExposureLimit;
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
        if (!trader.parse(data, cursor)) {
            return false;
        }
        cursor += TraderField.BYTE_LENGTH;
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!netExposureAction.parse(data, cursor)) {
            return false;
        }
        cursor += NetExposureActionField.BYTE_LENGTH;
        if (!longExposureAction.parse(data, cursor)) {
            return false;
        }
        cursor += LongExposureActionField.BYTE_LENGTH;
        if (!shortExposureAction.parse(data, cursor)) {
            return false;
        }
        cursor += ShortExposureActionField.BYTE_LENGTH;
        if (!netPositionAction.parse(data, cursor)) {
            return false;
        }
        cursor += NetPositionActionField.BYTE_LENGTH;
        if (!longPositionAction.parse(data, cursor)) {
            return false;
        }
        cursor += LongPositionActionField.BYTE_LENGTH;
        if (!shortPositionAction.parse(data, cursor)) {
            return false;
        }
        cursor += ShortPositionActionField.BYTE_LENGTH;
        if (!maximumOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumOrderQuantityField.BYTE_LENGTH;
        if (!netPositionLimit.parse(data, cursor)) {
            return false;
        }
        cursor += NetPositionLimitField.BYTE_LENGTH;
        if (!longPositionLimit.parse(data, cursor)) {
            return false;
        }
        cursor += LongPositionLimitField.BYTE_LENGTH;
        if (!shortPositionLimit.parse(data, cursor)) {
            return false;
        }
        cursor += ShortPositionLimitField.BYTE_LENGTH;
        if (!netExposureLimit.parse(data, cursor)) {
            return false;
        }
        cursor += NetExposureLimitField.BYTE_LENGTH;
        if (!longExposureLimit.parse(data, cursor)) {
            return false;
        }
        cursor += LongExposureLimitField.BYTE_LENGTH;
        if (!shortExposureLimit.parse(data, cursor)) {
            return false;
        }
        cursor += ShortExposureLimitField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = trader.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = netExposureAction.encode(data, cursor);
        cursor = longExposureAction.encode(data, cursor);
        cursor = shortExposureAction.encode(data, cursor);
        cursor = netPositionAction.encode(data, cursor);
        cursor = longPositionAction.encode(data, cursor);
        cursor = shortPositionAction.encode(data, cursor);
        cursor = maximumOrderQuantity.encode(data, cursor);
        cursor = netPositionLimit.encode(data, cursor);
        cursor = longPositionLimit.encode(data, cursor);
        cursor = shortPositionLimit.encode(data, cursor);
        cursor = netExposureLimit.encode(data, cursor);
        cursor = longExposureLimit.encode(data, cursor);
        cursor = shortExposureLimit.encode(data, cursor);
        if (buffer != null && buffer.length >= 76) {
            System.arraycopy(buffer, 74, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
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
            case "Trader" -> Optional.of(trader);
            case "Group" -> Optional.of(group);
            case "NetExposureAction" -> Optional.of(netExposureAction);
            case "LongExposureAction" -> Optional.of(longExposureAction);
            case "ShortExposureAction" -> Optional.of(shortExposureAction);
            case "NetPositionAction" -> Optional.of(netPositionAction);
            case "LongPositionAction" -> Optional.of(longPositionAction);
            case "ShortPositionAction" -> Optional.of(shortPositionAction);
            case "MaximumOrderQuantity" -> Optional.of(maximumOrderQuantity);
            case "NetPositionLimit" -> Optional.of(netPositionLimit);
            case "LongPositionLimit" -> Optional.of(longPositionLimit);
            case "ShortPositionLimit" -> Optional.of(shortPositionLimit);
            case "NetExposureLimit" -> Optional.of(netExposureLimit);
            case "LongExposureLimit" -> Optional.of(longExposureLimit);
            case "ShortExposureLimit" -> Optional.of(shortExposureLimit);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof SetGroupRiskLimitsOccurrenceEntry message)) {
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
        if (!(other instanceof SetGroupRiskLimitsOccurrenceEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
