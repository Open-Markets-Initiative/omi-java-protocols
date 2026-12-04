package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Codec;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.TextView;

/**
 * Represents the LoginMessage message from the TradingProtocol protocol.
 *
 * <p>
 * The Login message is sent by the trading Member as the initial message used to establish a trading session. It is also used to re-establish a session after a break.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #protocolVersion()} starts, from the message's start.
     */
    public static final int PROTOCOL_VERSION_OFFSET = 0;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 2;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 18;

    /**
     * Where {@link #inactivityTimeout()} starts, from the message's start.
     */
    public static final int INACTIVITY_TIMEOUT_OFFSET = 34;

    /**
     * Where {@link #atpSeqNo()} starts, from the message's start.
     */
    public static final int ATP_SEQ_NO_OFFSET = 36;

    private final TextView senderIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView passwordView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginMessage() {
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
     * Version of the protocol being used
     *
     * @return the value
     */
    public int protocolVersion() {
        return Codec.getShortLE(buffer, offset + PROTOCOL_VERSION_OFFSET) & 0xFFFF;
    }

    /**
     * Value as agreed with AsiaNext to identify the Member’s ATP session
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderId() {
        return senderIdView.wrap(buffer, offset + SENDER_ID_OFFSET);
    }

    /**
     * Password as agreed with AsiaNext to verify the user
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * It is recommended to use 5 seconds. If there are no messages received for this period of time then AsiaNext will close the session (triggering cancel on disconnect)
     *
     * @return the value
     */
    public int inactivityTimeout() {
        return Codec.getShortLE(buffer, offset + INACTIVITY_TIMEOUT_OFFSET) & 0xFFFF;
    }

    /**
     * The next sequence number that the trading Member is expecting to receive on messages from AsiaNext
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long atpSeqNo() {
        return Codec.getLongLE(buffer, offset + ATP_SEQ_NO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("protocolVersion=").append(protocolVersion());
        builder.append(", senderId=").append(senderId());
        builder.append(", password=").append(password());
        builder.append(", inactivityTimeout=").append(inactivityTimeout());
        builder.append(", atpSeqNo=").append(Long.toUnsignedString(atpSeqNo()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
