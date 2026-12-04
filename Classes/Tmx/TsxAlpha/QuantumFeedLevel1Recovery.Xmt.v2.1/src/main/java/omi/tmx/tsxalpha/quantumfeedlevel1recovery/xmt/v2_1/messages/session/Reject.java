package omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.messages.session;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.stream.Stream;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.fields.AdminIdField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.fields.RejectCodeField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.fields.RejectMessageField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.fields.RejectSubcodeField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.groups.RejectedBusinessHeaderEntry;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.groups.RejectedBusinessHeaderList;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.structs.BodyHeader;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.types.Field;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.types.Message;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.types.PrintOptions;

/**
 * Represents the Reject message from the QuantumFeedLevel1Recovery protocol.
 */
public final class Reject implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '9';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 36;

    /**
     * This message takes the rest of the bytes it is given, so where those bytes end is its own end.
     */
    public static final boolean RUNS_TO_END = true;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Reject";

    /**
     * Admin ID for short window (1 to 255). Note: 0 is not allowed as a value.
     */
    private final AdminIdField adminId = new AdminIdField();

    /**
     * Code for rejection.
     */
    private final RejectCodeField rejectCode = new RejectCodeField();

    /**
     * Reason for rejection.
     */
    private final RejectSubcodeField rejectSubcode = new RejectSubcodeField();

    /**
     * Alphanumeric descriptive message.
     */
    private final RejectMessageField rejectMessage = new RejectMessageField();

    /**
     * Business header reference without a business payload.
     */
    private final RejectedBusinessHeaderList rejectedBusinessHeader = new RejectedBusinessHeaderList();

    /**
     * Xmt Body Header
     */
    private final BodyHeader bodyHeader = new BodyHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(bodyHeader.fields(), List.<Field>of(adminId), List.<Field>of(rejectCode), List.<Field>of(rejectSubcode), List.<Field>of(rejectMessage)).flatMap(List::stream).toList();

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
     * Code for rejection.
     *
     * @return the RejectCode field
     */
    public RejectCodeField rejectCode() {
        return rejectCode;
    }

    /**
     * Reason for rejection.
     *
     * @return the RejectSubcode field
     */
    public RejectSubcodeField rejectSubcode() {
        return rejectSubcode;
    }

    /**
     * Alphanumeric descriptive message.
     *
     * @return the RejectMessage field
     */
    public RejectMessageField rejectMessage() {
        return rejectMessage;
    }

    /**
     * Business header reference without a business payload.
     *
     * <p>Its entries are counted by the NumBody outside this message: its reader writes this list's size there.</p>
     *
     * @return the RejectedBusinessHeader entries
     */
    public RejectedBusinessHeaderList rejectedBusinessHeader() {
        return rejectedBusinessHeader;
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
        return MINIMUM_BYTE_LENGTH + rejectedBusinessHeader.byteLength();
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
        if (!bodyHeader.parseFrom(data, cursor, end - 33)) {
            return false;
        }
        cursor += bodyHeader.byteLength();
        if (!adminId.parse(data, cursor)) {
            return false;
        }
        cursor += AdminIdField.BYTE_LENGTH;
        if (!rejectCode.parse(data, cursor)) {
            return false;
        }
        cursor += RejectCodeField.BYTE_LENGTH;
        if (!rejectSubcode.parse(data, cursor)) {
            return false;
        }
        cursor += RejectSubcodeField.BYTE_LENGTH;
        if (!rejectMessage.parse(data, cursor)) {
            return false;
        }
        cursor += RejectMessageField.BYTE_LENGTH;
        if (!(numBodyInputGiven ? rejectedBusinessHeader.parse(data, cursor, end, numBodyInput) : rejectedBusinessHeader.parse(data, cursor, end))) {
            return false;
        }
        cursor += rejectedBusinessHeader.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (rejectedBusinessHeader.size() > 255) {
            throw new IllegalStateException("rejectedBusinessHeader holds " + rejectedBusinessHeader.size() + " entries, more than its count field can state");
        }
        int cursor = offset;
        cursor = bodyHeader.encode(data, cursor);
        cursor = adminId.encode(data, cursor);
        cursor = rejectCode.encode(data, cursor);
        cursor = rejectSubcode.encode(data, cursor);
        cursor = rejectMessage.encode(data, cursor);
        cursor = rejectedBusinessHeader.encode(data, cursor);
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
        rejectedBusinessHeader.clear();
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
        return rejectedBusinessHeader.isRecognized();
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
        if (!rejectedBusinessHeader.isValid()) {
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
        if (!rejectCode.isDecoded()) {
            return Optional.of(rejectCode);
        }
        if (!rejectSubcode.isDecoded()) {
            return Optional.of(rejectSubcode);
        }
        if (!rejectMessage.isDecoded()) {
            return Optional.of(rejectMessage);
        }
        if (!rejectedBusinessHeader.isDecoded()) {
            return rejectedBusinessHeader.failedEntry().flatMap(RejectedBusinessHeaderEntry::failedAt);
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
            case "RejectCode" -> Optional.of(rejectCode);
            case "RejectSubcode" -> Optional.of(rejectSubcode);
            case "RejectMessage" -> Optional.of(rejectMessage);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof Reject message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(rejectedBusinessHeader.diffFields(message.rejectedBusinessHeader));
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
            rejectedBusinessHeader.toFormattedString(builder, options);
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
        rejectedBusinessHeader.toFormattedString(builder, nested);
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
        if (!(other instanceof Reject message)) {
            return false;
        }
        return fields.equals(message.fields) && rejectedBusinessHeader.equals(message.rejectedBusinessHeader);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, rejectedBusinessHeader);
    }
}
