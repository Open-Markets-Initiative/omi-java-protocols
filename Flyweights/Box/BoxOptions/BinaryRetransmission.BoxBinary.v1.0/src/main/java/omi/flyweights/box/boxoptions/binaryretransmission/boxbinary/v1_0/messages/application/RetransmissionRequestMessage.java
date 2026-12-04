package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.LineName;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

/**
 * Represents the RetransmissionRequestMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * This message is used by Data Recipient to request retransmission of messages by Retransmission Request Types.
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
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #lineName()} starts, from the message's start.
     */
    public static final int LINE_NAME_OFFSET = 0;

    /**
     * Where {@link #startMessageSequenceNumber()} starts, from the message's start.
     */
    public static final int START_MESSAGE_SEQUENCE_NUMBER_OFFSET = 8;

    /**
     * Where {@link #endMessageSequenceNumber()} starts, from the message's start.
     */
    public static final int END_MESSAGE_SEQUENCE_NUMBER_OFFSET = 16;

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
     * Specific line name for which market data retransmission is being requested
     *
     * @return the value, or null when the protocol declares none for {@link #lineNameRaw()}
     */
    public LineName lineName() {
        return LineName.get(lineNameRaw());
    }

    /**
     * Specific line name for which market data retransmission is being requested
     *
     * @return the value as it was sent
     */
    public char lineNameRaw() {
        return (char) (buffer.getByte(offset + LINE_NAME_OFFSET) & 0xFF);
    }

    /**
     * Starting Message Sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long startMessageSequenceNumber() {
        return Codec.getLongLE(buffer, offset + START_MESSAGE_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Ending Message Sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long endMessageSequenceNumber() {
        return Codec.getLongLE(buffer, offset + END_MESSAGE_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LineName lineName = lineName();
        if (lineName == null) {
            builder.append("lineName=").append(lineNameRaw());
        }
        else {
            builder.append("lineName=").append(lineName.name());
        }
        builder.append(", startMessageSequenceNumber=").append(Long.toUnsignedString(startMessageSequenceNumber()));
        builder.append(", endMessageSequenceNumber=").append(Long.toUnsignedString(endMessageSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
