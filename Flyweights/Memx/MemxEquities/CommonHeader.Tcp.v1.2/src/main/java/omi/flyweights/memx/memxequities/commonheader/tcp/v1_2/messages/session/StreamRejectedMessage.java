package omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session;

import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.enums.StreamRejectCode;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Flyweight;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Message;

/**
 * Represents the StreamRejectedMessage message from the CommonHeader protocol.
 *
 * <p>
 * Memx Tcp Stream Rejected Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StreamRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stream Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #streamRejectCode()} starts, from the message's start.
     */
    public static final int STREAM_REJECT_CODE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StreamRejectedMessage() {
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
     * The code for the rejection type
     *
     * @return the value, or null when the protocol declares none for {@link #streamRejectCodeRaw()}
     */
    public StreamRejectCode streamRejectCode() {
        return StreamRejectCode.get(streamRejectCodeRaw());
    }

    /**
     * The code for the rejection type
     *
     * @return the value as it was sent
     */
    public char streamRejectCodeRaw() {
        return (char) (buffer.getByte(offset + STREAM_REJECT_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        StreamRejectCode streamRejectCode = streamRejectCode();
        if (streamRejectCode == null) {
            builder.append("streamRejectCode=").append(streamRejectCodeRaw());
        }
        else {
            builder.append("streamRejectCode=").append(streamRejectCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
