package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.RetranViaTcp;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;

/**
 * Represents the RetransmissionRequestMessage message from the Retransmission protocol.
 *
 * <p>
 * "r". Request retransmission of a range of messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #startSequence()} starts, from the message's start.
     */
    public static final int START_SEQUENCE_OFFSET = 0;

    /**
     * Where {@link #numberOfMessages()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MESSAGES_OFFSET = 4;

    /**
     * Where {@link #retranViaTcp()} starts, from the message's start.
     */
    public static final int RETRAN_VIA_TCP_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionRequestMessage() {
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
     * Start sequence number.
     *
     * @return the value
     */
    public long startSequence() {
        return Codec.getIntBE(buffer, offset + START_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of messages requested. -1 to indicate all messages up to date.
     *
     * @return the value
     */
    public long numberOfMessages() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_MESSAGES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * "Y" - sent back on the same TCP channel.
     *
     * @return the value, or null when the protocol declares none for {@link #retranViaTcpRaw()}
     */
    public RetranViaTcp retranViaTcp() {
        return RetranViaTcp.get(retranViaTcpRaw());
    }

    /**
     * "Y" - sent back on the same TCP channel.
     *
     * @return the value as it was sent
     */
    public short retranViaTcpRaw() {
        return (short) (buffer.getByte(offset + RETRAN_VIA_TCP_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("startSequence=").append(startSequence());
        builder.append(", numberOfMessages=").append(numberOfMessages());
        RetranViaTcp retranViaTcp = retranViaTcp();
        if (retranViaTcp == null) {
            builder.append(", retranViaTcp=").append(retranViaTcpRaw());
        }
        else {
            builder.append(", retranViaTcp=").append(retranViaTcp.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
