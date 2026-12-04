package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MessageType;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;

/**
 * Represents the EstablishMessage message from the MarketData protocol.
 *
 * <p>
 * EstablishMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establish Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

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
     * Where {@link #keepAliveInterval()} starts, from the message's start.
     */
    public static final int KEEP_ALIVE_INTERVAL_OFFSET = 29;

    private final TextView sessionIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishMessage() {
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
     * KeepAliveInterval
     *
     * @return the value
     */
    public long keepAliveInterval() {
        return Codec.getIntBE(buffer, offset + KEEP_ALIVE_INTERVAL_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", keepAliveInterval=").append(keepAliveInterval());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
