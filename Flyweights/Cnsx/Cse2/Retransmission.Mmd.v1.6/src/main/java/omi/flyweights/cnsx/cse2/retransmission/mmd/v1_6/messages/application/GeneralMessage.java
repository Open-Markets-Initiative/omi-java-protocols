package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Codec;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.TextView;

/**
 * Represents the GeneralMessage message from the Retransmission protocol.
 *
 * <p>
 * Free text bulletin from the exchange.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GeneralMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "General Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 132;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #messageText()} starts, from the message's start.
     */
    public static final int MESSAGE_TEXT_OFFSET = 4;

    private final TextView messageTextView = new TextView(128, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GeneralMessage() {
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
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message Text.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView messageText() {
        return messageTextView.wrap(buffer, offset + MESSAGE_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", messageText=").append(messageText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
