package omi.gpw.bondspot.marketinformation.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ClassPhaseNumberField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.InstrumentGroupCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.groups.ClassPhaseEntry;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.groups.ClassPhaseList;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.types.Field;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.types.Message;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.types.PrintOptions;

/**
 * Represents the SessionTimetableMessage message from the MarketInformation protocol.
 *
 * <p>The session timetable message indicates the timetable listing all the states changes of a Class for the current trading day</p>
 */
public final class SessionTimetableMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 140;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Session Timetable Message";

    /**
     * The number of entries that ClassPhase carries on the wire.
     */
    public static final int CLASS_PHASE_COUNT = 15;

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 17, 1 };

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Class Identification
     */
    private final InstrumentGroupCodeField instrumentGroupCode = new InstrumentGroupCodeField();

    /**
     * Indicates the number of class phases
     */
    private final ClassPhaseNumberField classPhaseNumber = new ClassPhaseNumberField();

    /**
     * A class phase of the session timetable, the start time of the phase and the phase itself, repeated 15 times
     */
    private final ClassPhaseList classPhase = new ClassPhaseList(CLASS_PHASE_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sourceSeqNum, sourceTime, systemId, sourceTimeMicroSecs, instrumentGroupCode, classPhaseNumber);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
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
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Number of micro seconds
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Class Identification
     *
     * @return the InstrumentGroupCode field
     */
    public InstrumentGroupCodeField instrumentGroupCode() {
        return instrumentGroupCode;
    }

    /**
     * Indicates the number of class phases
     *
     * @return the ClassPhaseNumber field
     */
    public ClassPhaseNumberField classPhaseNumber() {
        return classPhaseNumber;
    }

    /**
     * A class phase of the session timetable, the start time of the phase and the phase itself, repeated 15 times
     *
     * <p>This list always holds 15 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the ClassPhase entries
     */
    public ClassPhaseList classPhase() {
        return classPhase;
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
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!instrumentGroupCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentGroupCodeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!classPhaseNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ClassPhaseNumberField.BYTE_LENGTH;
        if (!classPhase.parse(data, cursor, end, CLASS_PHASE_COUNT)) {
            return false;
        }
        cursor += classPhase.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = instrumentGroupCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 18) {
            System.arraycopy(buffer, 17, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = classPhaseNumber.encode(data, cursor);
        cursor = classPhase.encode(data, cursor);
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
        classPhase.clear();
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
        return classPhase.isRecognized();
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
        if (!classPhase.isValid()) {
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
        if (!sourceSeqNum.isDecoded()) {
            return Optional.of(sourceSeqNum);
        }
        if (!sourceTime.isDecoded()) {
            return Optional.of(sourceTime);
        }
        if (!systemId.isDecoded()) {
            return Optional.of(systemId);
        }
        if (!sourceTimeMicroSecs.isDecoded()) {
            return Optional.of(sourceTimeMicroSecs);
        }
        if (!instrumentGroupCode.isDecoded()) {
            return Optional.of(instrumentGroupCode);
        }
        if (!classPhaseNumber.isDecoded()) {
            return Optional.of(classPhaseNumber);
        }
        if (!classPhase.isDecoded()) {
            return classPhase.failedEntry().flatMap(ClassPhaseEntry::failedAt);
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
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "InstrumentGroupCode" -> Optional.of(instrumentGroupCode);
            case "ClassPhaseNumber" -> Optional.of(classPhaseNumber);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SessionTimetableMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(classPhase.diffFields(message.classPhase));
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
            classPhase.toFormattedString(builder, options);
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
        classPhase.toFormattedString(builder, nested);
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
        if (!(other instanceof SessionTimetableMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && classPhase.equals(message.classPhase);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, classPhase);
    }
}
