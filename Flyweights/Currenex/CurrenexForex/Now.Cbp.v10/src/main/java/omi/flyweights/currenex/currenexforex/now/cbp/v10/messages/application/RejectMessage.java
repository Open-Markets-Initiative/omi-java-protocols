package omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application;

import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Codec;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Flyweight;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Message;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.TextView;

/**
 * Represents the RejectMessage message from the Now protocol.
 *
 * <p>
 * Reject incorrectly formatted or invalid messages
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #rejectMsgType()} starts, from the message's start.
     */
    public static final int REJECT_MSG_TYPE_OFFSET = 4;

    /**
     * Where {@link #reasonAlpha()} starts, from the message's start.
     */
    public static final int REASON_ALPHA_OFFSET = 5;

    private final TextView reasonAlphaView = new TextView(50, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectMessage() {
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
     * Unique session ID
     *
     * @return the value
     */
    public int sessionId() {
        return Codec.getIntBE(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * Message type rejected
     *
     * @return the character
     */
    public char rejectMsgType() {
        return (char) (buffer.getByte(offset + REJECT_MSG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Rejection reason text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reasonAlpha() {
        return reasonAlphaView.wrap(buffer, offset + REASON_ALPHA_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", rejectMsgType=").append(rejectMsgType());
        builder.append(", reasonAlpha=").append(reasonAlpha());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
