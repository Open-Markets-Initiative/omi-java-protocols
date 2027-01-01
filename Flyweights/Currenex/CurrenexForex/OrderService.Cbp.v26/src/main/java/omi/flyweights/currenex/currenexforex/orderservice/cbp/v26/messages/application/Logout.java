package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.TextView;

/**
 * Represents the Logout message from the OrderService protocol.
 *
 * <p>
 * Terminate a session by sending a Logout message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Logout extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 20;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 24;

    private final TextView userIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView reasonView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Logout() {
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
     * User session login id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userId() {
        return userIdView.wrap(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Unique session ID assigned by server
     *
     * @return the value
     */
    public int sessionId() {
        return Codec.getIntBE(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * Logout reason code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reason() {
        return reasonView.wrap(buffer, offset + REASON_OFFSET);
    }

    /**
     * Logout reason code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reasonRaw() {
        return Codec.getUnsigned3BE(buffer, offset + REASON_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", reason=").append(reason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
