package omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application;

import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.SessionRejectReason;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Codec;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Flyweight;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Message;

/**
 * Represents the SessionRejectMessage message from the OrderEntry protocol.
 *
 * <p>
 * SessionRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SessionRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Session Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #refTagId()} starts, from the message's start.
     */
    public static final int REF_TAG_ID_OFFSET = 16;

    /**
     * Where {@link #sessionRejectReason()} starts, from the message's start.
     */
    public static final int SESSION_REJECT_REASON_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SessionRejectMessage() {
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
     * SendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * ClOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * RefTagID
     *
     * @return the value
     */
    public long refTagId() {
        return Codec.getIntLE(buffer, offset + REF_TAG_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * SessionRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #sessionRejectReasonRaw()}
     */
    public SessionRejectReason sessionRejectReason() {
        return SessionRejectReason.get(sessionRejectReasonRaw());
    }

    /**
     * SessionRejectReason
     *
     * @return the value as it was sent
     */
    public short sessionRejectReasonRaw() {
        return (short) (buffer.getByte(offset + SESSION_REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", refTagId=").append(refTagId());
        SessionRejectReason sessionRejectReason = sessionRejectReason();
        if (sessionRejectReason == null) {
            builder.append(", sessionRejectReason=").append(sessionRejectReasonRaw());
        }
        else {
            builder.append(", sessionRejectReason=").append(sessionRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
