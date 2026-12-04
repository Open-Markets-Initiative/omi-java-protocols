package omi.gpw.bondspot.bonds.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.bonds.xdp.v6_8.fields.AccruedInterestScaleCodeField;
import omi.gpw.bondspot.bonds.xdp.v6_8.fields.NumberDaysField;
import omi.gpw.bondspot.bonds.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.bonds.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.bonds.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.bonds.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.bondspot.bonds.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.bonds.xdp.v6_8.groups.AccruedInterestGroupEntry;
import omi.gpw.bondspot.bonds.xdp.v6_8.groups.AccruedInterestGroupList;
import omi.gpw.bondspot.bonds.xdp.v6_8.types.Field;
import omi.gpw.bondspot.bonds.xdp.v6_8.types.Message;
import omi.gpw.bondspot.bonds.xdp.v6_8.types.PrintOptions;

/**
 * Represents the AccruedInterestMessage message from the Bonds protocol.
 *
 * <p>This message informs about the accrued interest for bonds and mortgage- backed bonds</p>
 */
public final class AccruedInterestMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 272;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Accrued Interest Message";

    /**
     * The number of entries that AccruedInterestGroup carries on the wire.
     */
    public static final int ACCRUED_INTEREST_GROUP_COUNT = 31;

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 21, 3 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of days for which accrued interest is provided
     */
    private final NumberDaysField numberDays = new NumberDaysField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Applicable to all accrued interests
     */
    private final AccruedInterestScaleCodeField accruedInterestScaleCode = new AccruedInterestScaleCodeField();

    /**
     * Group repeated 31 times, the combination Date / Accrued Interest
     */
    private final AccruedInterestGroupList accruedInterestGroup = new AccruedInterestGroupList(ACCRUED_INTEREST_GROUP_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, sourceSeqNum, systemId, numberDays, sourceTimeMicroSecs, accruedInterestScaleCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Number of days for which accrued interest is provided
     *
     * @return the NumberDays field
     */
    public NumberDaysField numberDays() {
        return numberDays;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Applicable to all accrued interests
     *
     * @return the AccruedInterestScaleCode field
     */
    public AccruedInterestScaleCodeField accruedInterestScaleCode() {
        return accruedInterestScaleCode;
    }

    /**
     * Group repeated 31 times, the combination Date / Accrued Interest
     *
     * <p>This list always holds 31 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the AccruedInterestGroup entries
     */
    public AccruedInterestGroupList accruedInterestGroup() {
        return accruedInterestGroup;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!numberDays.parse(data, cursor)) {
            return false;
        }
        cursor += NumberDaysField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!accruedInterestScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += AccruedInterestScaleCodeField.BYTE_LENGTH;
        cursor += 3; // padding
        if (!accruedInterestGroup.parse(data, cursor, end, ACCRUED_INTEREST_GROUP_COUNT)) {
            return false;
        }
        cursor += accruedInterestGroup.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = numberDays.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = accruedInterestScaleCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 24) {
            System.arraycopy(buffer, 21, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
        cursor = accruedInterestGroup.encode(data, cursor);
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
        accruedInterestGroup.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return accruedInterestGroup.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!accruedInterestGroup.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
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
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!sourceTime.isDecoded()) {
            return Optional.of(sourceTime);
        }
        if (!sourceSeqNum.isDecoded()) {
            return Optional.of(sourceSeqNum);
        }
        if (!systemId.isDecoded()) {
            return Optional.of(systemId);
        }
        if (!numberDays.isDecoded()) {
            return Optional.of(numberDays);
        }
        if (!sourceTimeMicroSecs.isDecoded()) {
            return Optional.of(sourceTimeMicroSecs);
        }
        if (!accruedInterestScaleCode.isDecoded()) {
            return Optional.of(accruedInterestScaleCode);
        }
        if (!accruedInterestGroup.isDecoded()) {
            return accruedInterestGroup.failedEntry().flatMap(AccruedInterestGroupEntry::failedAt);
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SystemId" -> Optional.of(systemId);
            case "NumberDays" -> Optional.of(numberDays);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "AccruedInterestScaleCode" -> Optional.of(accruedInterestScaleCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AccruedInterestMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(accruedInterestGroup.diffFields(message.accruedInterestGroup));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            accruedInterestGroup.toFormattedString(builder, options);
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
        accruedInterestGroup.toFormattedString(builder, nested);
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
        if (!(other instanceof AccruedInterestMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && accruedInterestGroup.equals(message.accruedInterestGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, accruedInterestGroup);
    }
}
