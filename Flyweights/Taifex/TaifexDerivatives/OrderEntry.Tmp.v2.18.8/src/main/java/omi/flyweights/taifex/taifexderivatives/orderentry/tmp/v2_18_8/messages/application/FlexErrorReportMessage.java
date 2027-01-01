package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.ExecType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.MsgTypeExt;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.PartId;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.Side;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.WideStatusCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Message;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.TextView;

/**
 * Represents the FlexErrorReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * FLEX Error Report, with which Taifex rejects a FLEX order, quote or inquiry.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FlexErrorReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Flex Error Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 47;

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
     * Where {@link #oriMessageType()} starts, from the message's start.
     */
    public static final int ORI_MESSAGE_TYPE_OFFSET = 7;

    /**
     * Where {@link #wideStatusCode()} starts, from the message's start.
     */
    public static final int WIDE_STATUS_CODE_OFFSET = 8;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 10;

    /**
     * Where {@link #fcmId()} starts, from the message's start.
     */
    public static final int FCM_ID_OFFSET = 11;

    /**
     * Where {@link #orderNo()} starts, from the message's start.
     */
    public static final int ORDER_NO_OFFSET = 13;

    /**
     * Where {@link #ordId()} starts, from the message's start.
     */
    public static final int ORD_ID_OFFSET = 18;

    /**
     * Where {@link #userDefine()} starts, from the message's start.
     */
    public static final int USER_DEFINE_OFFSET = 22;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 30;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 34;

    private final TextView orderNoView = new TextView(5, (byte) ' ', false, true);

    private final TextView userDefineView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FlexErrorReportMessage() {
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
     * Original message code, the code of the message this error reports on.
     *
     * @return the value
     */
    public short oriMessageType() {
        return (short) (buffer.getByte(offset + ORI_MESSAGE_TYPE_OFFSET) & 0xFF);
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
     * Execution type.
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Execution type.
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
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
     * Order No, whose five characters may all be alphanumeric.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderNo() {
        return orderNoView.wrap(buffer, offset + ORDER_NO_OFFSET);
    }

    /**
     * Order No, whose five characters may all be alphanumeric.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderNoRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ORDER_NO_OFFSET);
    }

    /**
     * Order serial No, a number of at most seven digits.
     *
     * @return the value
     */
    public long ordId() {
        return Codec.getIntBE(buffer, offset + ORD_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * FCM defined variable, which the trading system updates in the order status when it adds, cancels or changes an order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userDefine() {
        return userDefineView.wrap(buffer, offset + USER_DEFINE_OFFSET);
    }

    /**
     * FCM defined variable, which the trading system updates in the order status when it adds, cancels or changes an order.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long userDefineRaw() {
        return Codec.getLongBE(buffer, offset + USER_DEFINE_OFFSET);
    }

    /**
     * Report sequence No.
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntBE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy/sell code.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Buy/sell code.
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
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
        builder.append(", oriMessageType=").append(oriMessageType());
        WideStatusCode wideStatusCode = wideStatusCode();
        if (wideStatusCode == null) {
            builder.append(", wideStatusCode=").append(wideStatusCodeRaw());
        }
        else {
            builder.append(", wideStatusCode=").append(wideStatusCode.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        builder.append(", fcmId=").append(fcmId());
        builder.append(", orderNo=").append(orderNo());
        builder.append(", ordId=").append(ordId());
        builder.append(", userDefine=").append(userDefine());
        builder.append(", rptSeq=").append(rptSeq());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
