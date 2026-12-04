package omi.flyweights.memx.memxoptions.memo.sbe.v1_3.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_3.enums.AllocRejCode;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_3.enums.AllocStatus;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_3.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_3.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_3.types.Message;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_3.types.TextView;

/**
 * Represents the AllocationInstructionAckMessage message from the Memo protocol.
 *
 * <p>
 * AllocationInstructionAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AllocationInstructionAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Allocation Instruction Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #allocReportId()} starts, from the message's start.
     */
    public static final int ALLOC_REPORT_ID_OFFSET = 0;

    /**
     * Where {@link #allocId()} starts, from the message's start.
     */
    public static final int ALLOC_ID_OFFSET = 8;

    /**
     * Where {@link #allocStatus()} starts, from the message's start.
     */
    public static final int ALLOC_STATUS_OFFSET = 28;

    /**
     * Where {@link #allocRejCode()} starts, from the message's start.
     */
    public static final int ALLOC_REJ_CODE_OFFSET = 29;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 31;

    private final TextView allocIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AllocationInstructionAckMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * AllocReportID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long allocReportId() {
        return Codec.getLongBE(buffer, offset + ALLOC_REPORT_ID_OFFSET);
    }

    /**
     * Unique identifier for this allocation instruction message - supplied by customer, similar to ClOrdId. Printable characters only (ascii HEX 0x20 to 0x7E), with the exception of &amp;, &lt;, &gt;, ” and ’.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView allocId() {
        return allocIdView.wrap(buffer, offset + ALLOC_ID_OFFSET);
    }

    /**
     * Status of request (Accepted or Rejected) AllocRejCode 78 2 AllocRejCodeType 88 C Populated when AllocStatus is not set to ‘Accepted’ NoAllocs - - RepeatingGroupDimensions 78 Y The dimensions of the Allocations Repeating Group. ReportedAllocations - - ReportAllocationsGroup N/A Y The allocations assigned to the trade - NOTE: this group contains IndividualAllocIDs for each unit of allocation, used to make further changes on those units. 5.2.11 AllocationInstructionAlert The AllocationInstructionAlert message provides an unsolicited notification of allocations applied to a previously reported Trade or Allocation. It contains the new state of the allocations with any modified fields updated and cleared fields removed. This message is sent to a customer when the contra party has applied a new Allocation Instruction to a Trade or Allocation. Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 28
     *
     * @return the value, or null when the protocol declares none for {@link #allocStatusRaw()}
     */
    public AllocStatus allocStatus() {
        return AllocStatus.get(allocStatusRaw());
    }

    /**
     * Status of request (Accepted or Rejected) AllocRejCode 78 2 AllocRejCodeType 88 C Populated when AllocStatus is not set to ‘Accepted’ NoAllocs - - RepeatingGroupDimensions 78 Y The dimensions of the Allocations Repeating Group. ReportedAllocations - - ReportAllocationsGroup N/A Y The allocations assigned to the trade - NOTE: this group contains IndividualAllocIDs for each unit of allocation, used to make further changes on those units. 5.2.11 AllocationInstructionAlert The AllocationInstructionAlert message provides an unsolicited notification of allocations applied to a previously reported Trade or Allocation. It contains the new state of the allocations with any modified fields updated and cleared fields removed. This message is sent to a customer when the contra party has applied a new Allocation Instruction to a Trade or Allocation. Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 28
     *
     * @return the value as it was sent
     */
    public short allocStatusRaw() {
        return (short) (buffer.getByte(offset + ALLOC_STATUS_OFFSET) & 0xFF);
    }

    /**
     * AllocRejCode
     *
     * @return the value, or null when the protocol declares none for {@link #allocRejCodeRaw()}
     */
    public AllocRejCode allocRejCode() {
        return AllocRejCode.get(allocRejCodeRaw());
    }

    /**
     * AllocRejCode
     *
     * @return the value as it was sent
     */
    public int allocRejCodeRaw() {
        return Codec.getShortBE(buffer, offset + ALLOC_REJ_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("allocReportId=").append(Long.toUnsignedString(allocReportId()));
        builder.append(", allocId=").append(allocId());
        AllocStatus allocStatus = allocStatus();
        if (allocStatus == null) {
            builder.append(", allocStatus=").append(allocStatusRaw());
        }
        else {
            builder.append(", allocStatus=").append(allocStatus.name());
        }
        AllocRejCode allocRejCode = allocRejCode();
        if (allocRejCode == null) {
            builder.append(", allocRejCode=").append(allocRejCodeRaw());
        }
        else {
            builder.append(", allocRejCode=").append(allocRejCode.name());
        }
        builder.append(", sendingTime=").append(sendingTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
