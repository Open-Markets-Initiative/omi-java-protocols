package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.ExecType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.Side;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Message;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.TextView;

/**
 * Represents the ErrorReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * Error report, with which Taifex rejects an order, quote or inquiry the futures commission merchant sent.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ErrorReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Error Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 0;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 1;

    /**
     * Where {@link #fcmId()} starts, from the message's start.
     */
    public static final int FCM_ID_OFFSET = 2;

    /**
     * Where {@link #orderNo()} starts, from the message's start.
     */
    public static final int ORDER_NO_OFFSET = 4;

    /**
     * Where {@link #ordId()} starts, from the message's start.
     */
    public static final int ORD_ID_OFFSET = 9;

    /**
     * Where {@link #userDefine()} starts, from the message's start.
     */
    public static final int USER_DEFINE_OFFSET = 13;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 21;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 25;

    private final TextView orderNoView = new TextView(5, (byte) ' ', false, true);

    private final TextView userDefineView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ErrorReportMessage() {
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
        StatusCode statusCode = statusCode();
        if (statusCode == null) {
            builder.append("statusCode=").append(statusCodeRaw());
        }
        else {
            builder.append("statusCode=").append(statusCode.name());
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
