package omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.UserStatus;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.DecodeException;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.TextView;

/**
 * Represents the ForcedUserLogoutNotification message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ForcedUserLogoutNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Forced User Logout Notification";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 17;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 10;

    /**
     * Where {@link #varTextLen()} starts, from the message's start.
     */
    public static final int VAR_TEXT_LEN_OFFSET = 14;

    /**
     * Where {@link #userStatus()} starts, from the message's start.
     */
    public static final int USER_STATUS_OFFSET = 16;

    /**
     * Where {@link #varText()} starts, from the message's start.
     */
    public static final int VAR_TEXT_OFFSET = 17;

    private final TextView varTextView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ForcedUserLogoutNotification() {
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
            throw new DecodeException("Forced User Logout Notification states a Var Text of " + stated + " bytes");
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
     * Username
     *
     * @return the value
     */
    public long username() {
        return Codec.getIntLE(buffer, offset + USERNAME_OFFSET) & 0xFFFFFFFFL;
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
     * User Status
     *
     * @return the value, or null when the protocol declares none for {@link #userStatusRaw()}
     */
    public UserStatus userStatus() {
        return UserStatus.get(userStatusRaw());
    }

    /**
     * User Status
     *
     * @return the value as it was sent
     */
    public short userStatusRaw() {
        return (short) (buffer.getByte(offset + USER_STATUS_OFFSET) & 0xFF);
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
        builder.append(", username=").append(username());
        builder.append(", varTextLen=").append(varTextLen());
        UserStatus userStatus = userStatus();
        if (userStatus == null) {
            builder.append(", userStatus=").append(userStatusRaw());
        }
        else {
            builder.append(", userStatus=").append(userStatus.name());
        }
        builder.append(", varText=").append(varText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
