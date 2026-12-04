package omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application;

import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.enums.TargetId;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.types.Codec;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.types.Message;

/**
 * Represents the DropCopyInitiateOperationConfirmedMessage message from the DropCopy protocol.
 *
 * <p>
 * TMPDC initiate operation confirmed message, with which Taifex answers with a report start notice.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DropCopyInitiateOperationConfirmedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Drop Copy Initiate Operation Confirmed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 0;

    /**
     * Where {@link #fcmId()} starts, from the message's start.
     */
    public static final int FCM_ID_OFFSET = 1;

    /**
     * Where {@link #targetId()} starts, from the message's start.
     */
    public static final int TARGET_ID_OFFSET = 3;

    /**
     * Where {@link #reqCmSeq()} starts, from the message's start.
     */
    public static final int REQ_CM_SEQ_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DropCopyInitiateOperationConfirmedMessage() {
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
     * FCM ID, read from the FCM ID Mapping File P06.
     *
     * @return the value
     */
    public int fcmId() {
        return Codec.getShortBE(buffer, offset + FCM_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Target ID, naming the report this message carries and the line it is sent on.
     *
     * @return the value, or null when the protocol declares none for {@link #targetIdRaw()}
     */
    public TargetId targetId() {
        return TargetId.get(targetIdRaw());
    }

    /**
     * Target ID, naming the report this message carries and the line it is sent on.
     *
     * @return the value as it was sent
     */
    public short targetIdRaw() {
        return (short) (buffer.getByte(offset + TARGET_ID_OFFSET) & 0xFF);
    }

    /**
     * Request report start No, corresponding to the rpt_seq of the reports the connection will receive.
     *
     * @return the value
     */
    public long reqCmSeq() {
        return Codec.getIntBE(buffer, offset + REQ_CM_SEQ_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", fcmId=").append(fcmId());
        TargetId targetId = targetId();
        if (targetId == null) {
            builder.append(", targetId=").append(targetIdRaw());
        }
        else {
            builder.append(", targetId=").append(targetId.name());
        }
        builder.append(", reqCmSeq=").append(reqCmSeq());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
