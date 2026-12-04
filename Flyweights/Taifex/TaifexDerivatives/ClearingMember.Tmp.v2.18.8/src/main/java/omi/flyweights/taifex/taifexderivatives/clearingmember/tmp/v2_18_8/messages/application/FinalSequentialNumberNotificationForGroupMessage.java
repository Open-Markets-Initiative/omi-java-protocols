package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.messages.application;

import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums.MsgTypeExt;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums.PartId;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums.WideStatusCode;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.types.Codec;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.types.Message;

/**
 * Represents the FinalSequentialNumberNotificationForGroupMessage message from the ClearingMember protocol.
 *
 * <p>
 * Final Sequential Number Notification Message for Group, transmitting the group's last report sequence number to the futures commission merchant.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FinalSequentialNumberNotificationForGroupMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Final Sequential Number Notification For Group Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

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
     * Where {@link #endOutBoundNum()} starts, from the message's start.
     */
    public static final int END_OUT_BOUND_NUM_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FinalSequentialNumberNotificationForGroupMessage() {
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
     * The last end message No, the number of the last valid response message Taifex sent the futures commission merchant.
     *
     * @return the value
     */
    public long endOutBoundNum() {
        return Codec.getIntBE(buffer, offset + END_OUT_BOUND_NUM_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", endOutBoundNum=").append(endOutBoundNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
