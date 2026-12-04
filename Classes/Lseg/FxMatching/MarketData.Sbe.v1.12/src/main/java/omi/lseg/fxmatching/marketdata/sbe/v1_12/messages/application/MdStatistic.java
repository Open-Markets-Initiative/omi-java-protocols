package omi.lseg.fxmatching.marketdata.sbe.v1_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.GlobalSeqNumField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.LastUpdateTimeField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.MdStatisticEndDateField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.MdStatisticStartDateField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.SecurityIdField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.structs.MDStatisticNoMDEntriesGroups;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.structs.SettlDate;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.Field;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.Message;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.PrintOptions;

/**
 * Represents the MdStatistic message from the MarketData protocol.
 *
 * <p>Market Data Statistics</p>
 */
public final class MdStatistic implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 40;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Md Statistic";

    /**
     * Instrument ID
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Date and Time of the Last Security Definition Add/Modify or Delete for the instrument
     */
    private final LastUpdateTimeField lastUpdateTime = new LastUpdateTimeField();

    /**
     * Global Seq Num
     */
    private final GlobalSeqNumField globalSeqNum = new GlobalSeqNumField();

    /**
     * Start time of range for which statistical data is collected
     */
    private final MdStatisticStartDateField mdStatisticStartDate = new MdStatisticStartDateField();

    /**
     * End time of range for which statistical data is collected
     */
    private final MdStatisticEndDateField mdStatisticEndDate = new MdStatisticEndDateField();

    /**
     * Instrument list and definition
     */
    private final SettlDate settlDate = new SettlDate();

    /**
     * NoMDEntries Block
     */
    private final MDStatisticNoMDEntriesGroups mDStatisticNoMDEntriesGroups = new MDStatisticNoMDEntriesGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(securityId), List.<Field>of(lastUpdateTime), List.<Field>of(globalSeqNum), settlDate.fields(), List.<Field>of(mdStatisticStartDate), List.<Field>of(mdStatisticEndDate)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Instrument ID
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Date and Time of the Last Security Definition Add/Modify or Delete for the instrument
     *
     * @return the LastUpdateTime field
     */
    public LastUpdateTimeField lastUpdateTime() {
        return lastUpdateTime;
    }

    /**
     * Global Seq Num
     *
     * @return the GlobalSeqNum field
     */
    public GlobalSeqNumField globalSeqNum() {
        return globalSeqNum;
    }

    /**
     * Start time of range for which statistical data is collected
     *
     * @return the MdStatisticStartDate field
     */
    public MdStatisticStartDateField mdStatisticStartDate() {
        return mdStatisticStartDate;
    }

    /**
     * End time of range for which statistical data is collected
     *
     * @return the MdStatisticEndDate field
     */
    public MdStatisticEndDateField mdStatisticEndDate() {
        return mdStatisticEndDate;
    }

    /**
     * Instrument list and definition
     *
     * @return the SettlDate record
     */
    public SettlDate settlDate() {
        return settlDate;
    }

    /**
     * NoMDEntries Block
     *
     * @return the MDStatisticNoMDEntriesGroups record
     */
    public MDStatisticNoMDEntriesGroups mDStatisticNoMDEntriesGroups() {
        return mDStatisticNoMDEntriesGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + mDStatisticNoMDEntriesGroups.byteLength() - MDStatisticNoMDEntriesGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(lastUpdateTime.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!lastUpdateTime.parse(data, cursor)) {
            return false;
        }
        cursor += LastUpdateTimeField.BYTE_LENGTH;
        if (!globalSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += GlobalSeqNumField.BYTE_LENGTH;
        if (!settlDate.parseFrom(data, cursor, end - 20)) {
            return false;
        }
        cursor += settlDate.byteLength();
        if (!mdStatisticStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += MdStatisticStartDateField.BYTE_LENGTH;
        if (!mdStatisticEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += MdStatisticEndDateField.BYTE_LENGTH;
        if (!mDStatisticNoMDEntriesGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += mDStatisticNoMDEntriesGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = securityId.encode(data, cursor);
        cursor = lastUpdateTime.encode(data, cursor);
        cursor = globalSeqNum.encode(data, cursor);
        cursor = settlDate.encode(data, cursor);
        cursor = mdStatisticStartDate.encode(data, cursor);
        cursor = mdStatisticEndDate.encode(data, cursor);
        cursor = mDStatisticNoMDEntriesGroups.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        settlDate.clear();
        mDStatisticNoMDEntriesGroups.clear();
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
        return mDStatisticNoMDEntriesGroups.isRecognized();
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
        if (!mDStatisticNoMDEntriesGroups.isValid()) {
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
        if (!securityId.isDecoded()) {
            return Optional.of(securityId);
        }
        if (!lastUpdateTime.isDecoded()) {
            return Optional.of(lastUpdateTime);
        }
        if (!globalSeqNum.isDecoded()) {
            return Optional.of(globalSeqNum);
        }
        if (!settlDate.isDecoded()) {
            return settlDate.failedAt();
        }
        if (!mdStatisticStartDate.isDecoded()) {
            return Optional.of(mdStatisticStartDate);
        }
        if (!mdStatisticEndDate.isDecoded()) {
            return Optional.of(mdStatisticEndDate);
        }
        if (!mDStatisticNoMDEntriesGroups.isDecoded()) {
            return mDStatisticNoMDEntriesGroups.failedAt();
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
            case "SecurityId" -> Optional.of(securityId);
            case "LastUpdateTime" -> Optional.of(lastUpdateTime);
            case "GlobalSeqNum" -> Optional.of(globalSeqNum);
            case "MdStatisticStartDate" -> Optional.of(mdStatisticStartDate);
            case "MdStatisticEndDate" -> Optional.of(mdStatisticEndDate);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MdStatistic message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mDStatisticNoMDEntriesGroups.diffFields(message.mDStatisticNoMDEntriesGroups));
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
            mDStatisticNoMDEntriesGroups.toFormattedString(builder, options);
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
        mDStatisticNoMDEntriesGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof MdStatistic message)) {
            return false;
        }
        return fields.equals(message.fields) && mDStatisticNoMDEntriesGroups.equals(message.mDStatisticNoMDEntriesGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mDStatisticNoMDEntriesGroups);
    }
}
