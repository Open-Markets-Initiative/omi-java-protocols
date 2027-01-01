package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplIdStatus;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.RefApplId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.SessionStatus;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.DecodeException;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;

/**
 * Represents the BroadcastErrorNotification message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BroadcastErrorNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Broadcast Error Notification";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applIdStatus()} starts, from the message's start.
     */
    public static final int APPL_ID_STATUS_OFFSET = 10;

    /**
     * Where {@link #refApplSubId()} starts, from the message's start.
     */
    public static final int REF_APPL_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #varTextLen()} starts, from the message's start.
     */
    public static final int VAR_TEXT_LEN_OFFSET = 18;

    /**
     * Where {@link #refApplId()} starts, from the message's start.
     */
    public static final int REF_APPL_ID_OFFSET = 20;

    /**
     * Where {@link #sessionStatus()} starts, from the message's start.
     */
    public static final int SESSION_STATUS_OFFSET = 21;

    /**
     * Where {@link #varText()} starts, from the message's start.
     */
    public static final int VAR_TEXT_OFFSET = 26;

    private final TextView varTextView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BroadcastErrorNotification() {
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
            throw new DecodeException("Broadcast Error Notification states a Var Text of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Appl Id Status
     *
     * @return the value, or null when the protocol declares none for {@link #applIdStatusRaw()}
     */
    public ApplIdStatus applIdStatus() {
        return ApplIdStatus.get(applIdStatusRaw());
    }

    /**
     * Appl Id Status
     *
     * @return the value as it was sent
     */
    public long applIdStatusRaw() {
        return Codec.getIntLE(buffer, offset + APPL_ID_STATUS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ref Appl Sub Id
     *
     * @return the value
     */
    public long refApplSubId() {
        return Codec.getIntLE(buffer, offset + REF_APPL_SUB_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Ref Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #refApplIdRaw()}
     */
    public RefApplId refApplId() {
        return RefApplId.get(refApplIdRaw());
    }

    /**
     * Ref Appl Id
     *
     * @return the value as it was sent
     */
    public short refApplIdRaw() {
        return (short) (buffer.getByte(offset + REF_APPL_ID_OFFSET) & 0xFF);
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
        builder.append("sendingTime=").append(sendingTime());
        ApplIdStatus applIdStatus = applIdStatus();
        if (applIdStatus == null) {
            builder.append(", applIdStatus=").append(applIdStatusRaw());
        }
        else {
            builder.append(", applIdStatus=").append(applIdStatus.name());
        }
        builder.append(", refApplSubId=").append(refApplSubId());
        builder.append(", varTextLen=").append(varTextLen());
        RefApplId refApplId = refApplId();
        if (refApplId == null) {
            builder.append(", refApplId=").append(refApplIdRaw());
        }
        else {
            builder.append(", refApplId=").append(refApplId.name());
        }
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
