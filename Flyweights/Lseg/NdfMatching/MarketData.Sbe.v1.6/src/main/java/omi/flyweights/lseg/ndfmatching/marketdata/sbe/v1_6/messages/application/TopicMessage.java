package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.Flow;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MessageType;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;

/**
 * Represents the TopicMessage message from the MarketData protocol.
 *
 * <p>
 * TopicMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopicMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Topic Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #messageType()} starts, from the message's start.
     */
    public static final int MESSAGE_TYPE_OFFSET = 0;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 1;

    /**
     * Where {@link #flow()} starts, from the message's start.
     */
    public static final int FLOW_OFFSET = 21;

    /**
     * Where {@link #mdPartitionId()} starts, from the message's start.
     */
    public static final int MD_PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #mdInstanceId()} starts, from the message's start.
     */
    public static final int MD_INSTANCE_ID_OFFSET = 23;

    private final TextView sessionIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopicMessage() {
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
     * MDPartitionID
     *
     * @return the value
     */
    public short mdPartitionId() {
        return (short) (buffer.getByte(offset + MD_PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * MDInstanceID
     *
     * @return the value
     */
    public short mdInstanceId() {
        return (short) (buffer.getByte(offset + MD_INSTANCE_ID_OFFSET) & 0xFF);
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
        Flow flow = flow();
        if (flow == null) {
            builder.append(", flow=").append(flowRaw());
        }
        else {
            builder.append(", flow=").append(flow.name());
        }
        builder.append(", mdPartitionId=").append(mdPartitionId());
        builder.append(", mdInstanceId=").append(mdInstanceId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
