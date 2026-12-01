package omi.jpx.tseequities.indexstatistics.flex.v19_5.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.ComparisonTypeField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.CurrentPriceValueField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.NetChangeField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.RankField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.RankedIssueCodeField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.SecondSignField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.SecondUnitFlagField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.SignField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.StateSignField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.fields.UnitFlagField;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.types.Field;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.types.GroupEntry;
import omi.jpx.tseequities.indexstatistics.flex.v19_5.types.PrintOptions;

/**
 * One entry of the TopRankByNetChange repeating group.
 *
 * <p>Top rank by net change</p>
 */
public final class TopRankByNetChangeEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "TopRankByNetChange";

    /**
     * Indicates the rank.
     */
    private final RankField rank = new RankField();

    /**
     * Indicates the issue code.
     */
    private final RankedIssueCodeField rankedIssueCode = new RankedIssueCodeField();

    /**
     * Indicates the state of the current price.
     */
    private final StateSignField stateSign = new StateSignField();

    /**
     * Indicates that this is the unit flag.
     */
    private final UnitFlagField unitFlag = new UnitFlagField();

    /**
     * Indicates the current price.
     */
    private final CurrentPriceValueField currentPriceValue = new CurrentPriceValueField();

    /**
     * Indicates the sign of Day-on-day comparison.
     */
    private final SignField sign = new SignField();

    /**
     * Indicates comparison type.
     */
    private final ComparisonTypeField comparisonType = new ComparisonTypeField();

    /**
     * Indicates that this is the unit flag.
     */
    private final SecondUnitFlagField secondUnitFlag = new SecondUnitFlagField();

    /**
     * Indicates the net change.
     */
    private final NetChangeField netChange = new NetChangeField();

    /**
     * Indicates the sign of Day-on-day comparison.
     */
    private final SecondSignField secondSign = new SecondSignField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(rank, rankedIssueCode, stateSign, unitFlag, currentPriceValue, sign, comparisonType, secondUnitFlag, netChange, secondSign);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Indicates the rank.
     *
     * @return the Rank field
     */
    public RankField rank() {
        return rank;
    }

    /**
     * Indicates the issue code.
     *
     * @return the RankedIssueCode field
     */
    public RankedIssueCodeField rankedIssueCode() {
        return rankedIssueCode;
    }

    /**
     * Indicates the state of the current price.
     *
     * @return the StateSign field
     */
    public StateSignField stateSign() {
        return stateSign;
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the UnitFlag field
     */
    public UnitFlagField unitFlag() {
        return unitFlag;
    }

    /**
     * Indicates the current price.
     *
     * @return the CurrentPriceValue field
     */
    public CurrentPriceValueField currentPriceValue() {
        return currentPriceValue;
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the Sign field
     */
    public SignField sign() {
        return sign;
    }

    /**
     * Indicates comparison type.
     *
     * @return the ComparisonType field
     */
    public ComparisonTypeField comparisonType() {
        return comparisonType;
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the SecondUnitFlag field
     */
    public SecondUnitFlagField secondUnitFlag() {
        return secondUnitFlag;
    }

    /**
     * Indicates the net change.
     *
     * @return the NetChange field
     */
    public NetChangeField netChange() {
        return netChange;
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the SecondSign field
     */
    public SecondSignField secondSign() {
        return secondSign;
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
        if (!rank.parse(data, cursor)) {
            return false;
        }
        cursor += RankField.BYTE_LENGTH;
        if (!rankedIssueCode.parse(data, cursor)) {
            return false;
        }
        cursor += RankedIssueCodeField.BYTE_LENGTH;
        if (!stateSign.parse(data, cursor)) {
            return false;
        }
        cursor += StateSignField.BYTE_LENGTH;
        if (!unitFlag.parse(data, cursor)) {
            return false;
        }
        cursor += UnitFlagField.BYTE_LENGTH;
        if (!currentPriceValue.parse(data, cursor)) {
            return false;
        }
        cursor += CurrentPriceValueField.BYTE_LENGTH;
        if (!sign.parse(data, cursor)) {
            return false;
        }
        cursor += SignField.BYTE_LENGTH;
        if (!comparisonType.parse(data, cursor)) {
            return false;
        }
        cursor += ComparisonTypeField.BYTE_LENGTH;
        if (!secondUnitFlag.parse(data, cursor)) {
            return false;
        }
        cursor += SecondUnitFlagField.BYTE_LENGTH;
        if (!netChange.parse(data, cursor)) {
            return false;
        }
        cursor += NetChangeField.BYTE_LENGTH;
        return secondSign.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = rank.encode(data, cursor);
        cursor = rankedIssueCode.encode(data, cursor);
        cursor = stateSign.encode(data, cursor);
        cursor = unitFlag.encode(data, cursor);
        cursor = currentPriceValue.encode(data, cursor);
        cursor = sign.encode(data, cursor);
        cursor = comparisonType.encode(data, cursor);
        cursor = secondUnitFlag.encode(data, cursor);
        cursor = netChange.encode(data, cursor);
        cursor = secondSign.encode(data, cursor);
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
            case "Rank" -> Optional.of(rank);
            case "RankedIssueCode" -> Optional.of(rankedIssueCode);
            case "StateSign" -> Optional.of(stateSign);
            case "UnitFlag" -> Optional.of(unitFlag);
            case "CurrentPriceValue" -> Optional.of(currentPriceValue);
            case "Sign" -> Optional.of(sign);
            case "ComparisonType" -> Optional.of(comparisonType);
            case "SecondUnitFlag" -> Optional.of(secondUnitFlag);
            case "NetChange" -> Optional.of(netChange);
            case "SecondSign" -> Optional.of(secondSign);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof TopRankByNetChangeEntry message)) {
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
        if (!(other instanceof TopRankByNetChangeEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
