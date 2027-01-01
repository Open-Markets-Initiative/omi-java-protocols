package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.glimpse.v2_1.messages.session;

import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.glimpse.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.glimpse.v2_1.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the UnsequencedDataPacket message from the SpreadDepthOfMarket protocol.
 *
 * <p>
 * The Unsequenced Data Packets act as an envelope to carry the actual data messages that are transferred from the client to the server
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnsequencedDataPacket extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Unsequenced Data Packet";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 1;

    /**
     * Where {@link #unsequencedMessageType()} starts, from the message's start.
     */
    public static final int UNSEQUENCED_MESSAGE_TYPE_OFFSET = 0;

    /**
     * Where {@link #unsequencedMessage()} starts, from the message's start.
     */
    public static final int UNSEQUENCED_MESSAGE_OFFSET = 1;

    private final UnsafeBuffer unsequencedMessageView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnsequencedDataPacket() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #unsequencedMessage()}.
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
     * Value identifying unsequenced message type
     *
     * @return the character
     */
    public char unsequencedMessageType() {
        return (char) (buffer.getByte(offset + UNSEQUENCED_MESSAGE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The unsequenced (client to server) message carried by the packet, opaque bytes unless an application source dispatches it
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer unsequencedMessage() {
        unsequencedMessageView.wrap(buffer, offset + UNSEQUENCED_MESSAGE_OFFSET, byteLength() - UNSEQUENCED_MESSAGE_OFFSET);
        return unsequencedMessageView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("unsequencedMessageType=").append(unsequencedMessageType());
        builder.append(", unsequencedMessage=").append('[').append(unsequencedMessage().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
