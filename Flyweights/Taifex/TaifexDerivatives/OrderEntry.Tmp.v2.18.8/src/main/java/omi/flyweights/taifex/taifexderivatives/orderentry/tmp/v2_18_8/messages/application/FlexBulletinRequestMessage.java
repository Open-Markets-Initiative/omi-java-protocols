package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.BulletinReqId;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.MsgTypeExt;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.SystemType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Message;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.TextView;

/**
 * Represents the FlexBulletinRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * FLEX Bulletin request, with which the futures commission merchant requests a FLEX file from Taifex, one request per session in ten seconds.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FlexBulletinRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Flex Bulletin Request Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 15;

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
     * Where {@link #fcmReqId()} starts, from the message's start.
     */
    public static final int FCM_REQ_ID_OFFSET = 6;

    /**
     * Where {@link #bulletinReqId()} starts, from the message's start.
     */
    public static final int BULLETIN_REQ_ID_OFFSET = 10;

    /**
     * Where {@link #systemType()} starts, from the message's start.
     */
    public static final int SYSTEM_TYPE_OFFSET = 14;

    /**
     * Where {@link #dataCharHdrMsgLength()} starts, from the message's start.
     */
    public static final int DATA_CHAR_HDR_MSG_LENGTH_OFFSET = 15;

    private final TextView dataCharHdrMsgLengthView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FlexBulletinRequestMessage() {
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
     * FCM request No, defined by the futures commission merchant and not to be 0.
     *
     * @return the value
     */
    public long fcmReqId() {
        return Codec.getIntBE(buffer, offset + FCM_REQ_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bulletin request No, of which only the file request, value 0, is currently allowed.
     *
     * @return the value, or null when the protocol declares none for {@link #bulletinReqIdRaw()}
     */
    public BulletinReqId bulletinReqId() {
        return BulletinReqId.get(bulletinReqIdRaw());
    }

    /**
     * Bulletin request No, of which only the file request, value 0, is currently allowed.
     *
     * @return the value as it was sent
     */
    public long bulletinReqIdRaw() {
        return Codec.getIntBE(buffer, offset + BULLETIN_REQ_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Bulletin data, of variable length, defined per file by the definition of the data field in RX13.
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
        builder.append(", fcmReqId=").append(fcmReqId());
        BulletinReqId bulletinReqId = bulletinReqId();
        if (bulletinReqId == null) {
            builder.append(", bulletinReqId=").append(bulletinReqIdRaw());
        }
        else {
            builder.append(", bulletinReqId=").append(bulletinReqId.name());
        }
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
