package omi.memx.memxoptions.memo.sbe.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.AllocIdField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.AllocRejCodeField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.AllocReportIdField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.AllocStatusField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.SendingTimeField;
import omi.memx.memxoptions.memo.sbe.v1_3.types.Field;
import omi.memx.memxoptions.memo.sbe.v1_3.types.Message;
import omi.memx.memxoptions.memo.sbe.v1_3.types.PrintOptions;

/**
 * Represents the AllocationInstructionAckMessage message from the Memo protocol.
 *
 * <p>AllocationInstructionAckMessage</p>
 */
public final class AllocationInstructionAckMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u001B';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Allocation Instruction Ack Message";

    /**
     * AllocReportID
     */
    private final AllocReportIdField allocReportId = new AllocReportIdField();

    /**
     * Unique identifier for this allocation instruction message - supplied by customer, similar to ClOrdId. Printable characters only (ascii HEX 0x20 to 0x7E), with the exception of &amp;, &lt;, &gt;, ” and ’.
     */
    private final AllocIdField allocId = new AllocIdField();

    /**
     * Status of request (Accepted or Rejected) AllocRejCode 78 2 AllocRejCodeType 88 C Populated when AllocStatus is not set to ‘Accepted’ NoAllocs - - RepeatingGroupDimensions 78 Y The dimensions of the Allocations Repeating Group. ReportedAllocations - - ReportAllocationsGroup N/A Y The allocations assigned to the trade - NOTE: this group contains IndividualAllocIDs for each unit of allocation, used to make further changes on those units. 5.2.11 AllocationInstructionAlert The AllocationInstructionAlert message provides an unsolicited notification of allocations applied to a previously reported Trade or Allocation. It contains the new state of the allocations with any modified fields updated and cleared fields removed. This message is sent to a customer when the contra party has applied a new Allocation Instruction to a Trade or Allocation. Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 28
     */
    private final AllocStatusField allocStatus = new AllocStatusField();

    /**
     * AllocRejCode
     */
    private final AllocRejCodeField allocRejCode = new AllocRejCodeField();

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(allocReportId, allocId, allocStatus, allocRejCode, sendingTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * AllocReportID
     *
     * @return the AllocReportId field
     */
    public AllocReportIdField allocReportId() {
        return allocReportId;
    }

    /**
     * Unique identifier for this allocation instruction message - supplied by customer, similar to ClOrdId. Printable characters only (ascii HEX 0x20 to 0x7E), with the exception of &amp;, &lt;, &gt;, ” and ’.
     *
     * @return the AllocId field
     */
    public AllocIdField allocId() {
        return allocId;
    }

    /**
     * Status of request (Accepted or Rejected) AllocRejCode 78 2 AllocRejCodeType 88 C Populated when AllocStatus is not set to ‘Accepted’ NoAllocs - - RepeatingGroupDimensions 78 Y The dimensions of the Allocations Repeating Group. ReportedAllocations - - ReportAllocationsGroup N/A Y The allocations assigned to the trade - NOTE: this group contains IndividualAllocIDs for each unit of allocation, used to make further changes on those units. 5.2.11 AllocationInstructionAlert The AllocationInstructionAlert message provides an unsolicited notification of allocations applied to a previously reported Trade or Allocation. It contains the new state of the allocations with any modified fields updated and cleared fields removed. This message is sent to a customer when the contra party has applied a new Allocation Instruction to a Trade or Allocation. Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 28
     *
     * @return the AllocStatus field
     */
    public AllocStatusField allocStatus() {
        return allocStatus;
    }

    /**
     * AllocRejCode
     *
     * @return the AllocRejCode field
     */
    public AllocRejCodeField allocRejCode() {
        return allocRejCode;
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(sendingTime.value());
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
        if (!allocReportId.parse(data, cursor)) {
            return false;
        }
        cursor += AllocReportIdField.BYTE_LENGTH;
        if (!allocId.parse(data, cursor)) {
            return false;
        }
        cursor += AllocIdField.BYTE_LENGTH;
        if (!allocStatus.parse(data, cursor)) {
            return false;
        }
        cursor += AllocStatusField.BYTE_LENGTH;
        if (!allocRejCode.parse(data, cursor)) {
            return false;
        }
        cursor += AllocRejCodeField.BYTE_LENGTH;
        return sendingTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = allocReportId.encode(data, cursor);
        cursor = allocId.encode(data, cursor);
        cursor = allocStatus.encode(data, cursor);
        cursor = allocRejCode.encode(data, cursor);
        cursor = sendingTime.encode(data, cursor);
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
            case "AllocReportId" -> Optional.of(allocReportId);
            case "AllocId" -> Optional.of(allocId);
            case "AllocStatus" -> Optional.of(allocStatus);
            case "AllocRejCode" -> Optional.of(allocRejCode);
            case "SendingTime" -> Optional.of(sendingTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AllocationInstructionAckMessage message)) {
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
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof AllocationInstructionAckMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
