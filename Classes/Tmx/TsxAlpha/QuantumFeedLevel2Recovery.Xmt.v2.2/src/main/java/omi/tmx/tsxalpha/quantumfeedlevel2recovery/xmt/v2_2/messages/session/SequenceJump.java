package omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.messages.session;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.stream.Stream;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.AdminIdField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.ReasonCodeField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.groups.SequenceJumpRecordEntry;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.groups.SequenceJumpRecordList;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.structs.BodyHeader;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Field;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Message;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.PrintOptions;

/**
 * Represents the SequenceJump message from the QuantumFeedLevel2Recovery protocol.
 */
public final class SequenceJump implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '6';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 5;

    /**
     * This message takes the rest of the bytes it is given, so where those bytes end is its own end.
     */
    public static final boolean RUNS_TO_END = true;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Sequence Jump";

    /**
     * Admin ID for short window (1 to 255). Note: 0 is not allowed as a value.
     */
    private final AdminIdField adminId = new AdminIdField();

    /**
     * Reason code for the jump.
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Sequence Jump Record
     */
    private final SequenceJumpRecordList sequenceJumpRecord = new SequenceJumpRecordList();

    /**
     * Xmt Body Header
     */
    private final BodyHeader bodyHeader = new BodyHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(bodyHeader.fields(), List.<Field>of(adminId), List.<Field>of(reasonCode)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Admin ID for short window (1 to 255). Note: 0 is not allowed as a value.
     *
     * @return the AdminId field
     */
    public AdminIdField adminId() {
        return adminId;
    }

    /**
     * Reason code for the jump.
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Sequence Jump Record
     *
     * <p>Its entries are counted by the NumBody outside this message: its reader writes this list's size there.</p>
     *
     * @return the SequenceJumpRecord entries
     */
    public SequenceJumpRecordList sequenceJumpRecord() {
        return sequenceJumpRecord;
    }

    /**
     * Xmt Body Header
     *
     * @return the BodyHeader record
     */
    public BodyHeader bodyHeader() {
        return bodyHeader;
    }

    private long numBodyInput;

    private boolean numBodyInputGiven;

    private boolean numBodyInputKnown;

    /**
     * Gives this message the NumBody that the bytes around it state, which its rules read.
     *
     * <p>Where none is given, a decode reads entries until the bytes it is handed end. A given value is kept until another is given.</p>
     *
     * @param value the NumBody
     */
    public void numBodyInput(long value) {
        this.numBodyInput = value;
        this.numBodyInputGiven = true;
        this.numBodyInputKnown = true;
    }

    /**
     * Returns the NumBody this message's rules read: as given, or as its width stated it at its last decode.
     *
     * @return the NumBody, or empty when none is given or known
     */
    public OptionalLong numBodyInput() {
        return numBodyInputKnown ? OptionalLong.of(numBodyInput) : OptionalLong.empty();
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + sequenceJumpRecord.byteLength();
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!bodyHeader.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += bodyHeader.byteLength();
        if (!adminId.parse(data, cursor)) {
            return false;
        }
        cursor += AdminIdField.BYTE_LENGTH;
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        if (!(numBodyInputGiven ? sequenceJumpRecord.parse(data, cursor, end, numBodyInput) : sequenceJumpRecord.parse(data, cursor, end))) {
            return false;
        }
        cursor += sequenceJumpRecord.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (sequenceJumpRecord.size() > 255) {
            throw new IllegalStateException("sequenceJumpRecord holds " + sequenceJumpRecord.size() + " entries, more than its count field can state");
        }
        int cursor = offset;
        cursor = bodyHeader.encode(data, cursor);
        cursor = adminId.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
        cursor = sequenceJumpRecord.encode(data, cursor);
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
        bodyHeader.clear();
        sequenceJumpRecord.clear();
        this.numBodyInputKnown = numBodyInputGiven;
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
        return sequenceJumpRecord.isRecognized();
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
        if (!sequenceJumpRecord.isValid()) {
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
        if (!bodyHeader.isDecoded()) {
            return bodyHeader.failedAt();
        }
        if (!adminId.isDecoded()) {
            return Optional.of(adminId);
        }
        if (!reasonCode.isDecoded()) {
            return Optional.of(reasonCode);
        }
        if (!sequenceJumpRecord.isDecoded()) {
            return sequenceJumpRecord.failedEntry().flatMap(SequenceJumpRecordEntry::failedAt);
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
            case "AdminId" -> Optional.of(adminId);
            case "ReasonCode" -> Optional.of(reasonCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SequenceJump message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(sequenceJumpRecord.diffFields(message.sequenceJumpRecord));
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
            sequenceJumpRecord.toFormattedString(builder, options);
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
        sequenceJumpRecord.toFormattedString(builder, nested);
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
        if (!(other instanceof SequenceJump message)) {
            return false;
        }
        return fields.equals(message.fields) && sequenceJumpRecord.equals(message.sequenceJumpRecord);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, sequenceJumpRecord);
    }
}
