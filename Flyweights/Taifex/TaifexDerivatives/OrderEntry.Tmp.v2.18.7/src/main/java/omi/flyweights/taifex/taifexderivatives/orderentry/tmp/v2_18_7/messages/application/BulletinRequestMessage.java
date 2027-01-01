package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.BulletinReqId;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.SystemType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.TextView;

/**
 * Represents the BulletinRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Bulletin request, with which the futures commission merchant requests a file from Taifex, one request per session in ten seconds.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulletinRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulletin Request Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 9;

    /**
     * Where {@link #fcmReqId()} starts, from the message's start.
     */
    public static final int FCM_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #bulletinReqId()} starts, from the message's start.
     */
    public static final int BULLETIN_REQ_ID_OFFSET = 4;

    /**
     * Where {@link #systemType()} starts, from the message's start.
     */
    public static final int SYSTEM_TYPE_OFFSET = 8;

    /**
     * Where {@link #dataCharHdrMsgLength()} starts, from the message's start.
     */
    public static final int DATA_CHAR_HDR_MSG_LENGTH_OFFSET = 9;

    private final TextView dataCharHdrMsgLengthView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulletinRequestMessage() {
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
     * Bulletin data, of variable length, defined per file by the definition of the data field in R13.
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
        builder.append("fcmReqId=").append(fcmReqId());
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
