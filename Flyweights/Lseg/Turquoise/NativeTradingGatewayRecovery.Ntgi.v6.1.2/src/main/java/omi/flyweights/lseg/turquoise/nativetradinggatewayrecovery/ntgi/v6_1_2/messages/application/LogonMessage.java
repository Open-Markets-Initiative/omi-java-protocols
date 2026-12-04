package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Message;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.TextView;

/**
 * Represents the LogonMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Allows the Participant and server to establish a session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * Where {@link #compId()} starts, from the message's start.
     */
    public static final int COMP_ID_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 25;

    /**
     * Where {@link #newPassword()} starts, from the message's start.
     */
    public static final int NEW_PASSWORD_OFFSET = 50;

    /**
     * Where {@link #messageVersion()} starts, from the message's start.
     */
    public static final int MESSAGE_VERSION_OFFSET = 75;

    private final TextView compIdView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView passwordView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView newPasswordView = new TextView(25, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonMessage() {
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
     * Participant name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView compId() {
        return compIdView.wrap(buffer, offset + COMP_ID_OFFSET);
    }

    /**
     * Password.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * New Password.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newPassword() {
        return newPasswordView.wrap(buffer, offset + NEW_PASSWORD_OFFSET);
    }

    /**
     * Message Version that will be used in this session. Always set to one (1).
     *
     * @return the value
     */
    public byte messageVersion() {
        return buffer.getByte(offset + MESSAGE_VERSION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("compId=").append(compId());
        builder.append(", password=").append(password());
        builder.append(", newPassword=").append(newPassword());
        builder.append(", messageVersion=").append(messageVersion());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
