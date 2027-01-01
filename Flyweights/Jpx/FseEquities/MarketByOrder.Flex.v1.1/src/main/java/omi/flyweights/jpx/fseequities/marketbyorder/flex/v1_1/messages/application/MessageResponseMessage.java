package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_1.messages.application;

import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_1.types.Flyweight;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_1.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the MessageResponseMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Tcp message response carrying tag data including their packet headers in response to a retransmission or snapshot request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MessageResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Message Response Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 0;

    /**
     * Where {@link #data()} starts, from the message's start.
     */
    public static final int DATA_OFFSET = 0;

    private final UnsafeBuffer dataView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MessageResponseMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #data()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        long given = (long) end - offset;
        return (int) (given < length ? length : given);
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Variable length payload of FLEX tags including their packet headers
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer data() {
        dataView.wrap(buffer, offset + DATA_OFFSET, byteLength() - DATA_OFFSET);
        return dataView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("data=").append('[').append(data().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
