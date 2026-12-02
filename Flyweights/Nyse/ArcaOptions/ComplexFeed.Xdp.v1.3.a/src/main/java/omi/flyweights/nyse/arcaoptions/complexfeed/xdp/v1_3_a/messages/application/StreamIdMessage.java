package omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.Message;

/**
 * Represents the StreamIdMessage message from the ComplexFeed protocol.
 *
 * <p>
 * In all multicast channels, a Stream ID Message is sent immediately after each packet header to uniquely identify the source or Stream ID of the data in the packet.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StreamIdMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stream Id Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #streamId()} starts, from the message's start.
     */
    public static final int STREAM_ID_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StreamIdMessage() {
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
     * Identifies Stream on which this symbol will be updated
     *
     * @return the value
     */
    public int streamId() {
        return Codec.getShortLE(buffer, offset + STREAM_ID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("streamId=").append(streamId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
