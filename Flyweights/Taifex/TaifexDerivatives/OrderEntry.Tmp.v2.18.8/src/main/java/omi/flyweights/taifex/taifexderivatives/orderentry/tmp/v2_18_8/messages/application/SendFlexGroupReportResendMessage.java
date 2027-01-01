package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.IsEof;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.MsgTypeExt;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.PartId;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.WideStatusCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the SendFlexGroupReportResendMessage message from the OrderEntry protocol.
 *
 * <p>
 * Send FLEX group report resend message, which carries the group report messages between request_start_seq plus one and end_out_bound_num, split across several messages where they exceed one message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SendFlexGroupReportResendMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Send Flex Group Report Resend Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 14;

    /**
     * Where {@link #msgTypeExt()} starts, from the message's start.
     */
    public static final int MSG_TYPE_EXT_OFFSET = 0;

    /**
     * Where {@link #preserve()} starts, from the message's start.
     */
    public static final int PRESERVE_OFFSET = 1;

    /**
     * Where {@link #msgTimeNs()} starts, from the message's start.
     */
    public static final int MSG_TIME_NS_OFFSET = 2;

    /**
     * Where {@link #wideStatusCode()} starts, from the message's start.
     */
    public static final int WIDE_STATUS_CODE_OFFSET = 6;

    /**
     * Where {@link #partId()} starts, from the message's start.
     */
    public static final int PART_ID_OFFSET = 8;

    /**
     * Where {@link #isEof()} starts, from the message's start.
     */
    public static final int IS_EOF_OFFSET = 9;

    /**
     * Where {@link #fileSize()} starts, from the message's start.
     */
    public static final int FILE_SIZE_OFFSET = 10;

    /**
     * Where {@link #dataUint8HdrMsgLength()} starts, from the message's start.
     */
    public static final int DATA_UINT_8_HDR_MSG_LENGTH_OFFSET = 14;

    private final UnsafeBuffer dataUint8HdrMsgLengthView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SendFlexGroupReportResendMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #dataUint8HdrMsgLength()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        long given = (long) end - offset;
        return (int) (given < length ? length : given);
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Expanded MessageType, by which additional subcategories of a MessageType assign different functionalities based on each specific definition.
     *
     * @return the value, or null when the protocol declares none for {@link #msgTypeExtRaw()}
     */
    public MsgTypeExt msgTypeExt() {
        return MsgTypeExt.get(msgTypeExtRaw());
    }

    /**
     * Expanded MessageType, by which additional subcategories of a MessageType assign different functionalities based on each specific definition.
     *
     * @return the value as it was sent
     */
    public short msgTypeExtRaw() {
        return (short) (buffer.getByte(offset + MSG_TYPE_EXT_OFFSET) & 0xFF);
    }

    /**
     * Preserve, whose default is 0.
     *
     * @return the value
     */
    public short preserve() {
        return (short) (buffer.getByte(offset + PRESERVE_OFFSET) & 0xFF);
    }

    /**
     * Nanosecond-level timing details for the msg_time field in the hdr, of which currently only data at the microsecond level is available.
     *
     * @return the value
     */
    public long msgTimeNs() {
        return Codec.getIntBE(buffer, offset + MSG_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Status code, referring to the Error Message Table.
     *
     * @return the value, or null when the protocol declares none for {@link #wideStatusCodeRaw()}
     */
    public WideStatusCode wideStatusCode() {
        return WideStatusCode.get(wideStatusCodeRaw());
    }

    /**
     * Status code, referring to the Error Message Table.
     *
     * @return the value as it was sent
     */
    public int wideStatusCodeRaw() {
        return Codec.getShortBE(buffer, offset + WIDE_STATUS_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Partition ID, referring to Section 3.6.
     *
     * @return the value, or null when the protocol declares none for {@link #partIdRaw()}
     */
    public PartId partId() {
        return PartId.get(partIdRaw());
    }

    /**
     * Partition ID, referring to Section 3.6.
     *
     * @return the value as it was sent
     */
    public short partIdRaw() {
        return (short) (buffer.getByte(offset + PART_ID_OFFSET) & 0xFF);
    }

    /**
     * End-of-file symbol.
     *
     * @return the value, or null when the protocol declares none for {@link #isEofRaw()}
     */
    public IsEof isEof() {
        return IsEof.get(isEofRaw());
    }

    /**
     * End-of-file symbol.
     *
     * @return the value as it was sent
     */
    public short isEofRaw() {
        return (short) (buffer.getByte(offset + IS_EOF_OFFSET) & 0xFF);
    }

    /**
     * Total length of file sent.
     *
     * @return the value
     */
    public long fileSize() {
        return Codec.getIntBE(buffer, offset + FILE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Data, containing all messages between request_start_seq plus one and end_out_bound_num.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer dataUint8HdrMsgLength() {
        dataUint8HdrMsgLengthView.wrap(buffer, offset + DATA_UINT_8_HDR_MSG_LENGTH_OFFSET, byteLength() - DATA_UINT_8_HDR_MSG_LENGTH_OFFSET);
        return dataUint8HdrMsgLengthView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MsgTypeExt msgTypeExt = msgTypeExt();
        if (msgTypeExt == null) {
            builder.append("msgTypeExt=").append(msgTypeExtRaw());
        }
        else {
            builder.append("msgTypeExt=").append(msgTypeExt.name());
        }
        builder.append(", preserve=").append(preserve());
        builder.append(", msgTimeNs=").append(msgTimeNs());
        WideStatusCode wideStatusCode = wideStatusCode();
        if (wideStatusCode == null) {
            builder.append(", wideStatusCode=").append(wideStatusCodeRaw());
        }
        else {
            builder.append(", wideStatusCode=").append(wideStatusCode.name());
        }
        PartId partId = partId();
        if (partId == null) {
            builder.append(", partId=").append(partIdRaw());
        }
        else {
            builder.append(", partId=").append(partId.name());
        }
        IsEof isEof = isEof();
        if (isEof == null) {
            builder.append(", isEof=").append(isEofRaw());
        }
        else {
            builder.append(", isEof=").append(isEof.name());
        }
        builder.append(", fileSize=").append(fileSize());
        builder.append(", dataUint8HdrMsgLength=").append('[').append(dataUint8HdrMsgLength().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
