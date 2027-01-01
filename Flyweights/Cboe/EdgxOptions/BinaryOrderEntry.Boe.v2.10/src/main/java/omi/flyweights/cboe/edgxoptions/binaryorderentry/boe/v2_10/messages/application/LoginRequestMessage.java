package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.ParamGroupEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.groups.ParamGroupList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the LoginRequestMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Login Response message is sent in response to a Login Request message. On a successful login, the LoginResponseStatus will be set to ‘A’. On a failed login, LoginResponseStatus will be set to a value other than ‘A’, and LoginResponseText will be set to an appropriate failure description.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Request Message";

    /**
     * The least length of the message in bytes, with no Param Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 19;

    /**
     * Where {@link #sessionSubId()} starts, from the message's start.
     */
    public static final int SESSION_SUB_ID_OFFSET = 0;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 4;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 8;

    /**
     * Where {@link #numberOfParamGroups()} starts, from the message's start.
     */
    public static final int NUMBER_OF_PARAM_GROUPS_OFFSET = 18;

    /**
     * Where {@link #paramGroup()} starts, from the message's start.
     */
    public static final int PARAM_GROUP_OFFSET = 19;

    private final TextView sessionSubIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView usernameView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView passwordView = new TextView(10, (byte) '\u0000', false, true);

    private final ParamGroupList paramGroupList = new ParamGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRequestMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Param Group entries as {@link #numberOfParamGroups()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = PARAM_GROUP_OFFSET + (long) numberOfParamGroups() * ParamGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Session Sub ID supplied by Cboe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionSubId() {
        return sessionSubIdView.wrap(buffer, offset + SESSION_SUB_ID_OFFSET);
    }

    /**
     * Session Sub ID supplied by Cboe.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionSubIdRaw() {
        return (Codec.getIntBE(buffer, offset + SESSION_SUB_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Username supplied by Cboe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Username supplied by Cboe.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usernameRaw() {
        return (Codec.getIntBE(buffer, offset + USERNAME_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Password supplied by Cboe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * A number, n (possibly 0), of parameter groups to follow.
     *
     * @return the value
     */
    public short numberOfParamGroups() {
        return (short) (buffer.getByte(offset + NUMBER_OF_PARAM_GROUPS_OFFSET) & 0xFF);
    }

    /**
     * Parameter group header
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfParamGroups()} counts
     */
    public ParamGroupList paramGroup() {
        return paramGroupList.wrap(buffer, offset + PARAM_GROUP_OFFSET, (int) numberOfParamGroups());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionSubId=").append(sessionSubId());
        builder.append(", username=").append(username());
        builder.append(", password=").append(password());
        builder.append(", numberOfParamGroups=").append(numberOfParamGroups());
        builder.append(", paramGroup=[");
        ParamGroupList entries = paramGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
