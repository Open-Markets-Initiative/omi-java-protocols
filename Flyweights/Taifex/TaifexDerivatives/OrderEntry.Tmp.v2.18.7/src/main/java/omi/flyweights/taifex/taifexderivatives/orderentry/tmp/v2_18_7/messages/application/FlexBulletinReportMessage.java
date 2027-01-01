package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.MsgTypeExt;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.SystemType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.WideStatusCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.TextView;

/**
 * Represents the FlexBulletinReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * FLEX bulletin news and file ready notice, which Taifex sends to report a FLEX bulletin or to notify the futures commission merchant that a FLEX file is ready.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FlexBulletinReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Flex Bulletin Report Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 25;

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
     * Where {@link #fcmReqId()} starts, from the message's start.
     */
    public static final int FCM_REQ_ID_OFFSET = 8;

    /**
     * Where {@link #bulletinSeq()} starts, from the message's start.
     */
    public static final int BULLETIN_SEQ_OFFSET = 12;

    /**
     * Where {@link #msgTimeXEpochS()} starts, from the message's start.
     */
    public static final int MSG_TIME_X_EPOCH_S_OFFSET = 16;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 20;

    /**
     * Where {@link #systemType()} starts, from the message's start.
     */
    public static final int SYSTEM_TYPE_OFFSET = 24;

    /**
     * Where {@link #dataCharHdrMsgLength()} starts, from the message's start.
     */
    public static final int DATA_CHAR_HDR_MSG_LENGTH_OFFSET = 25;

    private final TextView dataCharHdrMsgLengthView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FlexBulletinReportMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #dataCharHdrMsgLength()}.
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
     * FCM request No, defined by the futures commission merchant and not to be 0.
     *
     * @return the value
     */
    public long fcmReqId() {
        return Codec.getIntBE(buffer, offset + FCM_REQ_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bulletin No, which is 0 for a file ready notice and other than 0 for a bulletin message.
     *
     * @return the value
     */
    public long bulletinSeq() {
        return Codec.getIntBE(buffer, offset + BULLETIN_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Seconds since the epoch, the number of seconds from 1970/01/01 0:0 UTC.
     *
     * @return the value
     */
    public long msgTimeXEpochS() {
        return Codec.getIntBE(buffer, offset + MSG_TIME_X_EPOCH_S_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * One billionth of a second.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntBE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System type, naming the market and the trading session.
     *
     * @return the value, or null when the protocol declares none for {@link #systemTypeRaw()}
     */
    public SystemType systemType() {
        return SystemType.get(systemTypeRaw());
    }

    /**
     * System type, naming the market and the trading session.
     *
     * @return the value as it was sent
     */
    public short systemTypeRaw() {
        return (short) (buffer.getByte(offset + SYSTEM_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Bulletin information, of variable length, which carries the original RX13 data content where the RX13 message has errors.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView dataCharHdrMsgLength() {
        return dataCharHdrMsgLengthView.wrap(buffer, offset + DATA_CHAR_HDR_MSG_LENGTH_OFFSET, byteLength() - DATA_CHAR_HDR_MSG_LENGTH_OFFSET);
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
        builder.append(", fcmReqId=").append(fcmReqId());
        builder.append(", bulletinSeq=").append(bulletinSeq());
        builder.append(", msgTimeXEpochS=").append(msgTimeXEpochS());
        builder.append(", nanosecond=").append(nanosecond());
        SystemType systemType = systemType();
        if (systemType == null) {
            builder.append(", systemType=").append(systemTypeRaw());
        }
        else {
            builder.append(", systemType=").append(systemType.name());
        }
        builder.append(", dataCharHdrMsgLength=").append(dataCharHdrMsgLength());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
