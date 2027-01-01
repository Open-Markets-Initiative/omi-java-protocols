package omi.flyweights.nseindia.nsecm.mtbtndal.tbt.v6_5.messages.application;

import omi.flyweights.nseindia.nsecm.mtbtndal.tbt.v6_5.types.Codec;
import omi.flyweights.nseindia.nsecm.mtbtndal.tbt.v6_5.types.Flyweight;
import omi.flyweights.nseindia.nsecm.mtbtndal.tbt.v6_5.types.Message;

/**
 * Represents the HeartbeatMessage message from the MtbtNdal protocol.
 *
 * <p>
 * Sent when there is no data available for a few seconds, on all Streams. The sequence number field in the Stream Header will have the value 0 (zero) for this message.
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
    public int lastSequenceNo() {
        return Codec.getIntLE(buffer, offset + LAST_SEQUENCE_NO_OFFSET);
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
