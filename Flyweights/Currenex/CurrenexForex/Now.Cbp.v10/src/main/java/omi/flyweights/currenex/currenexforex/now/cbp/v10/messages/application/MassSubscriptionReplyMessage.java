package omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application;

import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Codec;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Flyweight;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Message;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.TextView;

/**
 * Represents the MassSubscriptionReplyMessage message from the Now protocol.
 *
 * <p>
 * Response to MassSubscriptionRequest
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassSubscriptionReplyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Subscription Reply Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 4;

    /**
     * Where {@link #reasonAlpha()} starts, from the message's start.
     */
    public static final int REASON_ALPHA_OFFSET = 5;

    private final TextView reasonAlphaView = new TextView(50, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassSubscriptionReplyMessage() {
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
     * 1=Accepted,2=Rejected
     *
     * @return the character
     */
    public char type() {
        return (char) (buffer.getByte(offset + TYPE_OFFSET) & 0xFF);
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
        builder.append(", type=").append(type());
        builder.append(", reasonAlpha=").append(reasonAlpha());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
