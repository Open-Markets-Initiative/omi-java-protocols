package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.LastFragment;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.SessionRejectReason;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.SessionStatus;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.DecodeException;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;

/**
 * Represents the Reject message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Reject extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reject";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #requestOut()} starts, from the message's start.
     */
    public static final int REQUEST_OUT_OFFSET = 10;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 18;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 26;

    /**
     * Where {@link #responseIn()} starts, from the message's start.
     */
    public static final int RESPONSE_IN_OFFSET = 34;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 42;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 50;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 54;

    /**
     * Where {@link #sessionRejectReason()} starts, from the message's start.
     */
    public static final int SESSION_REJECT_REASON_OFFSET = 58;

    /**
     * Where {@link #varTextLen()} starts, from the message's start.
     */
    public static final int VAR_TEXT_LEN_OFFSET = 62;

    /**
     * Where {@link #sessionStatus()} starts, from the message's start.
     */
    public static final int SESSION_STATUS_OFFSET = 64;

    /**
     * Where {@link #varText()} starts, from the message's start.
     */
    public static final int VAR_TEXT_OFFSET = 66;

    private final TextView varTextView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Reject() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #varText()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when {@link #varTextLen()} states a width no payload has
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        long stated = varTextLen();
        if (stated < 0 || stated + 0 < 0) {
            throw new DecodeException("Reject states a Var Text of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Request Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestOut() {
        return Codec.getLongLE(buffer, offset + REQUEST_OUT_OFFSET);
    }

    /**
     * Trd Reg Ts Time In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeIn() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_IN_OFFSET);
    }

    /**
     * Trd Reg Ts Time Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeOut() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_OUT_OFFSET);
    }

    /**
     * Response In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long responseIn() {
        return Codec.getLongLE(buffer, offset + RESPONSE_IN_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Session Reject Reason
     *
     * @return the value, or null when the protocol declares none for {@link #sessionRejectReasonRaw()}
     */
    public SessionRejectReason sessionRejectReason() {
        return SessionRejectReason.get(sessionRejectReasonRaw());
    }

    /**
     * Session Reject Reason
     *
     * @return the value as it was sent
     */
    public long sessionRejectReasonRaw() {
        return Codec.getIntLE(buffer, offset + SESSION_REJECT_REASON_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Var Text Len
     *
     * @return the value
     */
    public int varTextLen() {
        return Codec.getShortLE(buffer, offset + VAR_TEXT_LEN_OFFSET) & 0xFFFF;
    }

    /**
     * Session Status
     *
     * @return the value, or null when the protocol declares none for {@link #sessionStatusRaw()}
     */
    public SessionStatus sessionStatus() {
        return SessionStatus.get(sessionStatusRaw());
    }

    /**
     * Session Status
     *
     * @return the value as it was sent
     */
    public short sessionStatusRaw() {
        return (short) (buffer.getByte(offset + SESSION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Var Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView varText() {
        return varTextView.wrap(buffer, offset + VAR_TEXT_OFFSET, byteLength() - VAR_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", requestOut=").append(requestOut());
        builder.append(", trdRegTsTimeIn=").append(trdRegTsTimeIn());
        builder.append(", trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", responseIn=").append(responseIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        SessionRejectReason sessionRejectReason = sessionRejectReason();
        if (sessionRejectReason == null) {
            builder.append(", sessionRejectReason=").append(sessionRejectReasonRaw());
        }
        else {
            builder.append(", sessionRejectReason=").append(sessionRejectReason.name());
        }
        builder.append(", varTextLen=").append(varTextLen());
        SessionStatus sessionStatus = sessionStatus();
        if (sessionStatus == null) {
            builder.append(", sessionStatus=").append(sessionStatusRaw());
        }
        else {
            builder.append(", sessionStatus=").append(sessionStatus.name());
        }
        builder.append(", varText=").append(varText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
