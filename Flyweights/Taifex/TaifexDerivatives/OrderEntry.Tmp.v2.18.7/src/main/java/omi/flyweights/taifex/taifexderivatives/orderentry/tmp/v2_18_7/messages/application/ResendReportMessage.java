package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.IsEof;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the ResendReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * Resend report message, carrying the messages in the interval between request_start_seq+1 and end_out_bound_num.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResendReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Resend Report Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 6;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 0;

    /**
     * Where {@link #isEof()} starts, from the message's start.
     */
    public static final int IS_EOF_OFFSET = 1;

    /**
     * Where {@link #fileSize()} starts, from the message's start.
     */
    public static final int FILE_SIZE_OFFSET = 2;

    /**
     * Where {@link #dataUint8HdrMsgLength()} starts, from the message's start.
     */
    public static final int DATA_UINT_8_HDR_MSG_LENGTH_OFFSET = 6;

    private final UnsafeBuffer dataUint8HdrMsgLengthView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResendReportMessage() {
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
     * Status code, referring to the Error Message Tables.
     *
     * @return the value, or null when the protocol declares none for {@link #statusCodeRaw()}
     */
    public StatusCode statusCode() {
        return StatusCode.get(statusCodeRaw());
    }

    /**
     * Status code, referring to the Error Message Tables.
     *
     * @return the value as it was sent
     */
    public short statusCodeRaw() {
        return (short) (buffer.getByte(offset + STATUS_CODE_OFFSET) & 0xFF);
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
     * Data, containing all messages between request_start_seq+1 and end_out_bound_num.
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
        StatusCode statusCode = statusCode();
        if (statusCode == null) {
            builder.append("statusCode=").append(statusCodeRaw());
        }
        else {
            builder.append("statusCode=").append(statusCode.name());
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
