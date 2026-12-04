package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.Flow;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MessageType;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;

/**
 * Represents the NegotiateMessage message from the MarketData protocol.
 *
 * <p>
 * NegotiateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NegotiateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Negotiate Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #messageType()} starts, from the message's start.
     */
    public static final int MESSAGE_TYPE_OFFSET = 0;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 1;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 21;

    /**
     * Where {@link #flow()} starts, from the message's start.
     */
    public static final int FLOW_OFFSET = 29;

    /**
     * Where {@link #userName()} starts, from the message's start.
     */
    public static final int USER_NAME_OFFSET = 30;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 41;

    /**
     * Where {@link #newPassword()} starts, from the message's start.
     */
    public static final int NEW_PASSWORD_OFFSET = 56;

    private final TextView sessionIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView userNameView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView passwordView = new TextView(15, (byte) '\u0000', false, true);

    private final TextView newPasswordView = new TextView(15, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NegotiateMessage() {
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
     * MessageType
     *
     * @return the value, or null when the protocol declares none for {@link #messageTypeRaw()}
     */
    public MessageType messageType() {
        return MessageType.get(messageTypeRaw());
    }

    /**
     * MessageType
     *
     * @return the value as it was sent
     */
    public char messageTypeRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * SessionID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Flow
     *
     * @return the value, or null when the protocol declares none for {@link #flowRaw()}
     */
    public Flow flow() {
        return Flow.get(flowRaw());
    }

    /**
     * Flow
     *
     * @return the value as it was sent
     */
    public char flowRaw() {
        return (char) (buffer.getByte(offset + FLOW_OFFSET) & 0xFF);
    }

    /**
     * UserName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userName() {
        return userNameView.wrap(buffer, offset + USER_NAME_OFFSET);
    }

    /**
     * Password
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * NewPassword
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newPassword() {
        return newPasswordView.wrap(buffer, offset + NEW_PASSWORD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MessageType messageType = messageType();
        if (messageType == null) {
            builder.append("messageType=").append(messageTypeRaw());
        }
        else {
            builder.append("messageType=").append(messageType.name());
        }
        builder.append(", sessionId=").append(sessionId());
        builder.append(", timestamp=").append(timestamp());
        Flow flow = flow();
        if (flow == null) {
            builder.append(", flow=").append(flowRaw());
        }
        else {
            builder.append(", flow=").append(flow.name());
        }
        builder.append(", userName=").append(userName());
        builder.append(", password=").append(password());
        builder.append(", newPassword=").append(newPassword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
