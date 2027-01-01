package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Message;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.TextView;

/**
 * Represents the SystemNotificationMessage message from the OrderEntry protocol.
 *
 * <p>
 * System notification, which Taifex sends on its own initiative and for which the futures commission merchant need not apply.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Notification Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 1;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 0;

    /**
     * Where {@link #dataCharHdrMsgLength()} starts, from the message's start.
     */
    public static final int DATA_CHAR_HDR_MSG_LENGTH_OFFSET = 1;

    private final TextView dataCharHdrMsgLengthView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemNotificationMessage() {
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
     * Data, of variable length, defined per FUNCTION-TYPE and FUNCTION-CODE.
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
        builder.append(", dataCharHdrMsgLength=").append(dataCharHdrMsgLength());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
