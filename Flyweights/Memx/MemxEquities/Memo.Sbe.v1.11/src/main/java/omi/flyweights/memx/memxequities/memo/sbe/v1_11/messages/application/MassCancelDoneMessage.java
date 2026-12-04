package omi.flyweights.memx.memxequities.memo.sbe.v1_11.messages.application;

import omi.flyweights.memx.memxequities.memo.sbe.v1_11.types.Codec;
import omi.flyweights.memx.memxequities.memo.sbe.v1_11.types.Flyweight;
import omi.flyweights.memx.memxequities.memo.sbe.v1_11.types.Message;
import omi.flyweights.memx.memxequities.memo.sbe.v1_11.types.TextView;

/**
 * Represents the MassCancelDoneMessage message from the Memo protocol.
 *
 * <p>
 * MassCancelDoneMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelDoneMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Done Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 8;

    private final TextView clordidView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelDoneMessage() {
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
     * The time the ExecutionReport was sent. UTC timestamp since unix epoch with nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * ClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", clordid=").append(clordid());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
