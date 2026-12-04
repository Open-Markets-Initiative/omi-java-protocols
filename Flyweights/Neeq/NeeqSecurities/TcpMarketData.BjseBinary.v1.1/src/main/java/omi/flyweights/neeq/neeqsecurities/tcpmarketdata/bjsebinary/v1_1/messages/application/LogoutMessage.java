package omi.flyweights.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application;

import omi.flyweights.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.enums.SessionStatus;
import omi.flyweights.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.types.Codec;
import omi.flyweights.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.types.Message;
import omi.flyweights.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.types.TextView;

/**
 * Represents the LogoutMessage message from the TcpMarketData protocol.
 *
 * <p>
 * Sent by the gateway to refuse a logon request it does not accept; the Vendor Supplied System may also send it to end the connection, so both sides transmit this message type.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogoutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 204;

    /**
     * Where {@link #sessionStatus()} starts, from the message's start.
     */
    public static final int SESSION_STATUS_OFFSET = 0;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 4;

    private final TextView textView = new TextView(200, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogoutMessage() {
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
     * Session status at logout
     *
     * @return the value, or null when the protocol declares none for {@link #sessionStatusRaw()}
     */
    public SessionStatus sessionStatus() {
        return SessionStatus.get(sessionStatusRaw());
    }

    /**
     * Session status at logout
     *
     * @return the value as it was sent
     */
    public int sessionStatusRaw() {
        return Codec.getIntBE(buffer, offset + SESSION_STATUS_OFFSET);
    }

    /**
     * Further explanation of the logout reason, up to 200 bytes that may include Chinese characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SessionStatus sessionStatus = sessionStatus();
        if (sessionStatus == null) {
            builder.append("sessionStatus=").append(sessionStatusRaw());
        }
        else {
            builder.append("sessionStatus=").append(sessionStatus.name());
        }
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
