package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.SystemType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.TextView;

/**
 * Represents the BulletinReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * Bulletin news and file ready notice, which Taifex sends to report a bulletin or to notify the futures commission merchant that a file is ready.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulletinReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulletin Report Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 0;

    /**
     * Where {@link #fcmReqId()} starts, from the message's start.
     */
    public static final int FCM_REQ_ID_OFFSET = 1;

    /**
     * Where {@link #bulletinSeq()} starts, from the message's start.
     */
    public static final int BULLETIN_SEQ_OFFSET = 5;

    /**
     * Where {@link #msgTimeEpochS()} starts, from the message's start.
     */
    public static final int MSG_TIME_EPOCH_S_OFFSET = 9;

    /**
     * Where {@link #ms()} starts, from the message's start.
     */
    public static final int MS_OFFSET = 13;

    /**
     * Where {@link #systemType()} starts, from the message's start.
     */
    public static final int SYSTEM_TYPE_OFFSET = 15;

    /**
     * Where {@link #dataCharHdrMsgLength()} starts, from the message's start.
     */
    public static final int DATA_CHAR_HDR_MSG_LENGTH_OFFSET = 16;

    private final TextView dataCharHdrMsgLengthView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulletinReportMessage() {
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
    public int msgTimeEpochS() {
        return Codec.getIntBE(buffer, offset + MSG_TIME_EPOCH_S_OFFSET);
    }

    /**
     * One thousandth of a second.
     *
     * @return the value
     */
    public int ms() {
        return Codec.getShortBE(buffer, offset + MS_OFFSET) & 0xFFFF;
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
     * Bulletin information, of variable length, which carries the original R13 data content where the R13 message has errors.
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
        StatusCode statusCode = statusCode();
        if (statusCode == null) {
            builder.append("statusCode=").append(statusCodeRaw());
        }
        else {
            builder.append("statusCode=").append(statusCode.name());
        }
        builder.append(", fcmReqId=").append(fcmReqId());
        builder.append(", bulletinSeq=").append(bulletinSeq());
        builder.append(", msgTimeEpochS=").append(msgTimeEpochS());
        builder.append(", ms=").append(ms());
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
