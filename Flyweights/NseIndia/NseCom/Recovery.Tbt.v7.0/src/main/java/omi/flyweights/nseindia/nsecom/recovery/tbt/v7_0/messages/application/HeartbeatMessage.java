package omi.flyweights.nseindia.nsecom.recovery.tbt.v7_0.messages.application;

import omi.flyweights.nseindia.nsecom.recovery.tbt.v7_0.types.Codec;
import omi.flyweights.nseindia.nsecom.recovery.tbt.v7_0.types.Flyweight;
import omi.flyweights.nseindia.nsecom.recovery.tbt.v7_0.types.Message;

/**
 * Represents the HeartbeatMessage message from the Recovery protocol.
 *
 * <p>
 * Heartbeat message will be sent when there is no data available for a few seconds. Only applicable for UDP TBT multicast channels.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class HeartbeatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Heartbeat Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #lastSequenceNo()} starts, from the message's start.
     */
    public static final int LAST_SEQUENCE_NO_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public HeartbeatMessage() {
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
     * Last sent data sequence no. of the Stream
     *
     * @return the value
     */
    public long lastSequenceNo() {
        return Codec.getIntLE(buffer, offset + LAST_SEQUENCE_NO_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastSequenceNo=").append(lastSequenceNo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
