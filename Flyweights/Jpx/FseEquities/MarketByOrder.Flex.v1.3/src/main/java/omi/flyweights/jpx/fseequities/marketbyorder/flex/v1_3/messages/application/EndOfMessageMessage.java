package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application;

import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Codec;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Flyweight;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Message;

/**
 * Represents the EndOfMessageMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Tcp end of message marker terminating a retransmission or snapshot session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfMessageMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Message Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #multicastGroupNumber()} starts, from the message's start.
     */
    public static final int MULTICAST_GROUP_NUMBER_OFFSET = 0;

    /**
     * Where {@link #numberOfSystemReboots()} starts, from the message's start.
     */
    public static final int NUMBER_OF_SYSTEM_REBOOTS_OFFSET = 1;

    /**
     * Where {@link #nextSequenceNumber()} starts, from the message's start.
     */
    public static final int NEXT_SEQUENCE_NUMBER_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfMessageMessage() {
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
     * Multicast Group Number for the request target
     *
     * @return the value
     */
    public short multicastGroupNumber() {
        return (short) (buffer.getByte(offset + MULTICAST_GROUP_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * For retransmission set to the number of times the system has been rebooted; for snapshot set to 0
     *
     * @return the value
     */
    public short numberOfSystemReboots() {
        return (short) (buffer.getByte(offset + NUMBER_OF_SYSTEM_REBOOTS_OFFSET) & 0xFF);
    }

    /**
     * For retransmission set to 0; for snapshot indicates the next multicast transmission sequence number that should be received after capturing the snapshot
     *
     * @return the value
     */
    public long nextSequenceNumber() {
        return Codec.getIntBE(buffer, offset + NEXT_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("multicastGroupNumber=").append(multicastGroupNumber());
        builder.append(", numberOfSystemReboots=").append(numberOfSystemReboots());
        builder.append(", nextSequenceNumber=").append(nextSequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
