package omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7.enums.MsgTypeExt;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7.enums.PartId;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7.enums.TargetId;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7.enums.WideStatusCode;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7.types.Message;

/**
 * Represents the FlexDropCopyInitiateOperationConfirmedMessage message from the DropCopy protocol.
 *
 * <p>
 * TMPDC initiate FLEX operation confirmed message, with which Taifex confirms the FLEX drop copy subscription.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FlexDropCopyInitiateOperationConfirmedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Flex Drop Copy Initiate Operation Confirmed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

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
     * Where {@link #partId()} starts, from the message's start.
     */
    public static final int PART_ID_OFFSET = 6;

    /**
     * Where {@link #wideStatusCode()} starts, from the message's start.
     */
    public static final int WIDE_STATUS_CODE_OFFSET = 7;

    /**
     * Where {@link #fcmId()} starts, from the message's start.
     */
    public static final int FCM_ID_OFFSET = 9;

    /**
     * Where {@link #targetId()} starts, from the message's start.
     */
    public static final int TARGET_ID_OFFSET = 11;

    /**
     * Where {@link #reqCmSeq()} starts, from the message's start.
     */
    public static final int REQ_CM_SEQ_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FlexDropCopyInitiateOperationConfirmedMessage() {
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
        MsgTypeExt msgTypeExt = msgTypeExt();
        if (msgTypeExt == null) {
            builder.append("msgTypeExt=").append(msgTypeExtRaw());
        }
        else {
            builder.append("msgTypeExt=").append(msgTypeExt.name());
        }
        builder.append(", preserve=").append(preserve());
        builder.append(", msgTimeNs=").append(msgTimeNs());
        PartId partId = partId();
        if (partId == null) {
            builder.append(", partId=").append(partIdRaw());
        }
        else {
            builder.append(", partId=").append(partId.name());
        }
        WideStatusCode wideStatusCode = wideStatusCode();
        if (wideStatusCode == null) {
            builder.append(", wideStatusCode=").append(wideStatusCodeRaw());
        }
        else {
            builder.append(", wideStatusCode=").append(wideStatusCode.name());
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
