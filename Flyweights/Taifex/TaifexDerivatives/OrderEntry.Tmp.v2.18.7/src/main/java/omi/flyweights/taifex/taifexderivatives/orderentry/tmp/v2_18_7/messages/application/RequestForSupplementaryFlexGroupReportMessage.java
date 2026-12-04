package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.MsgTypeExt;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.PartId;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;

/**
 * Represents the RequestForSupplementaryFlexGroupReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * Request for supplementary FLEX group report message, with which the futures commission merchant requests the group messages from request_start_seq plus one to end_out_bound_num.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestForSupplementaryFlexGroupReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request For Supplementary Flex Group Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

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
     * Where {@link #requestStartSeq()} starts, from the message's start.
     */
    public static final int REQUEST_START_SEQ_OFFSET = 7;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestForSupplementaryFlexGroupReportMessage() {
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
     * The start message No this time, entered as 0 for the Clearing member order and execution report Line and the TMPDC Session.
     *
     * @return the value
     */
    public long requestStartSeq() {
        return Codec.getIntBE(buffer, offset + REQUEST_START_SEQ_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", requestStartSeq=").append(requestStartSeq());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
