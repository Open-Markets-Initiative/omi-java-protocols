package omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.messages.application;

import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Codec;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Flyweight;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Message;

/**
 * Represents the TickDataRecoveryRequestMessage message from the Recovery protocol.
 *
 * <p>
 * Sent to the Recovery Server on Tcp whenever tick data is missed, with no header; when only one tick is missed Start and End Sequence Number are the same.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TickDataRecoveryRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tick Data Recovery Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #streamId()} starts, from the message's start.
     */
    public static final int STREAM_ID_OFFSET = 0;

    /**
     * Where {@link #startSequenceNumber()} starts, from the message's start.
     */
    public static final int START_SEQUENCE_NUMBER_OFFSET = 2;

    /**
     * Where {@link #endSequenceNumber()} starts, from the message's start.
     */
    public static final int END_SEQUENCE_NUMBER_OFFSET = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TickDataRecoveryRequestMessage() {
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
     * Unique Stream Reference
     *
     * @return the value
     */
    public short streamId() {
        return Codec.getShortLE(buffer, offset + STREAM_ID_OFFSET);
    }

    /**
     * Requested Message Sequence Number
     *
     * @return the value
     */
    public int startSequenceNumber() {
        return Codec.getIntLE(buffer, offset + START_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Requested Message Sequence Number
     *
     * @return the value
     */
    public int endSequenceNumber() {
        return Codec.getIntLE(buffer, offset + END_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("streamId=").append(streamId());
        builder.append(", startSequenceNumber=").append(startSequenceNumber());
        builder.append(", endSequenceNumber=").append(endSequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
