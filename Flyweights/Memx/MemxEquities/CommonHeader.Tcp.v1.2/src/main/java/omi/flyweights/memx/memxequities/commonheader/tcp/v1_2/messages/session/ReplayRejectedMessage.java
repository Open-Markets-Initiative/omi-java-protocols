package omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session;

import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.enums.ReplayRejectCode;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Flyweight;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Message;

/**
 * Represents the ReplayRejectedMessage message from the CommonHeader protocol.
 *
 * <p>
 * Memx Tcp Replay Rejected Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #replayRejectCode()} starts, from the message's start.
     */
    public static final int REPLAY_REJECT_CODE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayRejectedMessage() {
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
     * @return the value, or null when the protocol declares none for {@link #replayRejectCodeRaw()}
     */
    public ReplayRejectCode replayRejectCode() {
        return ReplayRejectCode.get(replayRejectCodeRaw());
    }

    /**
     * The code for the rejection type
     *
     * @return the value as it was sent
     */
    public char replayRejectCodeRaw() {
        return (char) (buffer.getByte(offset + REPLAY_REJECT_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ReplayRejectCode replayRejectCode = replayRejectCode();
        if (replayRejectCode == null) {
            builder.append("replayRejectCode=").append(replayRejectCodeRaw());
        }
        else {
            builder.append("replayRejectCode=").append(replayRejectCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
